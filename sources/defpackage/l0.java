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
public final class l0 implements fa9 {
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
        hm hmVar;
        String str;
        h47 h47Var = (h47) this.b;
        e47 e47Var = (e47) this.c;
        if (i != 0) {
            x37 adapter = h47Var.getAdapter();
            if (adapter.x0 != null && !adapter.i0) {
                return;
            }
            int i2 = i - 1;
            Object J = h47Var.getAdapter().J(i2);
            int i3 = h47Var.getAdapter().Y;
            int i4 = h47Var.getAdapter().Z;
            if (h47Var.getAdapter().G != null && i2 == 1) {
                TLRPC.Chat chat = h47Var.getAdapter().m0;
                if (chat == null && h47Var.getAdapter().H0 != null) {
                    chat = h47Var.getAdapter().H0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(h47Var.getAdapter().G);
                if (chat != null) {
                    str = "@" + gd2.K(chat, false);
                } else {
                    str = "";
                }
                e47Var.W0(i3, i4, b00.k(sb, str, " "), false);
                return;
            } else if (h47Var.getAdapter().G != null && i2 == 0) {
                e47Var.W0(i3, i4, b00.k(new StringBuilder(), h47Var.getAdapter().G, " "), false);
                return;
            } else {
                if (J instanceof TLRPC.TL_document) {
                    if (view instanceof p6b) {
                        ((p6b) view).getSendAnimationData();
                    }
                    TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                    e47Var.B0(tL_document, a77.U(tL_document), h47Var.getAdapter().L(i2));
                } else if (J instanceof TLRPC.Chat) {
                    String K = gd2.K((TLRPC.Chat) J, false);
                    if (K != null) {
                        e47Var.W0(i3, i4, uv6.o("@", K, " "), false);
                    }
                } else if (J instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) J;
                    if (jfc.p(user) != null) {
                        e47Var.W0(i3, i4, "@" + jfc.p(user) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(se4.p(jfc.k(user, false), " "));
                        spannableString.setSpan(new hcc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                        e47Var.W0(i3, i4, spannableString, false);
                    }
                } else if (J instanceof String) {
                    e47Var.W0(i3, i4, J + " ", false);
                } else if (J instanceof mu6) {
                    String str2 = ((mu6) J).a;
                    e47Var.e1(str2);
                    if (str2 != null) {
                        try {
                        } catch (Exception unused) {
                            e47Var.W0(i3, i4, str2, true);
                        }
                        if (str2.startsWith("animated_")) {
                            try {
                                fontMetricsInt = e47Var.p0();
                            } catch (Exception e) {
                                ed4.g(e, false);
                                fontMetricsInt = null;
                            }
                            long parseLong = Long.parseLong(str2.substring(9));
                            TLRPC.Document e2 = wl.e(wec.t0, parseLong);
                            SpannableString spannableString2 = new SpannableString(a77.U(e2));
                            if (e2 != null) {
                                hmVar = new hm(e2, fontMetricsInt);
                            } else {
                                hmVar = new hm(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(hmVar, 0, spannableString2.length(), 33);
                            e47Var.W0(i3, i4, spannableString2, false);
                            h47Var.o(false);
                        }
                    }
                    e47Var.W0(i3, i4, str2, true);
                    h47Var.o(false);
                }
                if (J instanceof TLRPC.BotInlineResult) {
                    TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                    if ((botInlineResult.type.equals("photo") && (botInlineResult.photo != null || botInlineResult.content != null)) || ((botInlineResult.type.equals("gif") && (botInlineResult.document != null || botInlineResult.content != null)) || (botInlineResult.type.equals("video") && botInlineResult.document != null))) {
                        ArrayList arrayList = new ArrayList(h47Var.getAdapter().S);
                        h47Var.R = arrayList;
                        PhotoViewer.r0().T1(null, h47Var.h, h47Var.a);
                        PhotoViewer.r0().o1(arrayList, h47Var.getAdapter().M(i2), 3, false, h47Var.S, null);
                        return;
                    }
                    e47Var.v(botInlineResult, true, 0);
                    return;
                }
                return;
            }
        }
        h47Var.getClass();
    }

    private final void b(int i, View view) {
        gm8 gm8Var = (gm8) this.b;
        HashSet hashSet = gm8Var.u1;
        cm8 cm8Var = gm8Var.m1;
        if (hl.D1((Context) this.c)) {
            ArrayList arrayList = gm8Var.z1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof pob) {
                    int S = cm8Var.S(i) - 1;
                    int Q = cm8Var.Q(i) - 1;
                    if (Q > 0 && S >= 0) {
                        fm8 fm8Var = (fm8) gm8Var.w1.get(S);
                        if (Q == fm8Var.b() && !hashSet.contains(fm8Var)) {
                            if (fm8Var.e && fm8Var.f < fm8Var.b.size()) {
                                int min = Math.min(fm8Var.f + 50, fm8Var.b.size());
                                fm8Var.f = min;
                                if (min == fm8Var.b.size()) {
                                    fm8Var.e = false;
                                }
                                gm8Var.E0(null);
                                cm8Var.X(true);
                                return;
                            }
                            hashSet.add(fm8Var);
                            TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                            tL_messages_getPollVotes.peer = gm8Var.t1;
                            tL_messages_getPollVotes.id = gm8Var.r1.e1();
                            tL_messages_getPollVotes.limit = 50;
                            int i3 = tL_messages_getPollVotes.flags;
                            tL_messages_getPollVotes.option = fm8Var.d;
                            tL_messages_getPollVotes.flags = i3 | 3;
                            tL_messages_getPollVotes.offset = fm8Var.c;
                            ConnectionsManager.getInstance(gm8Var.a).sendRequest(tL_messages_getPollVotes, new bo7(gm8Var, fm8Var, (byte) 8));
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
                        gm8Var.dismiss();
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                            if (S2 instanceof cv1) {
                                if (pollVotesAlert$UserCell.h != null) {
                                    TLRPC.User i4 = ((cv1) S2).i();
                                    gm8Var.l1.getChildAt(0);
                                    if (i4 != null && i4.id == pollVotesAlert$UserCell.h.id) {
                                        i2 = 1;
                                    }
                                    profileActivity.x3(i2);
                                } else {
                                    TLRPC.Chat chat = ((cv1) S2).e;
                                    if (chat != null && chat.id == pollVotesAlert$UserCell.n.id) {
                                        i2 = 1;
                                    }
                                    profileActivity.x3(i2);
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
        r7a r7aVar = (r7a) this.b;
        jgb jgbVar = (jgb) this.c;
        e eVar = jgbVar.f;
        n7a n7aVar = r7aVar.x;
        a7a a7aVar = r7aVar.r;
        if (i >= 0 && i < n7aVar.c.size()) {
            k7a k7aVar = (k7a) n7aVar.c.get(i);
            TL_stories.StoryView storyView = k7aVar.b;
            TL_stories.StoryReaction storyReaction = k7aVar.c;
            if (storyView instanceof TL_stories.TL_storyView) {
                jgbVar.L(ProfileActivity.P2(storyView.user_id));
            } else if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                eVar.createOverlayStoryViewer().J(r7aVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) k7aVar.b).story, hab.a(a7aVar));
            } else if (storyReaction instanceof TL_stories.TL_storyReaction) {
                jgbVar.L(ProfileActivity.P2(ig3.n(storyReaction.peer_id)));
            } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                ArrayList arrayList = new ArrayList();
                q7a q7aVar = r7aVar.F;
                int i2 = 0;
                int i3 = -1;
                if (q7aVar != null) {
                    int size = q7aVar.i.size();
                    while (i2 < r7aVar.F.i.size()) {
                        TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) r7aVar.F.i.get(i2);
                        if ((storyReaction2 instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction2).story) != null) {
                            storyItem.dialogId = ig3.n(tL_storyReactionPublicRepost.peer_id);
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
                    r7aVar.H = new u9b(r7aVar.w, arrayList);
                    r7aVar.I = i2;
                    q7a q7aVar2 = r7aVar.F;
                    jgb createOverlayStoryViewer = eVar.createOverlayStoryViewer();
                    Context context = r7aVar.getContext();
                    u9b u9bVar = r7aVar.H;
                    hab a = hab.a(a7aVar);
                    a.e = new pi9(q7aVar2, (byte) 26);
                    createOverlayStoryViewer.G(context, i3, u9bVar, a);
                    return;
                }
                r7aVar.H = null;
                eVar.createOverlayStoryViewer().J(r7aVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, hab.a(a7aVar));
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
                long n = ig3.n(message.peer_id);
                if (n >= 0) {
                    bundle.putLong("user_id", n);
                } else {
                    bundle.putLong("chat_id", -n);
                }
                bundle.putInt("message_id", message.id);
                jgbVar.L(new cv1(bundle));
            }
        }
    }

    private final void e(int i, View view) {
        l4c l4cVar = (l4c) this.b;
        EditText editText = l4cVar.w;
        long a = ((h4c) l4cVar.s.c.get(i)).a();
        cv1 cv1Var = ((es1) this.c).a;
        if (cv1Var.b8()) {
            cv1Var.xa(a);
        } else {
            j5c j5cVar = cv1Var.g2;
            if (j5cVar != null) {
                j5cVar.k(a, false);
            }
        }
        boolean h = l4cVar.h();
        l4cVar.V = 0L;
        l4cVar.W = null;
        if (editText.length() > 0) {
            editText.setText("");
        } else if (h) {
            l4cVar.l(false);
            l4cVar.n();
        }
        editText.clearFocus();
        l4cVar.d();
    }

    private final void f(int i, View view) {
        z7c z7cVar = (z7c) this.b;
        trb trbVar = (trb) this.c;
        acc G = z7cVar.e2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = z7cVar.X1;
                if (charSequence != null && !z7cVar.W1) {
                    hl.g(charSequence);
                }
            } else if (i2 == 2) {
                if (!wec.h(z7cVar.a).p()) {
                    if (LaunchActivity.S() != null) {
                        new io8(13, trbVar, z7cVar.getContext()).show();
                        return;
                    }
                    return;
                }
                y8c y8cVar = ef7.s1(z7cVar.a).j4;
                y8cVar.K(0L, !y8cVar.A(0L));
                z7cVar.dismiss();
            }
        }
    }

    @Override
    public final void d(int r40, android.view.View r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0.d(int, android.view.View):void");
    }
}
