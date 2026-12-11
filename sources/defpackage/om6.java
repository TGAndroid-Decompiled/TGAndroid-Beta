package defpackage;

import android.content.Context;
public final class om6 extends pk6 {
    public final byte e;
    public final hva f;

    public om6(qm6 qm6Var, Context context, byte b) {
        super(qm6Var.v0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = qm6Var;
                super(qm6Var.v0, context);
                return;
            default:
                this.f = qm6Var;
                return;
        }
    }

    @Override
    public final boolean a() {
        byte b = this.e;
        hva hvaVar = this.f;
        switch (b) {
            case 0:
                return ((qm6) hvaVar).l0;
            case 1:
                return ((qm6) hvaVar).l0;
            default:
                return ((ol6) hvaVar).N;
        }
    }

    @Override
    public final boolean b() {
        byte b = this.e;
        hva hvaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() != 0) {
                    return false;
                }
                qm6 qm6Var = (qm6) hvaVar;
                if (qm6Var.b0 > 0 && qm6Var.U != null) {
                    return false;
                }
                return true;
            case 1:
                qm6 qm6Var2 = (qm6) hvaVar;
                if (!isClickable() || getVisibility() != 0 || qm6Var2.g0) {
                    return false;
                }
                om6 om6Var = qm6Var2.w;
                if ((om6Var != null && om6Var.getVisibility() != 8) || qm6Var2.l0) {
                    return false;
                }
                return true;
            default:
                if (getVisibility() != 0) {
                    return false;
                }
                ol6 ol6Var = (ol6) hvaVar;
                if (ol6Var.Q > 0 && ol6Var.O != null) {
                    return false;
                }
                return true;
        }
    }

    public om6(ol6 ol6Var, Context context) {
        super(ol6Var.b0, context);
        this.e = (byte) 2;
        this.f = ol6Var;
    }
}
