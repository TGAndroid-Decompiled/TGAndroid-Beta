package defpackage;

import android.animation.AnimatorSet;
import java.util.Arrays;
import java.util.Iterator;
public final class gx0 implements su3 {
    public final byte a;
    public final Object b;

    public gx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(nva nvaVar, boolean z, float f, float f2) {
        AnimatorSet animatorSet;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((co) obj).e();
                return;
            case 1:
                u31 u31Var = (u31) obj;
                if (u31Var.d == nvaVar) {
                    u31Var.d = null;
                    return;
                }
                return;
            case 2:
                j21 j21Var = (j21) obj;
                if (!z) {
                    j21Var.run();
                    return;
                }
                return;
            case 3:
                mb1 mb1Var = (mb1) obj;
                nva nvaVar2 = mb1Var.F;
                if (nvaVar2 != null) {
                    nvaVar2.d();
                    mb1Var.F = null;
                    return;
                }
                return;
            case 4:
                x22 x22Var = (x22) obj;
                if (x22Var.R3 == nvaVar && (animatorSet = x22Var.y) != null && !animatorSet.isRunning()) {
                    ko1 ko1Var = x22Var.T3;
                    x22Var.T3 = null;
                    if (ko1Var != null) {
                        ko1Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                q52 q52Var = (q52) obj;
                q52Var.x0 = null;
                q52Var.y0 = 1.0f;
                q52Var.A0();
                return;
            case 6:
                vq7 vq7Var = (vq7) obj;
                if (vq7Var.e) {
                    f = vq7Var.b;
                }
                vq7Var.a = f;
                vq7Var.e = false;
                xq7 xq7Var = vq7Var.f;
                uq7[] uq7VarArr = xq7Var.b;
                vq7 vq7Var2 = xq7Var.V;
                if (!xq7Var.h) {
                    xq7Var.V0();
                    if (!vq7Var2.b()) {
                        Iterator it = xq7Var.W.values().iterator();
                        boolean z2 = false;
                        while (it.hasNext()) {
                            vq7 vq7Var3 = (vq7) it.next();
                            if (vq7Var3.b()) {
                                z2 = true;
                            } else if (vq7Var3.b == vq7Var2.b) {
                                it.remove();
                            }
                        }
                        for (vq7 vq7Var4 : xq7Var.X.values()) {
                            z2 |= vq7Var4.b();
                        }
                        if (!z2) {
                            Arrays.fill(xq7Var.Y, (Object) null);
                            for (uq7 uq7Var : uq7VarArr) {
                                tq7 tq7Var = uq7Var.g;
                                if (op8.A(tq7Var)) {
                                    int i = tq7.w3;
                                    tq7Var.S1();
                                }
                            }
                            for (int i2 = 0; i2 < uq7VarArr.length; i2++) {
                                xq7Var.b1(i2);
                                xq7Var.Z0(i2);
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 7:
                x78 x78Var = (x78) obj;
                if (nvaVar == x78Var.c) {
                    x78Var.c = null;
                    return;
                }
                return;
            case 8:
                ((wh8) obj).E();
                return;
            case 9:
                nda ndaVar = (nda) obj;
                ndaVar.q = false;
                ndaVar.dismiss();
                return;
            case 10:
                pda pdaVar = (pda) obj;
                pdaVar.s = false;
                pdaVar.r = false;
                if (!z) {
                    nvaVar.d();
                }
                if (nvaVar == pdaVar.f) {
                    pdaVar.f = null;
                    return;
                }
                return;
            case 11:
                zja zjaVar = (zja) obj;
                zjaVar.v1.setVisibility(8);
                zjaVar.q2.setVisibility(8);
                xja xjaVar = zjaVar.C1;
                xjaVar.f = null;
                xjaVar.f();
                zjaVar.s2 = null;
                zjaVar.D2 = false;
                return;
            case 12:
                zja zjaVar2 = ((hja) obj).d;
                zjaVar2.w1.setVisibility(8);
                zjaVar2.x1.setVisibility(8);
                zjaVar2.p2.setVisibility(8);
                zjaVar2.s2 = null;
                return;
            case 13:
                ((cka) obj).c.setTag(2131296665, null);
                return;
            case 14:
                ((fyc) obj).f(z, f);
                return;
            default:
                k0d k0dVar = (k0d) obj;
                k0dVar.b0 = null;
                k0dVar.c0 = 1.0f;
                k0dVar.G0();
                return;
        }
    }
}
