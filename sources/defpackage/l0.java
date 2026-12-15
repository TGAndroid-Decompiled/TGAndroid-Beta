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
public final class l0 implements sf9 {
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
        h87 h87Var = (h87) this.b;
        e87 e87Var = (e87) this.c;
        if (i != 0) {
            x77 adapter = h87Var.getAdapter();
            if (adapter.x0 != null && !adapter.i0) {
                return;
            }
            int i2 = i - 1;
            Object J = h87Var.getAdapter().J(i2);
            int i3 = h87Var.getAdapter().Y;
            int i4 = h87Var.getAdapter().Z;
            if (h87Var.getAdapter().G != null && i2 == 1) {
                TLRPC.Chat chat = h87Var.getAdapter().m0;
                if (chat == null && h87Var.getAdapter().H0 != null) {
                    chat = h87Var.getAdapter().H0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(h87Var.getAdapter().G);
                if (chat != null) {
                    str = "@" + bf2.K(chat, false);
                } else {
                    str = "";
                }
                e87Var.J(i3, i4, o40.l(sb, str, " "), false);
                return;
            } else if (h87Var.getAdapter().G != null && i2 == 0) {
                e87Var.J(i3, i4, o40.l(new StringBuilder(), h87Var.getAdapter().G, " "), false);
                return;
            } else {
                if (J instanceof TLRPC.TL_document) {
                    if (view instanceof scb) {
                        ((scb) view).getSendAnimationData();
                    }
                    TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                    e87Var.F(tL_document, bb7.U(tL_document), h87Var.getAdapter().L(i2));
                } else if (J instanceof TLRPC.Chat) {
                    String K = bf2.K((TLRPC.Chat) J, false);
                    if (K != null) {
                        e87Var.J(i3, i4, jo4.x("@", K, " "), false);
                    }
                } else if (J instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) J;
                    if (tlc.p(user) != null) {
                        e87Var.J(i3, i4, "@" + tlc.p(user) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(jo4.o(tlc.k(user, false), " "));
                        spannableString.setSpan(new pic(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                        e87Var.J(i3, i4, spannableString, false);
                    }
                } else if (J instanceof String) {
                    e87Var.J(i3, i4, J + " ", false);
                } else if (J instanceof my6) {
                    String str2 = ((my6) J).a;
                    e87Var.L(str2);
                    if (str2 != null) {
                        try {
                        } catch (Exception unused) {
                            e87Var.J(i3, i4, str2, true);
                        }
                        if (str2.startsWith("animated_")) {
                            try {
                                fontMetricsInt = e87Var.x();
                            } catch (Exception e) {
                                cg4.g(e, false);
                                fontMetricsInt = null;
                            }
                            long parseLong = Long.parseLong(str2.substring(9));
                            TLRPC.Document e2 = qm.e(glc.t0, parseLong);
                            SpannableString spannableString2 = new SpannableString(bb7.U(e2));
                            if (e2 != null) {
                                bnVar = new bn(e2, fontMetricsInt);
                            } else {
                                bnVar = new bn(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(bnVar, 0, spannableString2.length(), 33);
                            e87Var.J(i3, i4, spannableString2, false);
                            h87Var.o(false);
                        }
                    }
                    e87Var.J(i3, i4, str2, true);
                    h87Var.o(false);
                }
                if (J instanceof TLRPC.BotInlineResult) {
                    TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                    if ((botInlineResult.type.equals("photo") && (botInlineResult.photo != null || botInlineResult.content != null)) || ((botInlineResult.type.equals("gif") && (botInlineResult.document != null || botInlineResult.content != null)) || (botInlineResult.type.equals("video") && botInlineResult.document != null))) {
                        ArrayList arrayList = new ArrayList(h87Var.getAdapter().S);
                        h87Var.R = arrayList;
                        PhotoViewer.r0().T1(null, h87Var.h, h87Var.a);
                        PhotoViewer.r0().o1(arrayList, h87Var.getAdapter().M(i2), 3, false, h87Var.S, null);
                        return;
                    }
                    e87Var.f(botInlineResult, true, 0);
                    return;
                }
                return;
            }
        }
        h87Var.getClass();
    }

    private final void b(int i, View view) {
        qr8 qr8Var = (qr8) this.b;
        HashSet hashSet = qr8Var.q1;
        mr8 mr8Var = qr8Var.i1;
        if (bm.F1((Context) this.c)) {
            ArrayList arrayList = qr8Var.v1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof yub) {
                    int S = mr8Var.S(i) - 1;
                    int Q = mr8Var.Q(i) - 1;
                    if (Q > 0 && S >= 0) {
                        pr8 pr8Var = (pr8) qr8Var.s1.get(S);
                        if (Q == pr8Var.b() && !hashSet.contains(pr8Var)) {
                            if (pr8Var.e && pr8Var.f < pr8Var.b.size()) {
                                int min = Math.min(pr8Var.f + 50, pr8Var.b.size());
                                pr8Var.f = min;
                                if (min == pr8Var.b.size()) {
                                    pr8Var.e = false;
                                }
                                qr8Var.y0(null);
                                mr8Var.X(true);
                                return;
                            }
                            hashSet.add(pr8Var);
                            TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                            tL_messages_getPollVotes.peer = qr8Var.p1;
                            tL_messages_getPollVotes.id = qr8Var.n1.f1();
                            tL_messages_getPollVotes.limit = 50;
                            int i3 = tL_messages_getPollVotes.flags;
                            tL_messages_getPollVotes.option = pr8Var.d;
                            tL_messages_getPollVotes.flags = i3 | 3;
                            tL_messages_getPollVotes.offset = pr8Var.c;
                            ConnectionsManager.getInstance(qr8Var.a).sendRequest(tL_messages_getPollVotes, new ds7(qr8Var, pr8Var, (byte) 8));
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
                        qr8Var.dismiss();
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                            if (S2 instanceof gw1) {
                                if (pollVotesAlert$UserCell.h != null) {
                                    TLRPC.User h = ((gw1) S2).h();
                                    qr8Var.h1.getChildAt(0);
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
        yca ycaVar = (yca) this.b;
        qmb qmbVar = (qmb) this.c;
        e eVar = qmbVar.f;
        uca ucaVar = ycaVar.x;
        hca hcaVar = ycaVar.r;
        if (i >= 0 && i < ucaVar.c.size()) {
            rca rcaVar = (rca) ucaVar.c.get(i);
            TL_stories.StoryView storyView = rcaVar.b;
            TL_stories.StoryReaction storyReaction = rcaVar.c;
            if (storyView instanceof TL_stories.TL_storyView) {
                qmbVar.L(ProfileActivity.b3(storyView.user_id));
            } else if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                eVar.createOverlayStoryViewer().J(ycaVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) rcaVar.b).story, kgb.a(hcaVar));
            } else if (storyReaction instanceof TL_stories.TL_storyReaction) {
                qmbVar.L(ProfileActivity.b3(si3.n(storyReaction.peer_id)));
            } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                ArrayList arrayList = new ArrayList();
                xca xcaVar = ycaVar.F;
                int i2 = 0;
                int i3 = -1;
                if (xcaVar != null) {
                    int size = xcaVar.i.size();
                    while (i2 < ycaVar.F.i.size()) {
                        TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) ycaVar.F.i.get(i2);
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
                    ycaVar.H = new xfb(ycaVar.w, arrayList);
                    ycaVar.I = i2;
                    xca xcaVar2 = ycaVar.F;
                    qmb createOverlayStoryViewer = eVar.createOverlayStoryViewer();
                    Context context = ycaVar.getContext();
                    xfb xfbVar = ycaVar.H;
                    kgb a = kgb.a(hcaVar);
                    a.e = new un9(xcaVar2, (byte) 27);
                    createOverlayStoryViewer.G(context, i3, xfbVar, a);
                    return;
                }
                ycaVar.H = null;
                eVar.createOverlayStoryViewer().J(ycaVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, kgb.a(hcaVar));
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
                qmbVar.L(new gw1(bundle));
            }
        }
    }

    private final void e(int i, View view) {
        jec jecVar = (jec) this.b;
        ayb aybVar = (ayb) this.c;
        iic G = jecVar.a2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = jecVar.T1;
                if (charSequence != null && !jecVar.S1) {
                    bm.g(charSequence);
                }
            } else if (i2 == 2) {
                if (!glc.h(jecVar.a).p()) {
                    if (LaunchActivity.S() != null) {
                        new st8(13, aybVar, jecVar.getContext()).show();
                        return;
                    }
                    return;
                }
                jfc jfcVar = mj7.s1(jecVar.a).l4;
                jfcVar.L(0L, !jfcVar.B(0L));
                jecVar.dismiss();
            }
        }
    }

    @Override
    public final void c(int r43, android.view.View r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0.c(int, android.view.View):void");
    }
}
