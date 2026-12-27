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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;
public final class k0 implements co9 {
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
        ao aoVar;
        String str;
        df7 df7Var = (df7) this.b;
        bf7 bf7Var = (bf7) this.c;
        if (i != 0) {
            ue7 adapter = df7Var.getAdapter();
            if (adapter.A0 != null && !adapter.l0) {
                return;
            }
            int i2 = i - 1;
            Object J = df7Var.getAdapter().J(i2);
            int i3 = df7Var.getAdapter().b0;
            int i4 = df7Var.getAdapter().c0;
            if (df7Var.getAdapter().J != null && i2 == 1) {
                TLRPC.Chat chat = df7Var.getAdapter().p0;
                if (chat == null && df7Var.getAdapter().K0 != null) {
                    chat = df7Var.getAdapter().K0.e;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(df7Var.getAdapter().J);
                if (chat != null) {
                    str = "@" + yg2.K(chat, false);
                } else {
                    str = "";
                }
                bf7Var.D0(i3, i4, w50.k(sb, str, " "), false);
                return;
            } else if (df7Var.getAdapter().J != null && i2 == 0) {
                bf7Var.D0(i3, i4, w50.k(new StringBuilder(), df7Var.getAdapter().J, " "), false);
                return;
            } else {
                if (J instanceof TLRPC.TL_document) {
                    if (view instanceof cmb) {
                        ((cmb) view).getSendAnimationData();
                    }
                    TLRPC.TL_document tL_document = (TLRPC.TL_document) J;
                    bf7Var.j0(tL_document, vh7.V(tL_document), df7Var.getAdapter().L(i2));
                } else if (J instanceof TLRPC.Chat) {
                    String K = yg2.K((TLRPC.Chat) J, false);
                    if (K != null) {
                        bf7Var.D0(i3, i4, qz6.n("@", K, " "), false);
                    }
                } else if (J instanceof TLRPC.User) {
                    TLRPC.User user = (TLRPC.User) J;
                    if (zfe.p(user) != null) {
                        bf7Var.D0(i3, i4, "@" + zfe.p(user) + " ", false);
                    } else {
                        SpannableString spannableString = new SpannableString(kl4.q(zfe.k(user, false), " "));
                        spannableString.setSpan(new sce(String.valueOf(user.id), 3, null), 0, spannableString.length(), 33);
                        bf7Var.D0(i3, i4, spannableString, false);
                    }
                } else if (J instanceof String) {
                    bf7Var.D0(i3, i4, J + " ", false);
                } else if (J instanceof m57) {
                    String str2 = ((m57) J).a;
                    bf7Var.L0(str2);
                    if (str2 != null) {
                        try {
                        } catch (Exception unused) {
                            bf7Var.D0(i3, i4, str2, true);
                        }
                        if (str2.startsWith("animated_")) {
                            try {
                                fontMetricsInt = bf7Var.W();
                            } catch (Exception e) {
                                mk4.g(e, false);
                                fontMetricsInt = null;
                            }
                            long parseLong = Long.parseLong(str2.substring(9));
                            TLRPC.Document e2 = pn.e(mfe.w0, parseLong);
                            SpannableString spannableString2 = new SpannableString(vh7.V(e2));
                            if (e2 != null) {
                                aoVar = new ao(e2, fontMetricsInt);
                            } else {
                                aoVar = new ao(parseLong, fontMetricsInt);
                            }
                            spannableString2.setSpan(aoVar, 0, spannableString2.length(), 33);
                            bf7Var.D0(i3, i4, spannableString2, false);
                            df7Var.o(false);
                        }
                    }
                    bf7Var.D0(i3, i4, str2, true);
                    df7Var.o(false);
                }
                if (J instanceof TLRPC.BotInlineResult) {
                    TLRPC.BotInlineResult botInlineResult = (TLRPC.BotInlineResult) J;
                    if ((botInlineResult.type.equals("photo") && (botInlineResult.photo != null || botInlineResult.content != null)) || ((botInlineResult.type.equals("gif") && (botInlineResult.document != null || botInlineResult.content != null)) || (botInlineResult.type.equals("video") && botInlineResult.document != null))) {
                        ArrayList arrayList = new ArrayList(df7Var.getAdapter().V);
                        df7Var.U = arrayList;
                        PhotoViewer.s0().U1(null, df7Var.h, df7Var.a);
                        PhotoViewer.s0().p1(arrayList, df7Var.getAdapter().M(i2), 3, false, df7Var.V, null);
                        return;
                    }
                    bf7Var.w(botInlineResult, true, 0);
                    return;
                }
                return;
            }
        }
        df7Var.getClass();
    }

    private final void b(int i, View view) {
        sz8 sz8Var = (sz8) this.b;
        HashSet hashSet = sz8Var.t1;
        nz8 nz8Var = sz8Var.l1;
        if (an.G1((Context) this.c)) {
            ArrayList arrayList = sz8Var.y1;
            if (arrayList == null || arrayList.isEmpty()) {
                int i2 = 0;
                if (view instanceof hod) {
                    int S = nz8Var.S(i) - 1;
                    int Q = nz8Var.Q(i) - 1;
                    if (Q > 0 && S >= 0) {
                        rz8 rz8Var = (rz8) sz8Var.v1.get(S);
                        if (Q == rz8Var.b() && !hashSet.contains(rz8Var)) {
                            if (rz8Var.e && rz8Var.f < rz8Var.b.size()) {
                                int min = Math.min(rz8Var.f + 50, rz8Var.b.size());
                                rz8Var.f = min;
                                if (min == rz8Var.b.size()) {
                                    rz8Var.e = false;
                                }
                                sz8Var.z0(null);
                                nz8Var.X(true);
                                return;
                            }
                            hashSet.add(rz8Var);
                            ?? tLMethod = new TLMethod();
                            tLMethod.peer = sz8Var.s1;
                            tLMethod.id = sz8Var.q1.i1();
                            tLMethod.limit = 50;
                            tLMethod.option = rz8Var.d;
                            tLMethod.offset = rz8Var.c;
                            ConnectionsManager.getInstance(sz8Var.a).sendRequest(tLMethod, new pk7(sz8Var, rz8Var, (byte) 11));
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
                        sz8Var.dismiss();
                        e T = LaunchActivity.T();
                        if (T != null) {
                            ProfileActivity profileActivity = new ProfileActivity(bundle, null);
                            if (T instanceof rx1) {
                                if (pollVotesAlert$UserCell.h != null) {
                                    TLRPC.User j = ((rx1) T).j();
                                    sz8Var.k1.getChildAt(0);
                                    if (j != null && j.id == pollVotesAlert$UserCell.h.id) {
                                        i2 = 1;
                                    }
                                    profileActivity.V3(i2);
                                } else {
                                    TLRPC.Chat chat = ((rx1) T).e;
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
        ema emaVar = (ema) this.b;
        ewb ewbVar = (ewb) this.c;
        e eVar = ewbVar.f;
        ama amaVar = emaVar.x;
        nla nlaVar = emaVar.r;
        if (i >= 0 && i < amaVar.c.size()) {
            xla xlaVar = (xla) amaVar.c.get(i);
            TL_stories.StoryView storyView = xlaVar.b;
            TL_stories.StoryReaction storyReaction = xlaVar.c;
            if (storyView instanceof TL_stories.TL_storyView) {
                ewbVar.L(ProfileActivity.m3(storyView.user_id));
            } else if (storyView instanceof TL_stories.TL_storyViewPublicRepost) {
                eVar.createOverlayStoryViewer().J(emaVar.getContext(), ((TL_stories.TL_storyViewPublicRepost) xlaVar.b).story, vpb.a(nlaVar));
            } else if (storyReaction instanceof TL_stories.TL_storyReaction) {
                ewbVar.L(ProfileActivity.m3(dm3.n(storyReaction.peer_id)));
            } else if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                ArrayList arrayList = new ArrayList();
                dma dmaVar = emaVar.I;
                int i2 = 0;
                int i3 = -1;
                if (dmaVar != null) {
                    int size = dmaVar.i.size();
                    while (i2 < emaVar.I.i.size()) {
                        TL_stories.StoryReaction storyReaction2 = (TL_stories.StoryReaction) emaVar.I.i.get(i2);
                        if ((storyReaction2 instanceof TL_stories.TL_storyReactionPublicRepost) && (storyItem = (tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction2).story) != null) {
                            storyItem.dialogId = dm3.n(tL_storyReactionPublicRepost.peer_id);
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
                    emaVar.K = new hpb(emaVar.w, arrayList);
                    emaVar.L = i2;
                    dma dmaVar2 = emaVar.I;
                    ewb createOverlayStoryViewer = eVar.createOverlayStoryViewer();
                    Context context = emaVar.getContext();
                    hpb hpbVar = emaVar.K;
                    vpb a = vpb.a(nlaVar);
                    a.e = new qha(dmaVar2, (byte) 3);
                    createOverlayStoryViewer.G(context, i3, hpbVar, a);
                    return;
                }
                emaVar.K = null;
                eVar.createOverlayStoryViewer().J(emaVar.getContext(), ((TL_stories.TL_storyReactionPublicRepost) storyReaction).story, vpb.a(nlaVar));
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
                long n = dm3.n(message.peer_id);
                if (n >= 0) {
                    bundle.putLong("user_id", n);
                } else {
                    bundle.putLong("chat_id", -n);
                }
                bundle.putInt("message_id", message.id);
                ewbVar.L(new rx1(bundle));
            }
        }
    }

    private final void d(int i, View view) {
        n4e n4eVar = (n4e) this.b;
        EditText editText = n4eVar.w;
        long a = ((j4e) n4eVar.s.c.get(i)).a();
        rx1 rx1Var = ((tu1) this.c).a;
        if (rx1Var.n8()) {
            rx1Var.Ja(a);
        } else {
            m5e m5eVar = rx1Var.k2;
            if (m5eVar != null) {
                m5eVar.k(a, false);
            }
        }
        if (editText.length() > 0) {
            editText.setText("");
        }
        editText.clearFocus();
        n4eVar.d();
    }

    private final void f(int i, View view) {
        l8e l8eVar = (l8e) this.b;
        krd krdVar = (krd) this.c;
        lce G = l8eVar.d2.G(i - 1);
        if (G != null) {
            int i2 = G.d;
            if (i2 == 1) {
                CharSequence charSequence = l8eVar.W1;
                if (charSequence != null && !l8eVar.V1) {
                    an.g(charSequence);
                }
            } else if (i2 == 2) {
                if (!mfe.h(l8eVar.a).p()) {
                    if (LaunchActivity.T() != null) {
                        new w19(13, krdVar, l8eVar.getContext()).show();
                        return;
                    }
                    return;
                }
                l9e l9eVar = kq7.w1(l8eVar.a).o4;
                l9eVar.M(0L, !l9eVar.C(0L));
                l8eVar.dismiss();
            }
        }
    }

    private final void g(int i, View view) {
        TLObject O0;
        String a0;
        String str;
        rge rgeVar = (rge) this.c;
        lce G = ((sge) this.b).S1.G(i - 1);
        if (G != null && G.J(qge.class) && !G.e) {
            boolean z = rgeVar.p;
            String str2 = rgeVar.d;
            int i2 = rgeVar.b;
            if (!z) {
                Object obj = G.H;
                if (obj == null) {
                    if (!c.F(i2).R()) {
                        tge.j(rgeVar.o, "WALLET_UNAVAILABLE");
                        return;
                    } else if (!rgeVar.p) {
                        rgeVar.p = true;
                        ?? tLMethod = new TLMethod();
                        tLMethod.username = str2;
                        Pattern pattern = tge.a;
                        df dfVar = new df(3, rgeVar.f, rgeVar.a);
                        dfVar.setOnCancelListener(new xv0(rgeVar, ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new x3b(rgeVar, dfVar, (byte) 27), 1024), (byte) 10));
                        dfVar.r(300L);
                        return;
                    } else {
                        return;
                    }
                }
                TLObject tLObject = (TLObject) obj;
                kq7 w1 = kq7.w1(i2);
                long j = rgeVar.j;
                int i3 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                if (i3 == 0) {
                    O0 = null;
                } else if (i3 > 0) {
                    O0 = w1.b2(Long.valueOf(j));
                } else {
                    O0 = w1.O0(Long.valueOf(-j));
                }
                String i4 = w50.i("@", str2);
                if (O0 == null && !rgeVar.e.is_assigned_to_my_wallet) {
                    str = qo6.M0(2131750430, null);
                    a0 = qo6.a0(null, null, 2131750431, i4, tge.h(i2, tLObject));
                } else {
                    String M0 = qo6.M0(2131750399, null);
                    a0 = qo6.a0(null, null, 2131750400, i4, tge.h(i2, O0), tge.h(i2, tLObject));
                    str = M0;
                }
                tge.b(rgeVar, tLObject, str, a0, new mge(rgeVar, tLObject, (byte) 0));
            }
        }
    }

    @Override
    public final void e(int r44, android.view.View r45) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k0.e(int, android.view.View):void");
    }
}
