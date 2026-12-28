package defpackage;

import android.content.Context;
public final class sn6 extends ql6 {
    public final byte e;
    public final fva f;

    public sn6(un6 un6Var, Context context, byte b) {
        super(un6Var.y0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = un6Var;
                super(un6Var.y0, context);
                return;
            default:
                this.f = un6Var;
                return;
        }
    }

    @Override
    public final boolean a() {
        byte b = this.e;
        fva fvaVar = this.f;
        switch (b) {
            case 0:
                return ((un6) fvaVar).o0;
            case 1:
                return ((un6) fvaVar).o0;
            default:
                return ((qm6) fvaVar).Q;
        }
    }

    @Override
    public final boolean b() {
        byte b = this.e;
        fva fvaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() != 0) {
                    return false;
                }
                un6 un6Var = (un6) fvaVar;
                if (un6Var.e0 > 0 && un6Var.a0 != null) {
                    return false;
                }
                return true;
            case 1:
                un6 un6Var2 = (un6) fvaVar;
                if (!isClickable() || getVisibility() != 0 || un6Var2.j0) {
                    return false;
                }
                sn6 sn6Var = un6Var2.w;
                if ((sn6Var != null && sn6Var.getVisibility() != 8) || un6Var2.o0) {
                    return false;
                }
                return true;
            default:
                if (getVisibility() != 0) {
                    return false;
                }
                qm6 qm6Var = (qm6) fvaVar;
                if (qm6Var.T > 0 && qm6Var.R != null) {
                    return false;
                }
                return true;
        }
    }

    public sn6(qm6 qm6Var, Context context) {
        super(qm6Var.e0, context);
        this.e = (byte) 2;
        this.f = qm6Var;
    }
}
