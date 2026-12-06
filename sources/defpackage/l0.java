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
public final class l0 implements qd9 {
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
        um umVar;
        String str;
        q67 q67Var = (q67) this.b;
        n67 n67Var = (n67) this.c;
        if (i != 0) {
            g67 adapter = q67Var.getAdapter();
            if (adapter.x0 != null && !adapter.i0) {
                return;
            }
            int i2 = i - 1;
            Object J = q67Var.getAdapter().J(i2);
            int i3 = q67Var.getAdapter().Y;
            int i4 = q67Var.getAdapter().Z;
            if (q67Var.getAdapter().G != null && i2 == 1) {
                TLRPC.Chat chat = q67Var.getAdapter().m0;
                if (chat == null && q67Var.getAdapter().H0 != null) {
                    chat = q67Var.getAdapter().H0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(q67Var.getAdapter().G);
                if (chat != null) {
                    str = "@" + se2.K(chat, false);
                } else {
                    str = "";
                }
                n67Var.G0(i3, i4, f10.k(sb, str, " "), false);
                return;
            } else if (q67Var.getAdapter().G != null && i2 == 0) {
                n67Var.G0(i3, i4, f10.k(new StringBuilder(), q67Var.getAdapter().G, " "), false);
                return;
            } else {
                if (J instanceof TLRPC.TL_document) {
                    if (view instanceof kab) {
                        ((kab) view).getSendAnimationData();
                    }
                    TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                    n67Var.u0(tL_document, k97.U(tL_document), q67Var.getAdapter().L(i2));
                } else if (J instanceof TLRPC.Chat) {
                    String K = se2.K((TLRPC.Chat) J, false);
                    if (K != null) {
                        n67Var.G0(i3, i4, xg4.y("@", K, " "), false);
                    }
                } else if (J instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) J;
                    if (ijc.p(user) != null) {
                        n67Var.G0(i3, i4, "@" + ijc.p(user) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(xg4.o(ijc.k(user, false), " "));
                        spannableString.setSpan(new fgc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                        n67Var.G0(i3, i4, spannableString, false);
                    }
                } else if (J instanceof String) {
                    n67Var.G0(i3, i4, J + " ", false);
                } else if (J instanceof uw6) {
                    String str2 = ((uw6) J).a;
                    n67Var.M0(str2);
                    if (str2 != null) {
                        try {
                        } catch (Exception unused) {
                            n67Var.G0(i3, i4, str2, true);
                        }
                        if (str2.startsWith("animated_")) {
                            try {
                                fontMetricsInt = n67Var.g0();
                            } catch (Exception e) {
                                if4.g(e, false);
                                fontMetricsInt = null;
                            }
                            long parseLong = Long.parseLong(str2.substring(9));
                            TLRPC.Document e2 = jm.e(uic.t0, parseLong);
                            SpannableString spannableString2 = new SpannableString(k97.U(e2));
                            if (e2 != null) {
                                umVar = new um(e2, fontMetricsInt);
                            } else {
                                umVar = new um(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(umVar, 0, spannableString2.length(), 33);
                            n67Var.G0(i3, i4, spannableString2, false);
                            q67Var.o(false);
                        }
                    }
                    n67Var.G0(i3, i4, str2, true);
                    q67Var.o(false);
                }
                if (J instanceof TLRPC.BotInlineResult) {
                    TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                    if ((botInlineResult.type.equals("photo") && (botInlineResult.photo != null || botInlineResult.content != null)) || ((botInlineResult.type.equals("gif") && (botInlineResult.document != null || botInlineResult.content != null)) || (botInlineResult.type.equals("video") && botInlineResult.document != null))) {
                        ArrayList arrayList = new ArrayList(q67Var.getAdapter().S);
                        q67Var.R = arrayList;
                        PhotoViewer.r0().T1(null, q67Var.h, q67Var.a);
                        PhotoViewer.r0().o1(arrayList, q67Var.getAdapter().M(i2), 3, false, q67Var.S, null);
                        return;
                    }
                    n67Var.G(botInlineResult, true, 0);
                    return;
                }
                return;
            }
        }
        q67Var.getClass();
    }

    private final void b(int i, View view) {
        rp8 rp8Var = (rp8) this.b;
        HashSet hashSet = rp8Var.q1;
        np8 np8Var = rp8Var.i1;
        if (ul.E1((Context) this.c)) {
            ArrayList arrayList = rp8Var.v1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof ksb) {
                    int S = np8Var.S(i) - 1;
                    int Q = np8Var.Q(i) - 1;
                    if (Q > 0 && S >= 0) {
                        qp8 qp8Var = (qp8) rp8Var.s1.get(S);
                        if (Q == qp8Var.b() && !hashSet.contains(qp8Var)) {
                            if (qp8Var.e && qp8Var.f < qp8Var.b.size()) {
                                int min = Math.min(qp8Var.f + 50, qp8Var.b.size());
                                qp8Var.f = min;
                                if (min == qp8Var.b.size()) {
                                    qp8Var.e = false;
                                }
                                rp8Var.y0(null);
                                np8Var.X(true);
                                return;
                            }
                            hashSet.add(qp8Var);
                            TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                            tL_messages_getPollVotes.peer = rp8Var.p1;
                            tL_messages_getPollVotes.id = rp8Var.n1.f1();
                            tL_messages_getPollVotes.limit = 50;
                            int i3 = tL_messages_getPollVotes.flags;
                            tL_messages_getPollVotes.option = qp8Var.d;
                            tL_messages_getPollVotes.flags = i3 | 3;
                            tL_messages_getPollVotes.offset = qp8Var.c;
                            ConnectionsManager.getInstance(rp8Var.a).sendRequest(tL_messages_getPollVotes, new iq7(rp8Var, qp8Var, (byte) 8));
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
                        rp8Var.dismiss();
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                            if (S2 instanceof gw1) {
                                if (pollVotesAlert$UserCell.h != null) {
                                    TLRPC.User i4 = ((gw1) S2).i();
                                    rp8Var.h1.getChildAt(0);
                                    if (i4 != null && i4.id == pollVotesAlert$UserCell.h.id) {
                                        i2 = 1;
                                    }
                                    profileActivity.I3(i2);
                                } else {
                                    TLRPC.Chat chat = ((gw1) S2).e;
                                    if (chat != null && chat.id == pollVotesAlert$UserCell.n.id) {
                                        i2 = 1;
                                    }
                                    profileActivity.I3(i2);
                                }
                            }
                            S2.presentFragment(profileActivity);
                        }
                    }
                }
            }
        }
    }

    private final void c(int i, View view) {
        TLRPC.Message message;
        TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost;
        TL_stories.StoryItem storyItem;
        cba cbaVar = (cba) this.b;
        dkb dkbVar = (dkb) this.c;
        e eVar = dkbVar.f;
        yaa yaaVar = cbaVar.x;
        laa laaVar = cbaVar.r;
        if (i >= 0 && i < yaaVar.c.size()) {
            vaa vaaVar = (vaa) yaaVar.c.get(i);
            TL_stories.StoryView storyView = vaaVar.b;
            TL_stories.StoryReaction storyReaction = vaaVar.c;
            if (storyView instanceof TL_stories.TL_storyView) {
                dkbVar.L(ProfileActivity.a3(storyView.user_id));
            } else if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                eVar.createOverlayStoryViewer().J(cbaVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) vaaVar.b).story, deb.a(laaVar));
            } else if (storyReaction instanceof TL_stories.TL_storyReaction) {
                dkbVar.L(ProfileActivity.a3(ai3.n(storyReaction.peer_id)));
            } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                ArrayList arrayList = new ArrayList();
                bba bbaVar = cbaVar.F;
                int i2 = 0;
                int i3 = -1;
                if (bbaVar != null) {
                    int size = bbaVar.i.size();
                    while (i2 < cbaVar.F.i.size()) {
                        TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) cbaVar.F.i.get(i2);
                        if ((storyReaction2 instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction2).story) != null) {
                            storyItem.dialogId = ai3.n(tL_storyReactionPublicRepost.peer_id);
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
                    cbaVar.H = new qdb(cbaVar.w, arrayList);
                    cbaVar.I = i2;
                    bba bbaVar2 = cbaVar.F;
                    dkb createOverlayStoryViewer = eVar.createOverlayStoryViewer();
                    Context context = cbaVar.getContext();
                    qdb qdbVar = cbaVar.H;
                    deb a = deb.a(laaVar);
                    a.e = new am9(bbaVar2, (byte) 26);
                    createOverlayStoryViewer.G(context, i3, qdbVar, a);
                    return;
                }
                cbaVar.H = null;
                eVar.createOverlayStoryViewer().J(cbaVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, deb.a(laaVar));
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
                long n = ai3.n(message.peer_id);
                if (n >= 0) {
                    bundle.putLong("user_id", n);
                } else {
                    bundle.putLong("chat_id", -n);
                }
                bundle.putInt("message_id", message.id);
                dkbVar.L(new gw1(bundle));
            }
        }
    }

    private final void e(int i, View view) {
        f8c f8cVar = (f8c) this.b;
        EditText editText = f8cVar.w;
        long a = ((b8c) f8cVar.s.c.get(i)).a();
        gw1 gw1Var = ((it1) this.c).a;
        if (gw1Var.c8()) {
            gw1Var.ya(a);
        } else {
            d9c d9cVar = gw1Var.g2;
            if (d9cVar != null) {
                d9cVar.k(a, false);
            }
        }
        boolean h = f8cVar.h();
        f8cVar.V = 0L;
        f8cVar.W = null;
        if (editText.length() > 0) {
            editText.setText("");
        } else if (h) {
            f8cVar.l(false);
            f8cVar.n();
        }
        editText.clearFocus();
        f8cVar.d();
    }

    private final void f(int i, View view) {
        tbc tbcVar = (tbc) this.b;
        nvb nvbVar = (nvb) this.c;
        yfc G = tbcVar.a2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = tbcVar.T1;
                if (charSequence != null && !tbcVar.S1) {
                    ul.g(charSequence);
                }
            } else if (i2 == 2) {
                if (!uic.h(tbcVar.a).p()) {
                    if (LaunchActivity.S() != null) {
                        new tr8(13, nvbVar, tbcVar.getContext()).show();
                        return;
                    }
                    return;
                }
                tcc tccVar = qh7.s1(tbcVar.a).l4;
                tccVar.L(0L, !tccVar.B(0L));
                tbcVar.dismiss();
            }
        }
    }

    @Override
    public final void d(int r41, android.view.View r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0.d(int, android.view.View):void");
    }
}
