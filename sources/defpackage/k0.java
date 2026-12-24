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
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_fragment_assignUsername;
import org.telegram.tlgen.TLMethod_messages_getPollVotes;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;
public final class k0 implements io9 {
    public final byte a;
    public final Object b;
    public final Object c;

    public k0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a(int i, View view) {
        Paint.FontMetricsInt fontMetricsInt;
        co coVar;
        String str;
        mf7 mf7Var = (mf7) this.b;
        jf7 jf7Var = (jf7) this.c;
        if (i != 0) {
            cf7 adapter = mf7Var.getAdapter();
            if (adapter.A0 != null && !adapter.l0) {
                return;
            }
            int i2 = i - 1;
            Object J = mf7Var.getAdapter().J(i2);
            int i3 = mf7Var.getAdapter().b0;
            int i4 = mf7Var.getAdapter().c0;
            if (mf7Var.getAdapter().J != null && i2 == 1) {
                TLRPC.Chat chat = mf7Var.getAdapter().p0;
                if (chat == null && mf7Var.getAdapter().K0 != null) {
                    chat = mf7Var.getAdapter().K0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(mf7Var.getAdapter().J);
                if (chat != null) {
                    str = "@" + hh2.K(chat, false);
                } else {
                    str = "";
                }
                jf7Var.W(i3, i4, y50.k(sb, str, " "), false);
                return;
            } else if (mf7Var.getAdapter().J != null && i2 == 0) {
                jf7Var.W(i3, i4, y50.k(new StringBuilder(), mf7Var.getAdapter().J, " "), false);
                return;
            } else {
                if (J instanceof TLRPC.TL_document) {
                    if (view instanceof jmb) {
                        ((jmb) view).getSendAnimationData();
                    }
                    TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                    jf7Var.J(tL_document, fi7.V(tL_document), mf7Var.getAdapter().L(i2));
                } else if (J instanceof TLRPC.Chat) {
                    String K = hh2.K((TLRPC.Chat) J, false);
                    if (K != null) {
                        jf7Var.W(i3, i4, yz6.m("@", K, " "), false);
                    }
                } else if (J instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) J;
                    if (uwc.p(user) != null) {
                        jf7Var.W(i3, i4, "@" + uwc.p(user) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(rl4.q(uwc.k(user, false), " "));
                        spannableString.setSpan(new otc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                        jf7Var.W(i3, i4, spannableString, false);
                    }
                } else if (J instanceof String) {
                    jf7Var.W(i3, i4, J + " ", false);
                } else if (J instanceof t57) {
                    String str2 = ((t57) J).a;
                    jf7Var.X(str2);
                    if (str2 != null) {
                        try {
                        } catch (Exception unused) {
                            jf7Var.W(i3, i4, str2, true);
                        }
                        if (str2.startsWith("animated_")) {
                            try {
                                fontMetricsInt = jf7Var.E();
                            } catch (Exception e) {
                                tk4.g(e, false);
                                fontMetricsInt = null;
                            }
                            long parseLong = Long.parseLong(str2.substring(9));
                            TLRPC.Document e2 = rn.e(hwc.w0, parseLong);
                            SpannableString spannableString2 = new SpannableString(fi7.V(e2));
                            if (e2 != null) {
                                coVar = new co(e2, fontMetricsInt);
                            } else {
                                coVar = new co(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(coVar, 0, spannableString2.length(), 33);
                            jf7Var.W(i3, i4, spannableString2, false);
                            mf7Var.o(false);
                        }
                    }
                    jf7Var.W(i3, i4, str2, true);
                    mf7Var.o(false);
                }
                if (J instanceof TLRPC.BotInlineResult) {
                    TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                    if ((botInlineResult.type.equals("photo") && (botInlineResult.photo != null || botInlineResult.content != null)) || ((botInlineResult.type.equals("gif") && (botInlineResult.document != null || botInlineResult.content != null)) || (botInlineResult.type.equals("video") && botInlineResult.document != null))) {
                        ArrayList arrayList = new ArrayList(mf7Var.getAdapter().V);
                        mf7Var.U = arrayList;
                        PhotoViewer.r0().U1(null, mf7Var.h, mf7Var.a);
                        PhotoViewer.r0().p1(arrayList, mf7Var.getAdapter().M(i2), 3, false, mf7Var.V, null);
                        return;
                    }
                    jf7Var.t(botInlineResult, true, 0);
                    return;
                }
                return;
            }
        }
        mf7Var.getClass();
    }

    private final void b(int i, View view) {
        wz8 wz8Var = (wz8) this.b;
        HashSet hashSet = wz8Var.t1;
        sz8 sz8Var = wz8Var.l1;
        if (cn.G1((Context) this.c)) {
            ArrayList arrayList = wz8Var.y1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof c5c) {
                    int S = sz8Var.S(i) - 1;
                    int Q = sz8Var.Q(i) - 1;
                    if (Q > 0 && S >= 0) {
                        vz8 vz8Var = (vz8) wz8Var.v1.get(S);
                        if (Q == vz8Var.b() && !hashSet.contains(vz8Var)) {
                            if (vz8Var.e && vz8Var.f < vz8Var.b.size()) {
                                int min = Math.min(vz8Var.f + 50, vz8Var.b.size());
                                vz8Var.f = min;
                                if (min == vz8Var.b.size()) {
                                    vz8Var.e = false;
                                }
                                wz8Var.z0(null);
                                sz8Var.X(true);
                                return;
                            }
                            hashSet.add(vz8Var);
                            TLMethod_messages_getPollVotes tLMethod_messages_getPollVotes = new TLMethod_messages_getPollVotes();
                            tLMethod_messages_getPollVotes.peer = wz8Var.s1;
                            tLMethod_messages_getPollVotes.id = wz8Var.q1.i1();
                            tLMethod_messages_getPollVotes.limit = 50;
                            tLMethod_messages_getPollVotes.option = vz8Var.d;
                            tLMethod_messages_getPollVotes.offset = vz8Var.c;
                            ConnectionsManager.getInstance(wz8Var.a).sendRequest(tLMethod_messages_getPollVotes, new al7(wz8Var, vz8Var, (byte) 11));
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
                        wz8Var.dismiss();
                        e T = LaunchActivity.T();
                        if (T != null) {
                            ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                            if (T instanceof yx1) {
                                if (pollVotesAlert$UserCell.h != null) {
                                    TLRPC.User j = ((yx1) T).j();
                                    wz8Var.k1.getChildAt(0);
                                    if (j != null && j.id == pollVotesAlert$UserCell.h.id) {
                                        i2 = 1;
                                    }
                                    profileActivity.V3(i2);
                                } else {
                                    TLRPC.Chat chat = ((yx1) T).e;
                                    if (chat != null && chat.id == pollVotesAlert$UserCell.n.id) {
                                        i2 = 1;
                                    }
                                    profileActivity.V3(i2);
                                }
                            }
                            T.presentFragment(profileActivity);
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
        mma mmaVar = (mma) this.b;
        lwb lwbVar = (lwb) this.c;
        e eVar = lwbVar.f;
        ima imaVar = mmaVar.x;
        vla vlaVar = mmaVar.r;
        if (i >= 0 && i < imaVar.c.size()) {
            fma fmaVar = (fma) imaVar.c.get(i);
            TL_stories.StoryView storyView = fmaVar.b;
            TL_stories.StoryReaction storyReaction = fmaVar.c;
            if (storyView instanceof TL_stories.TL_storyView) {
                lwbVar.L(ProfileActivity.m3(storyView.user_id));
            } else if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                eVar.createOverlayStoryViewer().J(mmaVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) fmaVar.b).story, cqb.a(vlaVar));
            } else if (storyReaction instanceof TL_stories.TL_storyReaction) {
                lwbVar.L(ProfileActivity.m3(km3.n(storyReaction.peer_id)));
            } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                ArrayList arrayList = new ArrayList();
                lma lmaVar = mmaVar.I;
                int i2 = 0;
                int i3 = -1;
                if (lmaVar != null) {
                    int size = lmaVar.i.size();
                    while (i2 < mmaVar.I.i.size()) {
                        TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) mmaVar.I.i.get(i2);
                        if ((storyReaction2 instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction2).story) != null) {
                            storyItem.dialogId = km3.n(tL_storyReactionPublicRepost.peer_id);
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
                    mmaVar.K = new opb(mmaVar.w, arrayList);
                    mmaVar.L = i2;
                    lma lmaVar2 = mmaVar.I;
                    lwb createOverlayStoryViewer = eVar.createOverlayStoryViewer();
                    Context context = mmaVar.getContext();
                    opb opbVar = mmaVar.K;
                    cqb a = cqb.a(vlaVar);
                    a.e = new wka(lmaVar2, (byte) 2);
                    createOverlayStoryViewer.G(context, i3, opbVar, a);
                    return;
                }
                mmaVar.K = null;
                eVar.createOverlayStoryViewer().J(mmaVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, cqb.a(vlaVar));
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
                long n = km3.n(message.peer_id);
                if (n >= 0) {
                    bundle.putLong("user_id", n);
                } else {
                    bundle.putLong("chat_id", -n);
                }
                bundle.putInt("message_id", message.id);
                lwbVar.L(new yx1(bundle));
            }
        }
    }

    private final void e(int i, View view) {
        jlc jlcVar = (jlc) this.b;
        EditText editText = jlcVar.w;
        long a = ((flc) jlcVar.s.c.get(i)).a();
        yx1 yx1Var = ((av1) this.c).a;
        if (yx1Var.j8()) {
            yx1Var.Fa(a);
        } else {
            imc imcVar = yx1Var.k2;
            if (imcVar != null) {
                imcVar.k(a, false);
            }
        }
        if (editText.length() > 0) {
            editText.setText("");
        }
        editText.clearFocus();
        jlcVar.d();
    }

    private final void f(int i, View view) {
        gpc gpcVar = (gpc) this.b;
        h8c h8cVar = (h8c) this.c;
        htc G = gpcVar.d2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = gpcVar.W1;
                if (charSequence != null && !gpcVar.V1) {
                    cn.g(charSequence);
                }
            } else if (i2 == 2) {
                if (!hwc.h(gpcVar.a).p()) {
                    if (LaunchActivity.T() != null) {
                        new z19(13, h8cVar, gpcVar.getContext()).show();
                        return;
                    }
                    return;
                }
                hqc hqcVar = pq7.v1(gpcVar.a).o4;
                hqcVar.L(0L, !hqcVar.B(0L));
                gpcVar.dismiss();
            }
        }
    }

    private final void g(int i, View view) {
        TLObject N0;
        String a0;
        String str;
        lxc lxcVar = (lxc) this.c;
        htc G = ((mxc) this.b).S1.G(i - 1);
        if (G != null && G.J(kxc.class) && !G.e) {
            boolean z = lxcVar.p;
            String str2 = lxcVar.d;
            int i2 = lxcVar.b;
            if (!z) {
                Object obj = G.H;
                if (obj == null) {
                    if (!c.F(i2).R()) {
                        nxc.j(lxcVar.o, "WALLET_UNAVAILABLE");
                        return;
                    } else if (!lxcVar.p) {
                        lxcVar.p = true;
                        TLMethod_fragment_assignUsername tLMethod_fragment_assignUsername = new TLMethod_fragment_assignUsername();
                        tLMethod_fragment_assignUsername.username = str2;
                        ConnectionsManager.getInstance(i2).sendRequest(tLMethod_fragment_assignUsername, new aka(lxcVar, (byte) 23), 1024);
                        return;
                    } else {
                        return;
                    }
                }
                TLObject tLObject = (TLObject) obj;
                pq7 v1 = pq7.v1(i2);
                long j = lxcVar.j;
                int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i3 == 0) {
                    N0 = null;
                } else if (i3 > 0) {
                    N0 = v1.a2(Long.valueOf(j));
                } else {
                    N0 = v1.N0(Long.valueOf(-j));
                }
                String i4 = y50.i("@", str2);
                if (N0 == null) {
                    str = xo6.M0(2131750430, null);
                    a0 = xo6.a0(null, null, 2131750431, i4, nxc.h(i2, tLObject));
                } else {
                    String M0 = xo6.M0(2131750400, null);
                    a0 = xo6.a0(null, null, 2131750401, i4, nxc.h(i2, N0), nxc.h(i2, tLObject));
                    str = M0;
                }
                nxc.b(lxcVar, tLObject, str, a0, new fxc(lxcVar, tLObject, (byte) 1));
            }
        }
    }

    @Override
    public final void d(int r44, android.view.View r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k0.d(int, android.view.View):void");
    }
}
