package defpackage;

import android.content.Context;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class gl3 implements rfc {
    public final byte a;
    public final Object b;

    public gl3(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(Object obj) {
        int i;
        boolean z;
        TLRPC.User user;
        wqb wqbVar;
        wqb wqbVar2;
        String str;
        byte b = this.a;
        boolean z2 = false;
        boolean z3 = false;
        int i2 = 0;
        boolean z4 = false;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ((ml3) obj2).M((TLRPC.User) obj);
                return;
            case 1:
                ye7.t1(((tl3) obj2).Q).H3(null, (TLRPC.User) obj, null, 0, null, false, false);
                return;
            case 2:
                TLRPC.User user2 = (TLRPC.User) obj;
                a0a a0aVar = (a0a) ((an3) obj2);
                hk3 hk3Var = a0aVar.L0;
                if (user2 != null) {
                    bl3 bl3Var = hk3Var.M0;
                    if (bl3Var != null) {
                        bl3Var.g3();
                    }
                    ye7.t1(hk3Var.K0).H3(null, user2, null, 0, null, false, false);
                    a0aVar.Q(user2.id, user2);
                    return;
                }
                return;
            case 3:
                io3 io3Var = (io3) obj2;
                CharSequence charSequence = (CharSequence) obj;
                if (charSequence != null) {
                    if (io3Var.r == 3) {
                        String charSequence2 = charSequence.toString();
                        if (!charSequence2.equals(io3Var.B())) {
                            if (io3Var.J == null) {
                                io3Var.J = io3Var.B();
                            }
                            io3Var.G(false);
                            io3Var.y(charSequence2);
                            io3Var.w.setRevert(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                io3Var.getClass();
                return;
            case 4:
                jr3 jr3Var = (jr3) obj2;
                qhc qhcVar = (qhc) obj;
                s67 s67Var = jr3Var.c;
                if (s67Var != null) {
                    s67Var.r0 = qhcVar;
                    MediaController.z().j0(jr3Var.c, false, true, false);
                    return;
                }
                return;
            case 5:
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                ((Runnable) obj2).run();
                return;
            case 6:
                zw3 zw3Var = (zw3) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (zw3Var != null) {
                    zw3Var.run();
                    return;
                }
                return;
            case 7:
                m44 m44Var = (m44) obj2;
                int intValue = ((Integer) obj).intValue();
                if (m44Var.e) {
                    i = 2;
                } else if (m44Var.d) {
                    i = 0;
                } else {
                    i = 1;
                }
                if (intValue != i) {
                    if (intValue == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    m44Var.d = z;
                    if (intValue == 2) {
                        z2 = true;
                    }
                    m44Var.e = z2;
                    qp0 qp0Var = m44Var.h;
                    if (qp0Var != null) {
                        qp0Var.a(Boolean.valueOf(m44Var.c), Boolean.valueOf(m44Var.d), Boolean.valueOf(m44Var.e));
                    }
                    if (m44Var.d && m44Var.getParentLayout() != null) {
                        for (e eVar : m44Var.getParentLayout().getFragmentStack()) {
                            if (eVar instanceof bl3) {
                                sj3 sj3Var = ((bl3) eVar).H3;
                                if (sj3Var.c()) {
                                    sj3Var.a();
                                }
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            case 8:
                Boolean bool = (Boolean) obj;
                ((ni4) obj2).e.g0(true);
                return;
            case 9:
                vl4 vl4Var = (vl4) obj2;
                vl4Var.h(-1.0f);
                hm.d3(new vf4(vl4Var, (Runnable) obj, (byte) 7), 80L);
                return;
            case 10:
                ((cv4) obj2).s.animate().translationY(((-((Integer) obj).intValue()) / 2.0f) + hm.L(80.0f)).setDuration(250L).setInterpolator(hb.w).start();
                return;
            case 11:
                ((jx4) obj2).F((TLObject) obj);
                return;
            case 12:
                Boolean bool2 = (Boolean) obj;
                ((qz4) obj2).a();
                return;
            case 13:
                sa saVar = (sa) obj2;
                if (((String) obj) == null) {
                    z4 = true;
                }
                saVar.a(Boolean.valueOf(z4));
                return;
            case 14:
                String str2 = (String) obj;
                s65.m("approve session", str2);
                ((g65) obj2).a(str2);
                return;
            case 15:
                j75 j75Var = (j75) obj2;
                j75Var.w = j75Var.d[((Integer) obj).intValue()];
                j75Var.Z(true);
                return;
            case 16:
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) obj;
                ((sa5) obj2).c();
                return;
            case 17:
                Object[] objArr = (Object[]) obj;
                ((yh5) obj2).c(true);
                return;
            case 18:
                ii5 ii5Var = (ii5) obj2;
                ii5Var.f = (ArrayList) obj;
                wa waVar = ii5Var.a;
                if (waVar.H) {
                    waVar.g3.O(true);
                    return;
                }
                return;
            case 19:
                wr5 wr5Var = (wr5) obj2;
                mfa mfaVar = (mfa) obj;
                hd9 hd9Var = wr5Var.a;
                if (mfaVar != null) {
                    float currentWeight = hd9Var.getCurrentWeight();
                    mfaVar.f = currentWeight;
                    double d = wr5Var.p;
                    if (d > 0.0d) {
                        mfaVar.f = (float) ((d / wr5Var.q) * currentWeight);
                    }
                    if (mfaVar.a.n() == 4) {
                        mfaVar.k *= mfaVar.f;
                    }
                }
                wz7 painting = hd9Var.getPainting();
                if (painting.L == null) {
                    painting.f.f(new sz7(painting, mfaVar, (byte) 1));
                    return;
                }
                return;
            case 20:
                Boolean bool3 = (Boolean) obj;
                String str3 = LaunchActivity.C1;
                ((t26) obj2).run();
                return;
            case 21:
                ((j66) obj2).q1((HashMap) obj);
                return;
            case 22:
                c86 c86Var = (c86) obj2;
                Long l = (Long) obj;
                int i3 = c86Var.b;
                c86Var.c();
                if (l != null && l.longValue() > 0) {
                    user = ye7.t1(i3).Y1(l);
                } else {
                    user = null;
                }
                if (user != null && user.bot) {
                    kr0.a(LaunchActivity.S(), i3, user);
                    return;
                } else {
                    yqb.x(null, 2131747833, c86.d(), null);
                    return;
                }
            case 23:
                Boolean bool4 = (Boolean) obj;
                ((oa6) obj2).d0();
                return;
            case 24:
                bj6 bj6Var = (bj6) obj2;
                String str4 = (String) obj;
                fd4.b("LoginBilling purchased done " + str4);
                if ("CANCELLED".equalsIgnoreCase(str4)) {
                    bj6Var.b.setLoading(false);
                    return;
                }
                return;
            case 25:
                qj6 qj6Var = (qj6) obj2;
                List list = (List) obj;
                if (qj6Var.o()) {
                    if (list != null && !list.isEmpty()) {
                        Context context = qj6Var.getContext();
                        mi0 a = ik4.a(context, (xgc) list.get(0));
                        rj6 rj6Var = qj6Var.h0;
                        wqbVar = ((e) rj6Var).resourceProvider;
                        hmb hmbVar = new hmb(context, wqbVar);
                        if (a.b != null) {
                            hmbVar.g(nd6.M0(2131750456, null), a.b, null, null);
                        }
                        if (a.a >= 0) {
                            hmbVar.g(nd6.M0(2131750453, null), nd6.a0(null, null, 2131750452, Integer.valueOf(a.a + 1)), null, null);
                        }
                        if (a.c != null) {
                            String M0 = nd6.M0(2131750454, null);
                            if (a.c.startsWith("+")) {
                                str = o98.f().e(a.c);
                            } else {
                                str = a.c;
                            }
                            hmbVar.g(M0, str, null, null);
                        }
                        FrameLayout frameLayout = new FrameLayout(context);
                        frameLayout.addView(hmbVar, dve.d(-1, -2.0f, 55, 24.0f, 4.0f, 24.0f, 4.0f));
                        boolean[] zArr = new boolean[1];
                        wqbVar2 = ((e) rj6Var).resourceProvider;
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar2, context);
                        String M02 = nd6.M0(2131750450, null);
                        ie ieVar = alertDialog$Builder.a;
                        ieVar.S = M02;
                        ieVar.U = nd6.M0(2131750451, null);
                        alertDialog$Builder.n(frameLayout);
                        alertDialog$Builder.j(nd6.M0(2131750455, null), new z44(qj6Var, zArr, (byte) 27));
                        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                        ieVar.setOnDismissListener(new dg(qj6Var, ieVar, zArr, (byte) 6));
                        qj6Var.d0 = ieVar;
                        ieVar.show();
                        return;
                    }
                    qj6Var.t(false);
                    return;
                }
                return;
            case 26:
                cz7 cz7Var = (cz7) obj2;
                TextureView textureView = (TextureView) obj;
                cz7Var.y0 = textureView;
                if (textureView != null) {
                    cz7Var.s0.addView(textureView, 0);
                    return;
                }
                return;
            case 27:
                t77 t77Var = (t77) obj2;
                Integer num = (Integer) obj;
                ArrayList arrayList2 = t77Var.e.a;
                y67 y67Var = t77Var.f;
                if (((q77) arrayList2.get(y67Var.getCurrentPosition())).a != num.intValue()) {
                    int i4 = 0;
                    while (true) {
                        if (i4 < arrayList2.size()) {
                            if (((q77) arrayList2.get(i4)).a == num.intValue()) {
                                i2 = i4;
                            } else {
                                i4++;
                            }
                        }
                    }
                    if (y67Var.getCurrentPosition() != i2) {
                        y67Var.F(i2);
                        return;
                    }
                    return;
                }
                return;
            case 28:
                n77 n77Var = (n77) obj2;
                n77Var.n.y(n77Var.f.U((View) obj));
                return;
            default:
                r87 r87Var = (r87) obj2;
                Integer num2 = (Integer) obj;
                r87Var.getClass();
                if (num2.intValue() - r87Var.d.d > hm.L(20.0f)) {
                    z3 = true;
                }
                r87Var.b0 = z3;
                float f = r87Var.c0;
                if (z3) {
                    f = Math.min(f, (r87Var.F.getHeight() - num2.intValue()) - r87Var.d0.getMeasuredHeight());
                }
                r87Var.d0.animate().translationY(f - r87Var.d0.getTop()).setDuration(250L).setInterpolator(hb.w).start();
                return;
        }
    }
}
