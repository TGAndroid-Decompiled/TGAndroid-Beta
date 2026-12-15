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
public final class l0 implements of9 {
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
        d87 d87Var = (d87) this.b;
        a87 a87Var = (a87) this.c;
        if (i != 0) {
            t77 adapter = d87Var.getAdapter();
            if (adapter.x0 != null && !adapter.i0) {
                return;
            }
            int i2 = i - 1;
            Object J = d87Var.getAdapter().J(i2);
            int i3 = d87Var.getAdapter().Y;
            int i4 = d87Var.getAdapter().Z;
            if (d87Var.getAdapter().G != null && i2 == 1) {
                TLRPC.Chat chat = d87Var.getAdapter().m0;
                if (chat == null && d87Var.getAdapter().H0 != null) {
                    chat = d87Var.getAdapter().H0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(d87Var.getAdapter().G);
                if (chat != null) {
                    str = "@" + bf2.K(chat, false);
                } else {
                    str = "";
                }
                a87Var.J(i3, i4, o40.l(sb, str, " "), false);
                return;
            } else if (d87Var.getAdapter().G != null && i2 == 0) {
                a87Var.J(i3, i4, o40.l(new StringBuilder(), d87Var.getAdapter().G, " "), false);
                return;
            } else {
                if (J instanceof TLRPC.TL_document) {
                    if (view instanceof ocb) {
                        ((ocb) view).getSendAnimationData();
                    }
                    TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                    a87Var.E(tL_document, xa7.U(tL_document), d87Var.getAdapter().L(i2));
                } else if (J instanceof TLRPC.Chat) {
                    String K = bf2.K((TLRPC.Chat) J, false);
                    if (K != null) {
                        a87Var.J(i3, i4, go4.x("@", K, " "), false);
                    }
                } else if (J instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) J;
                    if (klc.p(user) != null) {
                        a87Var.J(i3, i4, "@" + klc.p(user) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(go4.o(klc.k(user, false), " "));
                        spannableString.setSpan(new gic(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                        a87Var.J(i3, i4, spannableString, false);
                    }
                } else if (J instanceof String) {
                    a87Var.J(i3, i4, J + " ", false);
                } else if (J instanceof iy6) {
                    String str2 = ((iy6) J).a;
                    a87Var.L(str2);
                    if (str2 != null) {
                        try {
                        } catch (Exception unused) {
                            a87Var.J(i3, i4, str2, true);
                        }
                        if (str2.startsWith("animated_")) {
                            try {
                                fontMetricsInt = a87Var.u();
                            } catch (Exception e) {
                                zf4.g(e, false);
                                fontMetricsInt = null;
                            }
                            long parseLong = Long.parseLong(str2.substring(9));
                            TLRPC.Document e2 = qm.e(wkc.t0, parseLong);
                            SpannableString spannableString2 = new SpannableString(xa7.U(e2));
                            if (e2 != null) {
                                bnVar = new bn(e2, fontMetricsInt);
                            } else {
                                bnVar = new bn(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(bnVar, 0, spannableString2.length(), 33);
                            a87Var.J(i3, i4, spannableString2, false);
                            d87Var.o(false);
                        }
                    }
                    a87Var.J(i3, i4, str2, true);
                    d87Var.o(false);
                }
                if (J instanceof TLRPC.BotInlineResult) {
                    TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                    if ((botInlineResult.type.equals("photo") && (botInlineResult.photo != null || botInlineResult.content != null)) || ((botInlineResult.type.equals("gif") && (botInlineResult.document != null || botInlineResult.content != null)) || (botInlineResult.type.equals("video") && botInlineResult.document != null))) {
                        ArrayList arrayList = new ArrayList(d87Var.getAdapter().S);
                        d87Var.R = arrayList;
                        PhotoViewer.r0().T1(null, d87Var.h, d87Var.a);
                        PhotoViewer.r0().o1(arrayList, d87Var.getAdapter().M(i2), 3, false, d87Var.S, null);
                        return;
                    }
                    a87Var.f(botInlineResult, true, 0);
                    return;
                }
                return;
            }
        }
        d87Var.getClass();
    }

    private final void b(int i, View view) {
        mr8 mr8Var = (mr8) this.b;
        HashSet hashSet = mr8Var.q1;
        ir8 ir8Var = mr8Var.i1;
        if (bm.F1((Context) this.c)) {
            ArrayList arrayList = mr8Var.v1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof pub) {
                    int S = ir8Var.S(i) - 1;
                    int Q = ir8Var.Q(i) - 1;
                    if (Q > 0 && S >= 0) {
                        lr8 lr8Var = (lr8) mr8Var.s1.get(S);
                        if (Q == lr8Var.b() && !hashSet.contains(lr8Var)) {
                            if (lr8Var.e && lr8Var.f < lr8Var.b.size()) {
                                int min = Math.min(lr8Var.f + 50, lr8Var.b.size());
                                lr8Var.f = min;
                                if (min == lr8Var.b.size()) {
                                    lr8Var.e = false;
                                }
                                mr8Var.y0(null);
                                ir8Var.X(true);
                                return;
                            }
                            hashSet.add(lr8Var);
                            TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                            tL_messages_getPollVotes.peer = mr8Var.p1;
                            tL_messages_getPollVotes.id = mr8Var.n1.f1();
                            tL_messages_getPollVotes.limit = 50;
                            int i3 = tL_messages_getPollVotes.flags;
                            tL_messages_getPollVotes.option = lr8Var.d;
                            tL_messages_getPollVotes.flags = i3 | 3;
                            tL_messages_getPollVotes.offset = lr8Var.c;
                            ConnectionsManager.getInstance(mr8Var.a).sendRequest(tL_messages_getPollVotes, new zr7(mr8Var, lr8Var, (byte) 8));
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
                        mr8Var.dismiss();
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                            if (S2 instanceof gw1) {
                                if (pollVotesAlert$UserCell.h != null) {
                                    TLRPC.User h = ((gw1) S2).h();
                                    mr8Var.h1.getChildAt(0);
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
        uca ucaVar = (uca) this.b;
        gmb gmbVar = (gmb) this.c;
        e eVar = gmbVar.f;
        qca qcaVar = ucaVar.x;
        dca dcaVar = ucaVar.r;
        if (i >= 0 && i < qcaVar.c.size()) {
            nca ncaVar = (nca) qcaVar.c.get(i);
            TL_stories.StoryView storyView = ncaVar.b;
            TL_stories.StoryReaction storyReaction = ncaVar.c;
            if (storyView instanceof TL_stories.TL_storyView) {
                gmbVar.L(ProfileActivity.b3(storyView.user_id));
            } else if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                eVar.createOverlayStoryViewer().J(ucaVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) ncaVar.b).story, ggb.a(dcaVar));
            } else if (storyReaction instanceof TL_stories.TL_storyReaction) {
                gmbVar.L(ProfileActivity.b3(ri3.n(storyReaction.peer_id)));
            } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                ArrayList arrayList = new ArrayList();
                tca tcaVar = ucaVar.F;
                int i2 = 0;
                int i3 = -1;
                if (tcaVar != null) {
                    int size = tcaVar.i.size();
                    while (i2 < ucaVar.F.i.size()) {
                        TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) ucaVar.F.i.get(i2);
                        if ((storyReaction2 instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction2).story) != null) {
                            storyItem.dialogId = ri3.n(tL_storyReactionPublicRepost.peer_id);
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
                    ucaVar.H = new tfb(ucaVar.w, arrayList);
                    ucaVar.I = i2;
                    tca tcaVar2 = ucaVar.F;
                    gmb createOverlayStoryViewer = eVar.createOverlayStoryViewer();
                    Context context = ucaVar.getContext();
                    tfb tfbVar = ucaVar.H;
                    ggb a = ggb.a(dcaVar);
                    a.e = new qn9(tcaVar2, (byte) 27);
                    createOverlayStoryViewer.G(context, i3, tfbVar, a);
                    return;
                }
                ucaVar.H = null;
                eVar.createOverlayStoryViewer().J(ucaVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, ggb.a(dcaVar));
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
                long n = ri3.n(message.peer_id);
                if (n >= 0) {
                    bundle.putLong("user_id", n);
                } else {
                    bundle.putLong("chat_id", -n);
                }
                bundle.putInt("message_id", message.id);
                gmbVar.L(new gw1(bundle));
            }
        }
    }

    private final void e(int i, View view) {
        aec aecVar = (aec) this.b;
        rxb rxbVar = (rxb) this.c;
        zhc G = aecVar.a2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = aecVar.T1;
                if (charSequence != null && !aecVar.S1) {
                    bm.g(charSequence);
                }
            } else if (i2 == 2) {
                if (!wkc.h(aecVar.a).p()) {
                    if (LaunchActivity.S() != null) {
                        new ot8(13, rxbVar, aecVar.getContext()).show();
                        return;
                    }
                    return;
                }
                afc afcVar = ij7.s1(aecVar.a).l4;
                afcVar.L(0L, !afcVar.B(0L));
                aecVar.dismiss();
            }
        }
    }

    @Override
    public final void c(int r43, android.view.View r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0.c(int, android.view.View):void");
    }
}
