package defpackage;

import android.animation.AnimatorSet;
public final class nx0 implements pu3 {
    public final byte a;
    public final Object b;

    public nx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void a(ata ataVar, boolean z, float f, float f2) {
        AnimatorSet animatorSet;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((ep) obj).e();
                return;
            case 1:
                c41 c41Var = (c41) obj;
                if (c41Var.d == ataVar) {
                    c41Var.d = null;
                    return;
                }
                return;
            case 2:
                s21 s21Var = (s21) obj;
                if (!z) {
                    s21Var.run();
                    return;
                }
                return;
            case 3:
                nb1 nb1Var = (nb1) obj;
                ata ataVar2 = nb1Var.I;
                if (ataVar2 != null) {
                    ataVar2.d();
                    nb1Var.I = null;
                    return;
                }
                return;
            case 4:
                s12 s12Var = (s12) obj;
                if (s12Var.U3 == ataVar && (animatorSet = s12Var.y) != null && !animatorSet.isRunning()) {
                    qo1 qo1Var = s12Var.W3;
                    s12Var.W3 = null;
                    if (qo1Var != null) {
                        qo1Var.run();
                        return;
                    }
                    return;
                }
                return;
            case 5:
                j42 j42Var = (j42) obj;
                j42Var.A0 = null;
                j42Var.B0 = 1.0f;
                j42Var.A0();
                return;
            case 6:
                oq7 oq7Var = (oq7) obj;
                if (oq7Var.e) {
                    f = oq7Var.b;
                }
                oq7Var.a = f;
                oq7Var.e = false;
                oq7Var.g.C1();
                return;
            case 7:
                p88 p88Var = (p88) obj;
                if (ataVar == p88Var.c) {
                    p88Var.c = null;
                    return;
                }
                return;
            case 8:
                ((ai8) obj).E();
                return;
            case 9:
                pba pbaVar = (pba) obj;
                pbaVar.r = false;
                pbaVar.dismiss();
                return;
            case 10:
                sba sbaVar = (sba) obj;
                sbaVar.s = false;
                sbaVar.r = false;
                if (!z) {
                    ataVar.d();
                }
                if (ataVar == sbaVar.f) {
                    sbaVar.f = null;
                    return;
                }
                return;
            case 11:
                bia biaVar = (bia) obj;
                biaVar.y1.setVisibility(8);
                biaVar.t2.setVisibility(8);
                zha zhaVar = biaVar.F1;
                zhaVar.f = null;
                zhaVar.f();
                biaVar.v2 = null;
                biaVar.G2 = false;
                return;
            case 12:
                bia biaVar2 = ((kha) obj).d;
                biaVar2.z1.setVisibility(8);
                biaVar2.A1.setVisibility(8);
                biaVar2.s2.setVisibility(8);
                biaVar2.v2 = null;
                return;
            case 13:
                ((eia) obj).c.setTag(2131296665, null);
                return;
            case 14:
                ((b1g) obj).f(z, f);
                return;
            default:
                e3g e3gVar = (e3g) obj;
                e3gVar.e0 = null;
                e3gVar.f0 = 1.0f;
                e3gVar.O0();
                return;
        }
    }
}
