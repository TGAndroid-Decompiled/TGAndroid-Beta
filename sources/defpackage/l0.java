package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import android.widget.EditText;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
public final class l0 implements hd9 {
    public final byte a;
    public final Object b;
    public final Object c;

    public l0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a(int i, View view) {
        Paint.FontMetricsInt fontMetricsInt;
        pm pmVar;
        String str;
        k67 k67Var = (k67) this.b;
        h67 h67Var = (h67) this.c;
        if (i != 0) {
            a67 adapter = k67Var.getAdapter();
            if (adapter.x0 != null && !adapter.i0) {
                return;
            }
            int i2 = i - 1;
            Object J = k67Var.getAdapter().J(i2);
            int i3 = k67Var.getAdapter().Y;
            int i4 = k67Var.getAdapter().Z;
            if (k67Var.getAdapter().G != null && i2 == 1) {
                TLRPC.Chat chat = k67Var.getAdapter().m0;
                if (chat == null && k67Var.getAdapter().H0 != null) {
                    chat = k67Var.getAdapter().H0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(k67Var.getAdapter().G);
                if (chat != null) {
                    str = "@" + ne2.K(chat, false);
                } else {
                    str = "";
                }
                h67Var.y0(i3, i4, a10.k(sb, str, " "), false);
                return;
            } else if (k67Var.getAdapter().G != null && i2 == 0) {
                h67Var.y0(i3, i4, a10.k(new StringBuilder(), k67Var.getAdapter().G, " "), false);
                return;
            } else {
                if (J instanceof TLRPC.TL_document) {
                    if (view instanceof bab) {
                        ((bab) view).getSendAnimationData();
                    }
                    TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                    h67Var.k0(tL_document, e97.U(tL_document), k67Var.getAdapter().L(i2));
                } else if (J instanceof TLRPC.Chat) {
                    String K = ne2.K((TLRPC.Chat) J, false);
                    if (K != null) {
                        h67Var.y0(i3, i4, wx6.o("@", K, " "), false);
                    }
                } else if (J instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) J;
                    if (bjc.p(user) != null) {
                        h67Var.y0(i3, i4, "@" + bjc.p(user) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(tg4.p(bjc.k(user, false), " "));
                        spannableString.setSpan(new yfc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                        h67Var.y0(i3, i4, spannableString, false);
                    }
                } else if (J instanceof String) {
                    h67Var.y0(i3, i4, J + " ", false);
                } else if (J instanceof ow6) {
                    String str2 = ((ow6) J).a;
                    h67Var.F0(str2);
                    if (str2 != null) {
                        try {
                        } catch (Exception unused) {
                            h67Var.y0(i3, i4, str2, true);
                        }
                        if (str2.startsWith("animated_")) {
                            try {
                                fontMetricsInt = h67Var.X();
                            } catch (Exception e) {
                                ef4.g(e, false);
                                fontMetricsInt = null;
                            }
                            long parseLong = Long.parseLong(str2.substring(9));
                            TLRPC.Document e2 = em.e(nic.t0, parseLong);
                            SpannableString spannableString2 = new SpannableString(e97.U(e2));
                            if (e2 != null) {
                                pmVar = new pm(e2, fontMetricsInt);
                            } else {
                                pmVar = new pm(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(pmVar, 0, spannableString2.length(), 33);
                            h67Var.y0(i3, i4, spannableString2, false);
                            k67Var.o(false);
                        }
                    }
                    h67Var.y0(i3, i4, str2, true);
                    k67Var.o(false);
                }
                if (J instanceof TLRPC.BotInlineResult) {
                    TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                    if ((botInlineResult.type.equals("photo") && (botInlineResult.photo != null || botInlineResult.content != null)) || ((botInlineResult.type.equals("gif") && (botInlineResult.document != null || botInlineResult.content != null)) || (botInlineResult.type.equals("video") && botInlineResult.document != null))) {
                        ArrayList arrayList = new ArrayList(k67Var.getAdapter().S);
                        k67Var.R = arrayList;
                        PhotoViewer.r0().T1(null, k67Var.h, k67Var.a);
                        PhotoViewer.r0().o1(arrayList, k67Var.getAdapter().M(i2), 3, false, k67Var.S, null);
                        return;
                    }
                    h67Var.w(botInlineResult, true, 0);
                    return;
                }
                return;
            }
        }
        k67Var.getClass();
    }

    private final void b(int i, View view) {
        jp8 jp8Var = (jp8) this.b;
        HashSet hashSet = jp8Var.q1;
        fp8 fp8Var = jp8Var.i1;
        if (pl.E1((Context) this.c)) {
            ArrayList arrayList = jp8Var.v1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof dsb) {
                    int S = fp8Var.S(i) - 1;
                    int Q = fp8Var.Q(i) - 1;
                    if (Q > 0 && S >= 0) {
                        ip8 ip8Var = (ip8) jp8Var.s1.get(S);
                        if (Q == ip8Var.b() && !hashSet.contains(ip8Var)) {
                            if (ip8Var.e && ip8Var.f < ip8Var.b.size()) {
                                int min = Math.min(ip8Var.f + 50, ip8Var.b.size());
                                ip8Var.f = min;
                                if (min == ip8Var.b.size()) {
                                    ip8Var.e = false;
                                }
                                jp8Var.y0(null);
                                fp8Var.X(true);
                                return;
                            }
                            hashSet.add(ip8Var);
                            TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                            tL_messages_getPollVotes.peer = jp8Var.p1;
                            tL_messages_getPollVotes.id = jp8Var.n1.f1();
                            tL_messages_getPollVotes.limit = 50;
                            int i3 = tL_messages_getPollVotes.flags;
                            tL_messages_getPollVotes.option = ip8Var.d;
                            tL_messages_getPollVotes.flags = i3 | 3;
                            tL_messages_getPollVotes.offset = ip8Var.c;
                            ConnectionsManager.getInstance(jp8Var.a).sendRequest(tL_messages_getPollVotes, new cq7(jp8Var, ip8Var, (byte) 8));
                        }
                    }
                } else if (view instanceof PollVotesAlert$UserCell) {
                    PollVotesAlert$UserCell pollVotesAlert$UserCell = (PollVotesAlert$UserCell) view;
                    if (pollVotesAlert$UserCell.h != null || pollVotesAlert$UserCell.n != null) {
                        Bundle bundle = new Bundle();
                        TLRPC.User user = pollVotesAlert$UserCell.h;
                        if (user != null) {
                            bundle.putLong("user_id", user.id);
                        } else {
                            bundle.putLong("chat_id", pollVotesAlert$UserCell.n.id);
                        }
                        jp8Var.dismiss();
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                            if (S2 instanceof bw1) {
                                if (pollVotesAlert$UserCell.h != null) {
                                    TLRPC.User h = ((bw1) S2).h();
                                    jp8Var.h1.getChildAt(0);
                                    if (h != null && h.id == pollVotesAlert$UserCell.h.id) {
                                        i2 = 1;
                                    }
                                    profileActivity.y3(i2);
                                } else {
                                    TLRPC.Chat chat = ((bw1) S2).e;
                                    if (chat != null && chat.id == pollVotesAlert$UserCell.n.id) {
                                        i2 = 1;
                                    }
                                    profileActivity.y3(i2);
                                }
                            }
                            S2.presentFragment(profileActivity);
                        }
                    }
                }
            }
        }
    }

    private final void d(int i, View view) {
        TLRPC.Message message;
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        raa raaVar = (raa) this.b;
        ujb ujbVar = (ujb) this.c;
        e eVar = ujbVar.f;
        naa naaVar = raaVar.x;
        aaa aaaVar = raaVar.r;
        if (i >= 0 && i < naaVar.c.size()) {
            kaa kaaVar = (kaa) naaVar.c.get(i);
            TL_stories.StoryView storyView = kaaVar.b;
            TL_stories.StoryReaction storyReaction = kaaVar.c;
            if (storyView instanceof TL_stories.TL_storyView) {
                ujbVar.L(ProfileActivity.Q2(storyView.user_id));
            } else if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                eVar.createOverlayStoryViewer().J(raaVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) kaaVar.b).story, udb.a(aaaVar));
            } else if (storyReaction instanceof TL_stories.TL_storyReaction) {
                ujbVar.L(ProfileActivity.Q2(uh3.n(storyReaction.peer_id)));
            } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                ArrayList arrayList = new ArrayList();
                qaa qaaVar = raaVar.F;
                int i2 = 0;
                int i3 = -1;
                if (qaaVar != null) {
                    int size = qaaVar.i.size();
                    while (i2 < raaVar.F.i.size()) {
                        TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) raaVar.F.i.get(i2);
                        if ((storyReaction2 instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction2).story) != null) {
                            storyItem.dialogId = uh3.n(tL_storyReactionPublicRepost.peer_id);
                            if (storyReaction2 == storyReaction) {
                                i3 = arrayList.size();
                            }
                            arrayList.add(storyItem);
                        }
                        i2++;
                    }
                    i2 = size;
                }
                if (i3 >= 0 && arrayList.size() > 1) {
                    raaVar.H = new hdb(raaVar.w, arrayList);
                    raaVar.I = i2;
                    qaa qaaVar2 = raaVar.F;
                    ujb createOverlayStoryViewer = eVar.createOverlayStoryViewer();
                    Context context = raaVar.getContext();
                    hdb hdbVar = raaVar.H;
                    udb a = udb.a(aaaVar);
                    a.e = new pl9(qaaVar2, (byte) 26);
                    createOverlayStoryViewer.G(context, i3, hdbVar, a);
                    return;
                }
                raaVar.H = null;
                eVar.createOverlayStoryViewer().J(raaVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, udb.a(aaaVar));
            } else {
                if (!(storyReaction instanceof TL_stories.TL_storyReactionPublicForward)) {
                    if (storyView instanceof TL_stories.TL_storyViewPublicForward) {
                        message = storyView.message;
                    } else {
                        return;
                    }
                } else {
                    message = storyReaction.message;
                }
                Bundle bundle = new Bundle();
                long n = uh3.n(message.peer_id);
                if (n >= 0) {
                    bundle.putLong("user_id", n);
                } else {
                    bundle.putLong("chat_id", -n);
                }
                bundle.putInt("message_id", message.id);
                ujbVar.L(new bw1(bundle));
            }
        }
    }

    private final void e(int i, View view) {
        z7c z7cVar = (z7c) this.b;
        EditText editText = z7cVar.w;
        long a = ((v7c) z7cVar.s.c.get(i)).a();
        bw1 bw1Var = ((ct1) this.c).a;
        if (bw1Var.c8()) {
            bw1Var.ya(a);
        } else {
            x8c x8cVar = bw1Var.g2;
            if (x8cVar != null) {
                x8cVar.k(a, false);
            }
        }
        boolean h = z7cVar.h();
        z7cVar.V = 0L;
        z7cVar.W = null;
        if (editText.length() > 0) {
            editText.setText("");
        } else if (h) {
            z7cVar.l(false);
            z7cVar.n();
        }
        editText.clearFocus();
        z7cVar.d();
    }

    private final void f(int i, View view) {
        nbc nbcVar = (nbc) this.b;
        hvb hvbVar = (hvb) this.c;
        rfc G = nbcVar.a2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = nbcVar.T1;
                if (charSequence != null && !nbcVar.S1) {
                    pl.g(charSequence);
                }
            } else if (i2 == 2) {
                if (!nic.h(nbcVar.a).p()) {
                    if (LaunchActivity.S() != null) {
                        new mr8(13, hvbVar, nbcVar.getContext()).show();
                        return;
                    }
                    return;
                }
                ncc nccVar = kh7.s1(nbcVar.a).l4;
                nccVar.L(0L, !nccVar.B(0L));
                nbcVar.dismiss();
            }
        }
    }

    @Override
    public final void c(int r41, android.view.View r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0.c(int, android.view.View):void");
    }
}
