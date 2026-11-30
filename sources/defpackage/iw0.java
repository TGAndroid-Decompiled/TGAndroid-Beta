package defpackage;

import java.util.Arrays;
import java.util.Iterator;
public final class iw0 implements zs3 {
    public final byte a;
    public final Object b;

    public iw0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(hsa hsaVar, boolean z, float f, float f2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((on) obj).e();
                return;
            case 1:
                w21 w21Var = (w21) obj;
                if (w21Var.d == hsaVar) {
                    w21Var.d = null;
                    return;
                }
                return;
            case 2:
                l11 l11Var = (l11) obj;
                if (!z) {
                    l11Var.run();
                    return;
                }
                return;
            case 3:
                na1 na1Var = (na1) obj;
                hsa hsaVar2 = na1Var.F;
                if (hsaVar2 != null) {
                    hsaVar2.d();
                    na1Var.F = null;
                    return;
                }
                return;
            case 4:
                m42 m42Var = (m42) obj;
                m42Var.m0 = null;
                m42Var.n0 = 1.0f;
                m42Var.l0();
                return;
            case 5:
                xn7 xn7Var = (xn7) obj;
                if (xn7Var.e) {
                    f = xn7Var.b;
                }
                xn7Var.a = f;
                xn7Var.e = false;
                zn7 zn7Var = xn7Var.f;
                xn7 xn7Var2 = zn7Var.U;
                if (!zn7Var.h) {
                    zn7Var.D0();
                    if (!xn7Var2.b()) {
                        Iterator it = zn7Var.V.values().iterator();
                        boolean z2 = false;
                        while (it.hasNext()) {
                            xn7 xn7Var3 = (xn7) it.next();
                            if (xn7Var3.b()) {
                                z2 = true;
                            } else if (xn7Var3.b == xn7Var2.b) {
                                it.remove();
                            }
                        }
                        for (xn7 xn7Var4 : zn7Var.W.values()) {
                            z2 |= xn7Var4.b();
                        }
                        if (!z2) {
                            Arrays.fill(zn7Var.X, (Object) null);
                            for (wn7 wn7Var : zn7Var.b) {
                                vn7 vn7Var = wn7Var.f;
                                if (km8.A(vn7Var)) {
                                    int i = vn7.u3;
                                    vn7Var.O1();
                                }
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 6:
                v48 v48Var = (v48) obj;
                if (hsaVar == v48Var.c) {
                    v48Var.c = null;
                    return;
                }
                return;
            case 7:
                ((te8) obj).E();
                return;
            case 8:
                oaa oaaVar = (oaa) obj;
                oaaVar.q = false;
                oaaVar.dismiss();
                return;
            case 9:
                paa paaVar = (paa) obj;
                paaVar.s = false;
                paaVar.r = false;
                if (!z) {
                    hsaVar.d();
                }
                if (hsaVar == paaVar.f) {
                    paaVar.f = null;
                    return;
                }
                return;
            case 10:
                xga xgaVar = (xga) obj;
                xgaVar.z1.setVisibility(8);
                xgaVar.u2.setVisibility(8);
                vga vgaVar = xgaVar.G1;
                vgaVar.f = null;
                vgaVar.f();
                xgaVar.w2 = null;
                xgaVar.H2 = false;
                return;
            case 11:
                xga xgaVar2 = ((fga) obj).d;
                xgaVar2.A1.setVisibility(8);
                xgaVar2.B1.setVisibility(8);
                xgaVar2.t2.setVisibility(8);
                xgaVar2.w2 = null;
                return;
            case 12:
                ((aha) obj).c.setTag(2131296665, null);
                return;
            case 13:
                ((uuc) obj).f(z, f);
                return;
            default:
                zwc zwcVar = (zwc) obj;
                zwcVar.b0 = null;
                zwcVar.c0 = 1.0f;
                zwcVar.F0();
                return;
        }
    }
}
