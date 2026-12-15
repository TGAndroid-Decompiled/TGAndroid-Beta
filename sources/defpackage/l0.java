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
public final class l0 implements uf9 {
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
        j87 j87Var = (j87) this.b;
        g87 g87Var = (g87) this.c;
        if (i != 0) {
            z77 adapter = j87Var.getAdapter();
            if (adapter.x0 != null && !adapter.i0) {
                return;
            }
            int i2 = i - 1;
            Object J = j87Var.getAdapter().J(i2);
            int i3 = j87Var.getAdapter().Y;
            int i4 = j87Var.getAdapter().Z;
            if (j87Var.getAdapter().G != null && i2 == 1) {
                TLRPC.Chat chat = j87Var.getAdapter().m0;
                if (chat == null && j87Var.getAdapter().H0 != null) {
                    chat = j87Var.getAdapter().H0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(j87Var.getAdapter().G);
                if (chat != null) {
                    str = "@" + bf2.K(chat, false);
                } else {
                    str = "";
                }
                g87Var.J(i3, i4, o40.l(sb, str, " "), false);
                return;
            } else if (j87Var.getAdapter().G != null && i2 == 0) {
                g87Var.J(i3, i4, o40.l(new StringBuilder(), j87Var.getAdapter().G, " "), false);
                return;
            } else {
                if (J instanceof TLRPC.TL_document) {
                    if (view instanceof ucb) {
                        ((ucb) view).getSendAnimationData();
                    }
                    TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                    g87Var.F(tL_document, db7.U(tL_document), j87Var.getAdapter().L(i2));
                } else if (J instanceof TLRPC.Chat) {
                    String K = bf2.K((TLRPC.Chat) J, false);
                    if (K != null) {
                        g87Var.J(i3, i4, jo4.x("@", K, " "), false);
                    }
                } else if (J instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) J;
                    if (wlc.p(user) != null) {
                        g87Var.J(i3, i4, "@" + wlc.p(user) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(jo4.o(wlc.k(user, false), " "));
                        spannableString.setSpan(new ric(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                        g87Var.J(i3, i4, spannableString, false);
                    }
                } else if (J instanceof String) {
                    g87Var.J(i3, i4, J + " ", false);
                } else if (J instanceof oy6) {
                    String str2 = ((oy6) J).a;
                    g87Var.L(str2);
                    if (str2 != null) {
                        try {
                        } catch (Exception unused) {
                            g87Var.J(i3, i4, str2, true);
                        }
                        if (str2.startsWith("animated_")) {
                            try {
                                fontMetricsInt = g87Var.x();
                            } catch (Exception e) {
                                cg4.g(e, false);
                                fontMetricsInt = null;
                            }
                            long parseLong = Long.parseLong(str2.substring(9));
                            TLRPC.Document e2 = qm.e(ilc.t0, parseLong);
                            SpannableString spannableString2 = new SpannableString(db7.U(e2));
                            if (e2 != null) {
                                bnVar = new bn(e2, fontMetricsInt);
                            } else {
                                bnVar = new bn(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(bnVar, 0, spannableString2.length(), 33);
                            g87Var.J(i3, i4, spannableString2, false);
                            j87Var.o(false);
                        }
                    }
                    g87Var.J(i3, i4, str2, true);
                    j87Var.o(false);
                }
                if (J instanceof TLRPC.BotInlineResult) {
                    TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                    if ((botInlineResult.type.equals("photo") && (botInlineResult.photo != null || botInlineResult.content != null)) || ((botInlineResult.type.equals("gif") && (botInlineResult.document != null || botInlineResult.content != null)) || (botInlineResult.type.equals("video") && botInlineResult.document != null))) {
                        ArrayList arrayList = new ArrayList(j87Var.getAdapter().S);
                        j87Var.R = arrayList;
                        PhotoViewer.r0().T1(null, j87Var.h, j87Var.a);
                        PhotoViewer.r0().o1(arrayList, j87Var.getAdapter().M(i2), 3, false, j87Var.S, null);
                        return;
                    }
                    g87Var.f(botInlineResult, true, 0);
                    return;
                }
                return;
            }
        }
        j87Var.getClass();
    }

    private final void b(int i, View view) {
        sr8 sr8Var = (sr8) this.b;
        HashSet hashSet = sr8Var.q1;
        or8 or8Var = sr8Var.i1;
        if (bm.F1((Context) this.c)) {
            ArrayList arrayList = sr8Var.v1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof avb) {
                    int S = or8Var.S(i) - 1;
                    int Q = or8Var.Q(i) - 1;
                    if (Q > 0 && S >= 0) {
                        rr8 rr8Var = (rr8) sr8Var.s1.get(S);
                        if (Q == rr8Var.b() && !hashSet.contains(rr8Var)) {
                            if (rr8Var.e && rr8Var.f < rr8Var.b.size()) {
                                int min = Math.min(rr8Var.f + 50, rr8Var.b.size());
                                rr8Var.f = min;
                                if (min == rr8Var.b.size()) {
                                    rr8Var.e = false;
                                }
                                sr8Var.y0(null);
                                or8Var.X(true);
                                return;
                            }
                            hashSet.add(rr8Var);
                            TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                            tL_messages_getPollVotes.peer = sr8Var.p1;
                            tL_messages_getPollVotes.id = sr8Var.n1.f1();
                            tL_messages_getPollVotes.limit = 50;
                            int i3 = tL_messages_getPollVotes.flags;
                            tL_messages_getPollVotes.option = rr8Var.d;
                            tL_messages_getPollVotes.flags = i3 | 3;
                            tL_messages_getPollVotes.offset = rr8Var.c;
                            ConnectionsManager.getInstance(sr8Var.a).sendRequest(tL_messages_getPollVotes, new fs7(sr8Var, rr8Var, (byte) 8));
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
                        sr8Var.dismiss();
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                            if (S2 instanceof gw1) {
                                if (pollVotesAlert$UserCell.h != null) {
                                    TLRPC.User h = ((gw1) S2).h();
                                    sr8Var.h1.getChildAt(0);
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
        ada adaVar = (ada) this.b;
        smb smbVar = (smb) this.c;
        e eVar = smbVar.f;
        wca wcaVar = adaVar.x;
        jca jcaVar = adaVar.r;
        if (i >= 0 && i < wcaVar.c.size()) {
            tca tcaVar = (tca) wcaVar.c.get(i);
            TL_stories.StoryView storyView = tcaVar.b;
            TL_stories.StoryReaction storyReaction = tcaVar.c;
            if (storyView instanceof TL_stories.TL_storyView) {
                smbVar.L(ProfileActivity.b3(storyView.user_id));
            } else if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                eVar.createOverlayStoryViewer().J(adaVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) tcaVar.b).story, mgb.a(jcaVar));
            } else if (storyReaction instanceof TL_stories.TL_storyReaction) {
                smbVar.L(ProfileActivity.b3(si3.n(storyReaction.peer_id)));
            } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                ArrayList arrayList = new ArrayList();
                zca zcaVar = adaVar.F;
                int i2 = 0;
                int i3 = -1;
                if (zcaVar != null) {
                    int size = zcaVar.i.size();
                    while (i2 < adaVar.F.i.size()) {
                        TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) adaVar.F.i.get(i2);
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
                    adaVar.H = new zfb(adaVar.w, arrayList);
                    adaVar.I = i2;
                    zca zcaVar2 = adaVar.F;
                    smb createOverlayStoryViewer = eVar.createOverlayStoryViewer();
                    Context context = adaVar.getContext();
                    zfb zfbVar = adaVar.H;
                    mgb a = mgb.a(jcaVar);
                    a.e = new wn9(zcaVar2, (byte) 27);
                    createOverlayStoryViewer.G(context, i3, zfbVar, a);
                    return;
                }
                adaVar.H = null;
                eVar.createOverlayStoryViewer().J(adaVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, mgb.a(jcaVar));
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
                smbVar.L(new gw1(bundle));
            }
        }
    }

    private final void e(int i, View view) {
        lec lecVar = (lec) this.b;
        cyb cybVar = (cyb) this.c;
        kic G = lecVar.a2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = lecVar.T1;
                if (charSequence != null && !lecVar.S1) {
                    bm.g(charSequence);
                }
            } else if (i2 == 2) {
                if (!ilc.h(lecVar.a).p()) {
                    if (LaunchActivity.S() != null) {
                        new ut8(13, cybVar, lecVar.getContext()).show();
                        return;
                    }
                    return;
                }
                lfc lfcVar = oj7.s1(lecVar.a).l4;
                lfcVar.L(0L, !lfcVar.B(0L));
                lecVar.dismiss();
            }
        }
    }

    @Override
    public final void c(int r43, android.view.View r44) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0.c(int, android.view.View):void");
    }
}
