package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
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
public final class l0 implements rf9 {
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
        bn bnVar;
        String str;
        g87 g87Var = (g87) this.b;
        d87 d87Var = (d87) this.c;
        if (i != 0) {
            w77 adapter = g87Var.getAdapter();
            if (adapter.x0 != null && !adapter.i0) {
                return;
            }
            int i2 = i - 1;
            Object J = g87Var.getAdapter().J(i2);
            int i3 = g87Var.getAdapter().Y;
            int i4 = g87Var.getAdapter().Z;
            if (g87Var.getAdapter().G != null && i2 == 1) {
                TLRPC.Chat chat = g87Var.getAdapter().m0;
                if (chat == null && g87Var.getAdapter().H0 != null) {
                    chat = g87Var.getAdapter().H0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(g87Var.getAdapter().G);
                if (chat != null) {
                    str = "@" + bf2.K(chat, false);
                } else {
                    str = "";
                }
                d87Var.J(i3, i4, o40.l(sb, str, " "), false);
                return;
            } else if (g87Var.getAdapter().G != null && i2 == 0) {
                d87Var.J(i3, i4, o40.l(new StringBuilder(), g87Var.getAdapter().G, " "), false);
                return;
            } else {
                if (J instanceof TLRPC.TL_document) {
                    if (view instanceof rcb) {
                        ((rcb) view).getSendAnimationData();
                    }
                    TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                    d87Var.F(tL_document, ab7.U(tL_document), g87Var.getAdapter().L(i2));
                } else if (J instanceof TLRPC.Chat) {
                    String K = bf2.K((TLRPC.Chat) J, false);
                    if (K != null) {
                        d87Var.J(i3, i4, io4.x("@", K, " "), false);
                    }
                } else if (J instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) J;
                    if (rlc.p(user) != null) {
                        d87Var.J(i3, i4, "@" + rlc.p(user) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(io4.o(rlc.k(user, false), " "));
                        spannableString.setSpan(new nic(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                        d87Var.J(i3, i4, spannableString, false);
                    }
                } else if (J instanceof String) {
                    d87Var.J(i3, i4, J + " ", false);
                } else if (J instanceof ly6) {
                    String str2 = ((ly6) J).a;
                    d87Var.L(str2);
                    if (str2 != null) {
                        try {
                        } catch (Exception unused) {
                            d87Var.J(i3, i4, str2, true);
                        }
                        if (str2.startsWith("animated_")) {
                            try {
                                fontMetricsInt = d87Var.x();
                            } catch (Exception e) {
                                bg4.g(e, false);
                                fontMetricsInt = null;
                            }
                            long parseLong = Long.parseLong(str2.substring(9));
                            TLRPC.Document e2 = qm.e(dlc.t0, parseLong);
                            SpannableString spannableString2 = new SpannableString(ab7.U(e2));
                            if (e2 != null) {
                                bnVar = new bn(e2, fontMetricsInt);
                            } else {
                                bnVar = new bn(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(bnVar, 0, spannableString2.length(), 33);
                            d87Var.J(i3, i4, spannableString2, false);
                            g87Var.o(false);
                        }
                    }
                    d87Var.J(i3, i4, str2, true);
                    g87Var.o(false);
                }
                if (J instanceof TLRPC.BotInlineResult) {
                    TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                    if ((botInlineResult.type.equals("photo") && (botInlineResult.photo != null || botInlineResult.content != null)) || ((botInlineResult.type.equals("gif") && (botInlineResult.document != null || botInlineResult.content != null)) || (botInlineResult.type.equals("video") && botInlineResult.document != null))) {
                        ArrayList arrayList = new ArrayList(g87Var.getAdapter().S);
                        g87Var.R = arrayList;
                        PhotoViewer.r0().T1(null, g87Var.h, g87Var.a);
                        PhotoViewer.r0().o1(arrayList, g87Var.getAdapter().M(i2), 3, false, g87Var.S, null);
                        return;
                    }
                    d87Var.f(botInlineResult, true, 0);
                    return;
                }
                return;
            }
        }
        g87Var.getClass();
    }

    private final void b(int i, View view) {
        pr8 pr8Var = (pr8) this.b;
        HashSet hashSet = pr8Var.q1;
        lr8 lr8Var = pr8Var.i1;
        if (bm.F1((Context) this.c)) {
            ArrayList arrayList = pr8Var.v1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof wub) {
                    int S = lr8Var.S(i) - 1;
                    int Q = lr8Var.Q(i) - 1;
                    if (Q > 0 && S >= 0) {
                        or8 or8Var = (or8) pr8Var.s1.get(S);
                        if (Q == or8Var.b() && !hashSet.contains(or8Var)) {
                            if (or8Var.e && or8Var.f < or8Var.b.size()) {
                                int min = Math.min(or8Var.f + 50, or8Var.b.size());
                                or8Var.f = min;
                                if (min == or8Var.b.size()) {
                                    or8Var.e = false;
                                }
                                pr8Var.y0(null);
                                lr8Var.X(true);
                                return;
                            }
                            hashSet.add(or8Var);
                            TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                            tL_messages_getPollVotes.peer = pr8Var.p1;
                            tL_messages_getPollVotes.id = pr8Var.n1.f1();
                            tL_messages_getPollVotes.limit = 50;
                            int i3 = tL_messages_getPollVotes.flags;
                            tL_messages_getPollVotes.option = or8Var.d;
                            tL_messages_getPollVotes.flags = i3 | 3;
                            tL_messages_getPollVotes.offset = or8Var.c;
                            ConnectionsManager.getInstance(pr8Var.a).sendRequest(tL_messages_getPollVotes, new cs7(pr8Var, or8Var, (byte) 8));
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
                        pr8Var.dismiss();
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                            if (S2 instanceof gw1) {
                                if (pollVotesAlert$UserCell.h != null) {
                                    TLRPC.User h = ((gw1) S2).h();
                                    pr8Var.h1.getChildAt(0);
                                    if (h != null && h.id == pollVotesAlert$UserCell.h.id) {
                                        i2 = 1;
                                    }
                                    profileActivity.J3(i2);
                                } else {
                                    TLRPC.Chat chat = ((gw1) S2).e;
                                    if (chat != null && chat.id == pollVotesAlert$UserCell.n.id) {
                                        i2 = 1;
                                    }
                                    profileActivity.J3(i2);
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
        xca xcaVar = (xca) this.b;
        nmb nmbVar = (nmb) this.c;
        e eVar = nmbVar.f;
        tca tcaVar = xcaVar.x;
        gca gcaVar = xcaVar.r;
        if (i >= 0 && i < tcaVar.c.size()) {
            qca qcaVar = (qca) tcaVar.c.get(i);
            TL_stories.StoryView storyView = qcaVar.b;
            TL_stories.StoryReaction storyReaction = qcaVar.c;
            if (storyView instanceof TL_stories.TL_storyView) {
                nmbVar.L(ProfileActivity.b3(storyView.user_id));
            } else if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                eVar.createOverlayStoryViewer().J(xcaVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) qcaVar.b).story, jgb.a(gcaVar));
            } else if (storyReaction instanceof TL_stories.TL_storyReaction) {
                nmbVar.L(ProfileActivity.b3(si3.n(storyReaction.peer_id)));
            } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                ArrayList arrayList = new ArrayList();
                wca wcaVar = xcaVar.F;
                int i2 = 0;
                int i3 = -1;
                if (wcaVar != null) {
                    int size = wcaVar.i.size();
                    while (i2 < xcaVar.F.i.size()) {
                        TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) xcaVar.F.i.get(i2);
                        if ((storyReaction2 instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction2).story) != null) {
                            storyItem.dialogId = si3.n(tL_storyReactionPublicRepost.peer_id);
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
                    xcaVar.H = new wfb(xcaVar.w, arrayList);
                    xcaVar.I = i2;
                    wca wcaVar2 = xcaVar.F;
                    nmb createOverlayStoryViewer = eVar.createOverlayStoryViewer();
                    Context context = xcaVar.getContext();
                    wfb wfbVar = xcaVar.H;
                    jgb a = jgb.a(gcaVar);
                    a.e = new tn9(wcaVar2, (byte) 27);
                    createOverlayStoryViewer.G(context, i3, wfbVar, a);
                    return;
                }
                xcaVar.H = null;
                eVar.createOverlayStoryViewer().J(xcaVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, jgb.a(gcaVar));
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
                long n = si3.n(message.peer_id);
                if (n >= 0) {
                    bundle.putLong("user_id", n);
                } else {
                    bundle.putLong("chat_id", -n);
                }
                bundle.putInt("message_id", message.id);
                nmbVar.L(new gw1(bundle));
            }
        }
    }

    private final void e(int i, View view) {
        hec hecVar = (hec) this.b;
        yxb yxbVar = (yxb) this.c;
        gic G = hecVar.a2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = hecVar.T1;
                if (charSequence != null && !hecVar.S1) {
                    bm.g(charSequence);
                }
            } else if (i2 == 2) {
                if (!dlc.h(hecVar.a).p()) {
                    if (LaunchActivity.S() != null) {
                        new rt8(13, yxbVar, hecVar.getContext()).show();
                        return;
                    }
                    return;
                }
                hfc hfcVar = lj7.s1(hecVar.a).l4;
                hfcVar.L(0L, !hfcVar.B(0L));
                hecVar.dismiss();
            }
        }
    }

    @Override
    public final void c(int r43, android.view.View r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0.c(int, android.view.View):void");
    }
}
