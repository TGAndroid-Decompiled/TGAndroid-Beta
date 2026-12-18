package defpackage;

import android.animation.AnimatorSet;
public final class ey0 implements dy3 {
    public final byte a;
    public final Object b;

    public ey0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(j7b j7bVar, boolean z, float f, float f2) {
        AnimatorSet animatorSet;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ro) obj).e();
                return;
            case 1:
                w41 w41Var = (w41) obj;
                if (w41Var.d == j7bVar) {
                    w41Var.d = null;
                    return;
                }
                return;
            case 2:
                l31 l31Var = (l31) obj;
                if (!z) {
                    l31Var.run();
                    return;
                }
                return;
            case 3:
                qc1 qc1Var = (qc1) obj;
                j7b j7bVar2 = qc1Var.I;
                if (j7bVar2 != null) {
                    j7bVar2.d();
                    qc1Var.I = null;
                    return;
                }
                return;
            case 4:
                d42 d42Var = (d42) obj;
                if (d42Var.U3 == j7bVar && (animatorSet = d42Var.y) != null && !animatorSet.isRunning()) {
                    hq1 hq1Var = d42Var.W3;
                    d42Var.W3 = null;
                    if (hq1Var != null) {
                        hq1Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                w62 w62Var = (w62) obj;
                w62Var.A0 = null;
                w62Var.B0 = 1.0f;
                w62Var.B0();
                return;
            case 6:
                mz7 mz7Var = (mz7) obj;
                if (mz7Var.e) {
                    f = mz7Var.b;
                }
                mz7Var.a = f;
                mz7Var.e = false;
                mz7Var.g.E1();
                return;
            case 7:
                hi8 hi8Var = (hi8) obj;
                if (j7bVar == hi8Var.c) {
                    hi8Var.c = null;
                    return;
                }
                return;
            case 8:
                ((es8) obj).E();
                return;
            case 9:
                xoa xoaVar = (xoa) obj;
                xoaVar.r = false;
                xoaVar.dismiss();
                return;
            case 10:
                zoa zoaVar = (zoa) obj;
                zoaVar.s = false;
                zoaVar.r = false;
                if (!z) {
                    j7bVar.d();
                }
                if (j7bVar == zoaVar.f) {
                    zoaVar.f = null;
                    return;
                }
                return;
            case 11:
                tva tvaVar = (tva) obj;
                tvaVar.y1.setVisibility(8);
                tvaVar.t2.setVisibility(8);
                rva rvaVar = tvaVar.F1;
                rvaVar.f = null;
                rvaVar.f();
                tvaVar.v2 = null;
                tvaVar.G2 = false;
                return;
            case 12:
                tva tvaVar2 = ((bva) obj).d;
                tvaVar2.z1.setVisibility(8);
                tvaVar2.A1.setVisibility(8);
                tvaVar2.s2.setVisibility(8);
                tvaVar2.v2 = null;
                return;
            case 13:
                ((xva) obj).c.setTag(2131296665, null);
                return;
            case 14:
                ((add) obj).f(z, f);
                return;
            default:
                ffd ffdVar = (ffd) obj;
                ffdVar.e0 = null;
                ffdVar.f0 = 1.0f;
                ffdVar.O0();
                return;
        }
    }
}
