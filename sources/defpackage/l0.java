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
public final class l0 implements z89 {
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
        gm gmVar;
        String str;
        f37 f37Var = (f37) this.b;
        c37 c37Var = (c37) this.c;
        if (i != 0) {
            v27 adapter = f37Var.getAdapter();
            if (adapter.x0 != null && !adapter.i0) {
                return;
            }
            int i2 = i - 1;
            Object J = f37Var.getAdapter().J(i2);
            int i3 = f37Var.getAdapter().Y;
            int i4 = f37Var.getAdapter().Z;
            if (f37Var.getAdapter().G != null && i2 == 1) {
                TLRPC.Chat chat = f37Var.getAdapter().m0;
                if (chat == null && f37Var.getAdapter().H0 != null) {
                    chat = f37Var.getAdapter().H0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(f37Var.getAdapter().G);
                if (chat != null) {
                    str = "@" + fd2.K(chat, false);
                } else {
                    str = "";
                }
                c37Var.H0(i3, i4, b00.k(sb, str, " "), false);
                return;
            } else if (f37Var.getAdapter().G != null && i2 == 0) {
                c37Var.H0(i3, i4, b00.k(new StringBuilder(), f37Var.getAdapter().G, " "), false);
                return;
            } else {
                if (J instanceof TLRPC.TL_document) {
                    if (view instanceof j5b) {
                        ((j5b) view).getSendAnimationData();
                    }
                    TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                    c37Var.m0(tL_document, y57.U(tL_document), f37Var.getAdapter().L(i2));
                } else if (J instanceof TLRPC.Chat) {
                    String K = fd2.K((TLRPC.Chat) J, false);
                    if (K != null) {
                        c37Var.H0(i3, i4, me4.y("@", K, " "), false);
                    }
                } else if (J instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) J;
                    if (cec.p(user) != null) {
                        c37Var.H0(i3, i4, "@" + cec.p(user) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(me4.o(cec.k(user, false), " "));
                        spannableString.setSpan(new abc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                        c37Var.H0(i3, i4, spannableString, false);
                    }
                } else if (J instanceof String) {
                    c37Var.H0(i3, i4, J + " ", false);
                } else if (J instanceof kt6) {
                    String str2 = ((kt6) J).a;
                    c37Var.T0(str2);
                    if (str2 != null) {
                        try {
                        } catch (Exception unused) {
                            c37Var.H0(i3, i4, str2, true);
                        }
                        if (str2.startsWith("animated_")) {
                            try {
                                fontMetricsInt = c37Var.w();
                            } catch (Exception e) {
                                yc4.g(e, false);
                                fontMetricsInt = null;
                            }
                            long parseLong = Long.parseLong(str2.substring(9));
                            TLRPC.Document e2 = vl.e(pdc.t0, parseLong);
                            SpannableString spannableString2 = new SpannableString(y57.U(e2));
                            if (e2 != null) {
                                gmVar = new gm(e2, fontMetricsInt);
                            } else {
                                gmVar = new gm(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(gmVar, 0, spannableString2.length(), 33);
                            c37Var.H0(i3, i4, spannableString2, false);
                            f37Var.o(false);
                        }
                    }
                    c37Var.H0(i3, i4, str2, true);
                    f37Var.o(false);
                }
                if (J instanceof TLRPC.BotInlineResult) {
                    TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                    if ((botInlineResult.type.equals("photo") && (botInlineResult.photo != null || botInlineResult.content != null)) || ((botInlineResult.type.equals("gif") && (botInlineResult.document != null || botInlineResult.content != null)) || (botInlineResult.type.equals("video") && botInlineResult.document != null))) {
                        ArrayList arrayList = new ArrayList(f37Var.getAdapter().S);
                        f37Var.R = arrayList;
                        PhotoViewer.q0().T1(null, f37Var.h, f37Var.a);
                        PhotoViewer.q0().o1(arrayList, f37Var.getAdapter().M(i2), 3, false, f37Var.S, null);
                        return;
                    }
                    c37Var.s(botInlineResult, true, 0);
                    return;
                }
                return;
            }
        }
        f37Var.getClass();
    }

    private final void b(int i, View view) {
        wk8 wk8Var = (wk8) this.b;
        HashSet hashSet = wk8Var.u1;
        sk8 sk8Var = wk8Var.m1;
        if (gl.D1((Context) this.c)) {
            ArrayList arrayList = wk8Var.z1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof hnb) {
                    int S = sk8Var.S(i) - 1;
                    int Q = sk8Var.Q(i) - 1;
                    if (Q > 0 && S >= 0) {
                        vk8 vk8Var = (vk8) wk8Var.w1.get(S);
                        if (Q == vk8Var.b() && !hashSet.contains(vk8Var)) {
                            if (vk8Var.e && vk8Var.f < vk8Var.b.size()) {
                                int min = Math.min(vk8Var.f + 50, vk8Var.b.size());
                                vk8Var.f = min;
                                if (min == vk8Var.b.size()) {
                                    vk8Var.e = false;
                                }
                                wk8Var.E0(null);
                                sk8Var.X(true);
                                return;
                            }
                            hashSet.add(vk8Var);
                            TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                            tL_messages_getPollVotes.peer = wk8Var.t1;
                            tL_messages_getPollVotes.id = wk8Var.r1.e1();
                            tL_messages_getPollVotes.limit = 50;
                            int i3 = tL_messages_getPollVotes.flags;
                            tL_messages_getPollVotes.option = vk8Var.d;
                            tL_messages_getPollVotes.flags = i3 | 3;
                            tL_messages_getPollVotes.offset = vk8Var.c;
                            ConnectionsManager.getInstance(wk8Var.a).sendRequest(tL_messages_getPollVotes, new zm7(wk8Var, vk8Var, (byte) 8));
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
                        wk8Var.dismiss();
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                            if (S2 instanceof cv1) {
                                if (pollVotesAlert$UserCell.h != null) {
                                    TLRPC.User h = ((cv1) S2).h();
                                    wk8Var.l1.getChildAt(0);
                                    if (h != null && h.id == pollVotesAlert$UserCell.h.id) {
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
        k6a k6aVar = (k6a) this.b;
        cfb cfbVar = (cfb) this.c;
        e eVar = cfbVar.f;
        g6a g6aVar = k6aVar.x;
        t5a t5aVar = k6aVar.r;
        if (i >= 0 && i < g6aVar.c.size()) {
            d6a d6aVar = (d6a) g6aVar.c.get(i);
            TL_stories.StoryView storyView = d6aVar.b;
            TL_stories.StoryReaction storyReaction = d6aVar.c;
            if (storyView instanceof TL_stories.TL_storyView) {
                cfbVar.L(ProfileActivity.P2(storyView.user_id));
            } else if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                eVar.createOverlayStoryViewer().J(k6aVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) d6aVar.b).story, a9b.a(t5aVar));
            } else if (storyReaction instanceof TL_stories.TL_storyReaction) {
                cfbVar.L(ProfileActivity.P2(fg3.n(storyReaction.peer_id)));
            } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                ArrayList arrayList = new ArrayList();
                j6a j6aVar = k6aVar.F;
                int i2 = 0;
                int i3 = -1;
                if (j6aVar != null) {
                    int size = j6aVar.i.size();
                    while (i2 < k6aVar.F.i.size()) {
                        TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) k6aVar.F.i.get(i2);
                        if ((storyReaction2 instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction2).story) != null) {
                            storyItem.dialogId = fg3.n(tL_storyReactionPublicRepost.peer_id);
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
                    k6aVar.H = new n8b(k6aVar.w, arrayList);
                    k6aVar.I = i2;
                    j6a j6aVar2 = k6aVar.F;
                    cfb createOverlayStoryViewer = eVar.createOverlayStoryViewer();
                    Context context = k6aVar.getContext();
                    n8b n8bVar = k6aVar.H;
                    a9b a = a9b.a(t5aVar);
                    a.e = new ud9(j6aVar2, (byte) 27);
                    createOverlayStoryViewer.G(context, i3, n8bVar, a);
                    return;
                }
                k6aVar.H = null;
                eVar.createOverlayStoryViewer().J(k6aVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, a9b.a(t5aVar));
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
                long n = fg3.n(message.peer_id);
                if (n >= 0) {
                    bundle.putLong("user_id", n);
                } else {
                    bundle.putLong("chat_id", -n);
                }
                bundle.putInt("message_id", message.id);
                cfbVar.L(new cv1(bundle));
            }
        }
    }

    private final void d(int i, View view) {
        e3c e3cVar = (e3c) this.b;
        EditText editText = e3cVar.w;
        long a = ((a3c) e3cVar.s.c.get(i)).a();
        cv1 cv1Var = ((es1) this.c).a;
        if (cv1Var.c8()) {
            cv1Var.ya(a);
        } else {
            c4c c4cVar = cv1Var.g2;
            if (c4cVar != null) {
                c4cVar.k(a, false);
            }
        }
        boolean h = e3cVar.h();
        e3cVar.V = 0L;
        e3cVar.W = null;
        if (editText.length() > 0) {
            editText.setText("");
        } else if (h) {
            e3cVar.l(false);
            e3cVar.n();
        }
        editText.clearFocus();
        e3cVar.d();
    }

    private final void f(int i, View view) {
        s6c s6cVar = (s6c) this.b;
        kqb kqbVar = (kqb) this.c;
        tac G = s6cVar.e2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = s6cVar.X1;
                if (charSequence != null && !s6cVar.W1) {
                    gl.g(charSequence);
                }
            } else if (i2 == 2) {
                if (!pdc.h(s6cVar.a).p()) {
                    if (LaunchActivity.S() != null) {
                        new an8(13, kqbVar, s6cVar.getContext()).show();
                        return;
                    }
                    return;
                }
                r7c r7cVar = ce7.s1(s6cVar.a).j4;
                r7cVar.K(0L, !r7cVar.A(0L));
                s6cVar.dismiss();
            }
        }
    }

    @Override
    public final void e(int r40, android.view.View r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0.e(int, android.view.View):void");
    }
}
