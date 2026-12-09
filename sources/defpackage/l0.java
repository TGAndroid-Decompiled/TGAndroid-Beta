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
public final class l0 implements ve9 {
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
        u77 u77Var = (u77) this.b;
        r77 r77Var = (r77) this.c;
        if (i != 0) {
            k77 adapter = u77Var.getAdapter();
            if (adapter.x0 != null && !adapter.i0) {
                return;
            }
            int i2 = i - 1;
            Object J = u77Var.getAdapter().J(i2);
            int i3 = u77Var.getAdapter().Y;
            int i4 = u77Var.getAdapter().Z;
            if (u77Var.getAdapter().G != null && i2 == 1) {
                TLRPC.Chat chat = u77Var.getAdapter().m0;
                if (chat == null && u77Var.getAdapter().H0 != null) {
                    chat = u77Var.getAdapter().H0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(u77Var.getAdapter().G);
                if (chat != null) {
                    str = "@" + we2.K(chat, false);
                } else {
                    str = "";
                }
                r77Var.G0(i3, i4, k10.k(sb, str, " "), false);
                return;
            } else if (u77Var.getAdapter().G != null && i2 == 0) {
                r77Var.G0(i3, i4, k10.k(new StringBuilder(), u77Var.getAdapter().G, " "), false);
                return;
            } else {
                if (J instanceof TLRPC.TL_document) {
                    if (view instanceof fbb) {
                        ((fbb) view).getSendAnimationData();
                    }
                    TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                    r77Var.u0(tL_document, pa7.U(tL_document), u77Var.getAdapter().L(i2));
                } else if (J instanceof TLRPC.Chat) {
                    String K = we2.K((TLRPC.Chat) J, false);
                    if (K != null) {
                        r77Var.G0(i3, i4, bh4.y("@", K, " "), false);
                    }
                } else if (J instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) J;
                    if (bkc.p(user) != null) {
                        r77Var.G0(i3, i4, "@" + bkc.p(user) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(bh4.o(bkc.k(user, false), " "));
                        spannableString.setSpan(new zgc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                        r77Var.G0(i3, i4, spannableString, false);
                    }
                } else if (J instanceof String) {
                    r77Var.G0(i3, i4, J + " ", false);
                } else if (J instanceof zx6) {
                    String str2 = ((zx6) J).a;
                    r77Var.M0(str2);
                    if (str2 != null) {
                        try {
                        } catch (Exception unused) {
                            r77Var.G0(i3, i4, str2, true);
                        }
                        if (str2.startsWith("animated_")) {
                            try {
                                fontMetricsInt = r77Var.g0();
                            } catch (Exception e) {
                                mf4.g(e, false);
                                fontMetricsInt = null;
                            }
                            long parseLong = Long.parseLong(str2.substring(9));
                            TLRPC.Document e2 = qm.e(njc.t0, parseLong);
                            SpannableString spannableString2 = new SpannableString(pa7.U(e2));
                            if (e2 != null) {
                                bnVar = new bn(e2, fontMetricsInt);
                            } else {
                                bnVar = new bn(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(bnVar, 0, spannableString2.length(), 33);
                            r77Var.G0(i3, i4, spannableString2, false);
                            u77Var.o(false);
                        }
                    }
                    r77Var.G0(i3, i4, str2, true);
                    u77Var.o(false);
                }
                if (J instanceof TLRPC.BotInlineResult) {
                    TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                    if ((botInlineResult.type.equals("photo") && (botInlineResult.photo != null || botInlineResult.content != null)) || ((botInlineResult.type.equals("gif") && (botInlineResult.document != null || botInlineResult.content != null)) || (botInlineResult.type.equals("video") && botInlineResult.document != null))) {
                        ArrayList arrayList = new ArrayList(u77Var.getAdapter().S);
                        u77Var.R = arrayList;
                        PhotoViewer.r0().T1(null, u77Var.h, u77Var.a);
                        PhotoViewer.r0().o1(arrayList, u77Var.getAdapter().M(i2), 3, false, u77Var.S, null);
                        return;
                    }
                    r77Var.G(botInlineResult, true, 0);
                    return;
                }
                return;
            }
        }
        u77Var.getClass();
    }

    private final void b(int i, View view) {
        wq8 wq8Var = (wq8) this.b;
        HashSet hashSet = wq8Var.q1;
        sq8 sq8Var = wq8Var.i1;
        if (bm.F1((Context) this.c)) {
            ArrayList arrayList = wq8Var.v1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof gtb) {
                    int S = sq8Var.S(i) - 1;
                    int Q = sq8Var.Q(i) - 1;
                    if (Q > 0 && S >= 0) {
                        vq8 vq8Var = (vq8) wq8Var.s1.get(S);
                        if (Q == vq8Var.b() && !hashSet.contains(vq8Var)) {
                            if (vq8Var.e && vq8Var.f < vq8Var.b.size()) {
                                int min = Math.min(vq8Var.f + 50, vq8Var.b.size());
                                vq8Var.f = min;
                                if (min == vq8Var.b.size()) {
                                    vq8Var.e = false;
                                }
                                wq8Var.y0(null);
                                sq8Var.X(true);
                                return;
                            }
                            hashSet.add(vq8Var);
                            TLRPC.TL_messages_getPollVotes tL_messages_getPollVotes = new TLRPC.TL_messages_getPollVotes();
                            tL_messages_getPollVotes.peer = wq8Var.p1;
                            tL_messages_getPollVotes.id = wq8Var.n1.f1();
                            tL_messages_getPollVotes.limit = 50;
                            int i3 = tL_messages_getPollVotes.flags;
                            tL_messages_getPollVotes.option = vq8Var.d;
                            tL_messages_getPollVotes.flags = i3 | 3;
                            tL_messages_getPollVotes.offset = vq8Var.c;
                            ConnectionsManager.getInstance(wq8Var.a).sendRequest(tL_messages_getPollVotes, new qr7(wq8Var, vq8Var, (byte) 8));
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
                        wq8Var.dismiss();
                        e S2 = LaunchActivity.S();
                        if (S2 != null) {
                            ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                            if (S2 instanceof kw1) {
                                if (pollVotesAlert$UserCell.h != null) {
                                    TLRPC.User i4 = ((kw1) S2).i();
                                    wq8Var.h1.getChildAt(0);
                                    if (i4 != null && i4.id == pollVotesAlert$UserCell.h.id) {
                                        i2 = 1;
                                    }
                                    profileActivity.I3(i2);
                                } else {
                                    TLRPC.Chat chat = ((kw1) S2).e;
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
        xba xbaVar = (xba) this.b;
        zkb zkbVar = (zkb) this.c;
        e eVar = zkbVar.f;
        tba tbaVar = xbaVar.x;
        gba gbaVar = xbaVar.r;
        if (i >= 0 && i < tbaVar.c.size()) {
            qba qbaVar = (qba) tbaVar.c.get(i);
            TL_stories.StoryView storyView = qbaVar.b;
            TL_stories.StoryReaction storyReaction = qbaVar.c;
            if (storyView instanceof TL_stories.TL_storyView) {
                zkbVar.L(ProfileActivity.a3(storyView.user_id));
            } else if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                eVar.createOverlayStoryViewer().J(xbaVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) qbaVar.b).story, zeb.a(gbaVar));
            } else if (storyReaction instanceof TL_stories.TL_storyReaction) {
                zkbVar.L(ProfileActivity.a3(gi3.n(storyReaction.peer_id)));
            } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                ArrayList arrayList = new ArrayList();
                wba wbaVar = xbaVar.F;
                int i2 = 0;
                int i3 = -1;
                if (wbaVar != null) {
                    int size = wbaVar.i.size();
                    while (i2 < xbaVar.F.i.size()) {
                        TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) xbaVar.F.i.get(i2);
                        if ((storyReaction2 instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction2).story) != null) {
                            storyItem.dialogId = gi3.n(tL_storyReactionPublicRepost.peer_id);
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
                    xbaVar.H = new meb(xbaVar.w, arrayList);
                    xbaVar.I = i2;
                    wba wbaVar2 = xbaVar.F;
                    zkb createOverlayStoryViewer = eVar.createOverlayStoryViewer();
                    Context context = xbaVar.getContext();
                    meb mebVar = xbaVar.H;
                    zeb a = zeb.a(gbaVar);
                    a.e = new qj9(wbaVar2, (byte) 27);
                    createOverlayStoryViewer.G(context, i3, mebVar, a);
                    return;
                }
                xbaVar.H = null;
                eVar.createOverlayStoryViewer().J(xbaVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, zeb.a(gbaVar));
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
                long n = gi3.n(message.peer_id);
                if (n >= 0) {
                    bundle.putLong("user_id", n);
                } else {
                    bundle.putLong("chat_id", -n);
                }
                bundle.putInt("message_id", message.id);
                zkbVar.L(new kw1(bundle));
            }
        }
    }

    private final void e(int i, View view) {
        z8c z8cVar = (z8c) this.b;
        EditText editText = z8cVar.w;
        long a = ((v8c) z8cVar.s.c.get(i)).a();
        kw1 kw1Var = ((nt1) this.c).a;
        if (kw1Var.c8()) {
            kw1Var.ya(a);
        } else {
            x9c x9cVar = kw1Var.g2;
            if (x9cVar != null) {
                x9cVar.k(a, false);
            }
        }
        boolean h = z8cVar.h();
        z8cVar.V = 0L;
        z8cVar.W = null;
        if (editText.length() > 0) {
            editText.setText("");
        } else if (h) {
            z8cVar.l(false);
            z8cVar.n();
        }
        editText.clearFocus();
        z8cVar.d();
    }

    private final void f(int i, View view) {
        ncc nccVar = (ncc) this.b;
        iwb iwbVar = (iwb) this.c;
        sgc G = nccVar.a2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = nccVar.T1;
                if (charSequence != null && !nccVar.S1) {
                    bm.g(charSequence);
                }
            } else if (i2 == 2) {
                if (!njc.h(nccVar.a).p()) {
                    if (LaunchActivity.S() != null) {
                        new ys8(13, iwbVar, nccVar.getContext()).show();
                        return;
                    }
                    return;
                }
                ndc ndcVar = xi7.s1(nccVar.a).l4;
                ndcVar.L(0L, !ndcVar.B(0L));
                nccVar.dismiss();
            }
        }
    }

    @Override
    public final void d(int r42, android.view.View r43) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l0.d(int, android.view.View):void");
    }
}
