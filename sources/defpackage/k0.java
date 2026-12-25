package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.View;
import android.widget.EditText;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.regex.Pattern;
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
public final class k0 implements in9 {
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
        xe7 xe7Var = (xe7) this.b;
        ue7 ue7Var = (ue7) this.c;
        if (i != 0) {
            ne7 adapter = xe7Var.getAdapter();
            if (adapter.A0 != null && !adapter.l0) {
                return;
            }
            int i2 = i - 1;
            Object J = xe7Var.getAdapter().J(i2);
            int i3 = xe7Var.getAdapter().b0;
            int i4 = xe7Var.getAdapter().c0;
            if (xe7Var.getAdapter().J != null && i2 == 1) {
                TLRPC.Chat chat = xe7Var.getAdapter().p0;
                if (chat == null && xe7Var.getAdapter().K0 != null) {
                    chat = xe7Var.getAdapter().K0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(xe7Var.getAdapter().J);
                if (chat != null) {
                    str = "@" + fh2.K(chat, false);
                } else {
                    str = "";
                }
                ue7Var.W(i3, i4, y50.k(sb, str, " "), false);
                return;
            } else if (xe7Var.getAdapter().J != null && i2 == 0) {
                ue7Var.W(i3, i4, y50.k(new StringBuilder(), xe7Var.getAdapter().J, " "), false);
                return;
            } else {
                if (J instanceof TLRPC.TL_document) {
                    if (view instanceof klb) {
                        ((klb) view).getSendAnimationData();
                    }
                    TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                    ue7Var.J(tL_document, qh7.V(tL_document), xe7Var.getAdapter().L(i2));
                } else if (J instanceof TLRPC.Chat) {
                    String K = fh2.K((TLRPC.Chat) J, false);
                    if (K != null) {
                        ue7Var.W(i3, i4, jz6.n("@", K, " "), false);
                    }
                } else if (J instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) J;
                    if (lvc.p(user) != null) {
                        ue7Var.W(i3, i4, "@" + lvc.p(user) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(pl4.q(lvc.k(user, false), " "));
                        spannableString.setSpan(new fsc(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                        ue7Var.W(i3, i4, spannableString, false);
                    }
                } else if (J instanceof String) {
                    ue7Var.W(i3, i4, J + " ", false);
                } else if (J instanceof e57) {
                    String str2 = ((e57) J).a;
                    ue7Var.X(str2);
                    if (str2 != null) {
                        try {
                        } catch (Exception unused) {
                            ue7Var.W(i3, i4, str2, true);
                        }
                        if (str2.startsWith("animated_")) {
                            try {
                                fontMetricsInt = ue7Var.E();
                            } catch (Exception e) {
                                rk4.g(e, false);
                                fontMetricsInt = null;
                            }
                            long parseLong = Long.parseLong(str2.substring(9));
                            TLRPC.Document e2 = rn.e(yuc.w0, parseLong);
                            SpannableString spannableString2 = new SpannableString(qh7.V(e2));
                            if (e2 != null) {
                                coVar = new co(e2, fontMetricsInt);
                            } else {
                                coVar = new co(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(coVar, 0, spannableString2.length(), 33);
                            ue7Var.W(i3, i4, spannableString2, false);
                            xe7Var.o(false);
                        }
                    }
                    ue7Var.W(i3, i4, str2, true);
                    xe7Var.o(false);
                }
                if (J instanceof TLRPC.BotInlineResult) {
                    TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                    if ((botInlineResult.type.equals("photo") && (botInlineResult.photo != null || botInlineResult.content != null)) || ((botInlineResult.type.equals("gif") && (botInlineResult.document != null || botInlineResult.content != null)) || (botInlineResult.type.equals("video") && botInlineResult.document != null))) {
                        ArrayList arrayList = new ArrayList(xe7Var.getAdapter().V);
                        xe7Var.U = arrayList;
                        PhotoViewer.r0().U1(null, xe7Var.h, xe7Var.a);
                        PhotoViewer.r0().p1(arrayList, xe7Var.getAdapter().M(i2), 3, false, xe7Var.V, null);
                        return;
                    }
                    ue7Var.t(botInlineResult, true, 0);
                    return;
                }
                return;
            }
        }
        xe7Var.getClass();
    }

    private final void b(int i, View view) {
        xy8 xy8Var = (xy8) this.b;
        HashSet hashSet = xy8Var.t1;
        sy8 sy8Var = xy8Var.l1;
        if (cn.G1((Context) this.c)) {
            ArrayList arrayList = xy8Var.y1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof w3c) {
                    int S = sy8Var.S(i) - 1;
                    int Q = sy8Var.Q(i) - 1;
                    if (Q > 0 && S >= 0) {
                        wy8 wy8Var = (wy8) xy8Var.v1.get(S);
                        if (Q == wy8Var.b() && !hashSet.contains(wy8Var)) {
                            if (wy8Var.e && wy8Var.f < wy8Var.b.size()) {
                                int min = Math.min(wy8Var.f + 50, wy8Var.b.size());
                                wy8Var.f = min;
                                if (min == wy8Var.b.size()) {
                                    wy8Var.e = false;
                                }
                                xy8Var.z0(null);
                                sy8Var.X(true);
                                return;
                            }
                            hashSet.add(wy8Var);
                            TLMethod_messages_getPollVotes tLMethod_messages_getPollVotes = new TLMethod_messages_getPollVotes();
                            tLMethod_messages_getPollVotes.peer = xy8Var.s1;
                            tLMethod_messages_getPollVotes.id = xy8Var.q1.i1();
                            tLMethod_messages_getPollVotes.limit = 50;
                            tLMethod_messages_getPollVotes.option = wy8Var.d;
                            tLMethod_messages_getPollVotes.offset = wy8Var.c;
                            ConnectionsManager.getInstance(xy8Var.a).sendRequest(tLMethod_messages_getPollVotes, new ao7(xy8Var, wy8Var, (byte) 10));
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
                        xy8Var.dismiss();
                        e T = LaunchActivity.T();
                        if (T != null) {
                            ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                            if (T instanceof wx1) {
                                if (pollVotesAlert$UserCell.h != null) {
                                    TLRPC.User j = ((wx1) T).j();
                                    xy8Var.k1.getChildAt(0);
                                    if (j != null && j.id == pollVotesAlert$UserCell.h.id) {
                                        i2 = 1;
                                    }
                                    profileActivity.V3(i2);
                                } else {
                                    TLRPC.Chat chat = ((wx1) T).e;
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
        mla mlaVar = (mla) this.b;
        nvb nvbVar = (nvb) this.c;
        e eVar = nvbVar.f;
        ila ilaVar = mlaVar.x;
        uka ukaVar = mlaVar.r;
        if (i >= 0 && i < ilaVar.c.size()) {
            fla flaVar = (fla) ilaVar.c.get(i);
            TL_stories.StoryView storyView = flaVar.b;
            TL_stories.StoryReaction storyReaction = flaVar.c;
            if (storyView instanceof TL_stories.TL_storyView) {
                nvbVar.L(ProfileActivity.m3(storyView.user_id));
            } else if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                eVar.createOverlayStoryViewer().J(mlaVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) flaVar.b).story, cpb.a(ukaVar));
            } else if (storyReaction instanceof TL_stories.TL_storyReaction) {
                nvbVar.L(ProfileActivity.m3(im3.n(storyReaction.peer_id)));
            } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                ArrayList arrayList = new ArrayList();
                lla llaVar = mlaVar.I;
                int i2 = 0;
                int i3 = -1;
                if (llaVar != null) {
                    int size = llaVar.i.size();
                    while (i2 < mlaVar.I.i.size()) {
                        TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) mlaVar.I.i.get(i2);
                        if ((storyReaction2 instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction2).story) != null) {
                            storyItem.dialogId = im3.n(tL_storyReactionPublicRepost.peer_id);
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
                    mlaVar.K = new pob(mlaVar.w, arrayList);
                    mlaVar.L = i2;
                    lla llaVar2 = mlaVar.I;
                    nvb createOverlayStoryViewer = eVar.createOverlayStoryViewer();
                    Context context = mlaVar.getContext();
                    pob pobVar = mlaVar.K;
                    cpb a = cpb.a(ukaVar);
                    a.e = new cka(llaVar2, (byte) 1);
                    createOverlayStoryViewer.G(context, i3, pobVar, a);
                    return;
                }
                mlaVar.K = null;
                eVar.createOverlayStoryViewer().J(mlaVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, cpb.a(ukaVar));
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
                long n = im3.n(message.peer_id);
                if (n >= 0) {
                    bundle.putLong("user_id", n);
                } else {
                    bundle.putLong("chat_id", -n);
                }
                bundle.putInt("message_id", message.id);
                nvbVar.L(new wx1(bundle));
            }
        }
    }

    private final void e(int i, View view) {
        zjc zjcVar = (zjc) this.b;
        EditText editText = zjcVar.w;
        long a = ((vjc) zjcVar.s.c.get(i)).a();
        wx1 wx1Var = ((yu1) this.c).a;
        if (wx1Var.k8()) {
            wx1Var.Ga(a);
        } else {
            ykc ykcVar = wx1Var.k2;
            if (ykcVar != null) {
                ykcVar.k(a, false);
            }
        }
        if (editText.length() > 0) {
            editText.setText("");
        }
        editText.clearFocus();
        zjcVar.d();
    }

    private final void f(int i, View view) {
        ync yncVar = (ync) this.b;
        z6c z6cVar = (z6c) this.c;
        yrc G = yncVar.d2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = yncVar.W1;
                if (charSequence != null && !yncVar.V1) {
                    cn.g(charSequence);
                }
            } else if (i2 == 2) {
                if (!yuc.h(yncVar.a).p()) {
                    if (LaunchActivity.T() != null) {
                        new a19(13, z6cVar, yncVar.getContext()).show();
                        return;
                    }
                    return;
                }
                yoc yocVar = cq7.w1(yncVar.a).o4;
                yocVar.L(0L, !yocVar.B(0L));
                yncVar.dismiss();
            }
        }
    }

    private final void g(int i, View view) {
        TLObject O0;
        String a0;
        String str;
        dwc dwcVar = (dwc) this.c;
        yrc G = ((ewc) this.b).S1.G(i - 1);
        if (G != null && G.J(cwc.class) && !G.e) {
            boolean z = dwcVar.p;
            String str2 = dwcVar.d;
            int i2 = dwcVar.b;
            if (!z) {
                Object obj = G.H;
                if (obj == null) {
                    if (!c.F(i2).R()) {
                        fwc.j(dwcVar.o, "WALLET_UNAVAILABLE");
                        return;
                    } else if (!dwcVar.p) {
                        dwcVar.p = true;
                        TLMethod_fragment_assignUsername tLMethod_fragment_assignUsername = new TLMethod_fragment_assignUsername();
                        tLMethod_fragment_assignUsername.username = str2;
                        Pattern pattern = fwc.a;
                        ef efVar = new ef(3, dwcVar.f, dwcVar.a);
                        efVar.setOnCancelListener(new bw0(dwcVar, ConnectionsManager.getInstance(i2).sendRequest(tLMethod_fragment_assignUsername, new g3b(dwcVar, efVar, (byte) 26), 1024), (byte) 10));
                        efVar.r(300L);
                        return;
                    } else {
                        return;
                    }
                }
                TLObject tLObject = (TLObject) obj;
                cq7 w1 = cq7.w1(i2);
                long j = dwcVar.j;
                int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i3 == 0) {
                    O0 = null;
                } else if (i3 > 0) {
                    O0 = w1.b2(Long.valueOf(j));
                } else {
                    O0 = w1.O0(Long.valueOf(-j));
                }
                String i4 = y50.i("@", str2);
                if (O0 == null && !dwcVar.e.is_assigned_to_my_wallet) {
                    str = uo6.M0(2131750430, null);
                    a0 = uo6.a0(null, null, 2131750431, i4, fwc.h(i2, tLObject));
                } else {
                    String M0 = uo6.M0(2131750399, null);
                    a0 = uo6.a0(null, null, 2131750400, i4, fwc.h(i2, O0), fwc.h(i2, tLObject));
                    str = M0;
                }
                fwc.b(dwcVar, tLObject, str, a0, new wbc(dwcVar, tLObject, (byte) 28));
            }
        }
    }

    @Override
    public final void d(int r44, android.view.View r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k0.d(int, android.view.View):void");
    }
}
