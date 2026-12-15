package defpackage;

import android.content.Context;
public final class nn6 extends ol6 {
    public final byte e;
    public final twa f;

    public nn6(pn6 pn6Var, Context context, byte b) {
        super(pn6Var.v0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = pn6Var;
                super(pn6Var.v0, context);
                return;
            default:
                this.f = pn6Var;
                return;
        }
    }

    @Override
    public final boolean a() {
        byte b = this.e;
        twa twaVar = this.f;
        switch (b) {
            case 0:
                return ((pn6) twaVar).l0;
            case 1:
                return ((pn6) twaVar).l0;
            default:
                return ((nm6) twaVar).N;
        }
    }

    @Override
    public final boolean b() {
        byte b = this.e;
        twa twaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() != 0) {
                    return false;
                }
                pn6 pn6Var = (pn6) twaVar;
                if (pn6Var.b0 > 0 && pn6Var.U != null) {
                    return false;
                }
                return true;
            case 1:
                pn6 pn6Var2 = (pn6) twaVar;
                if (!isClickable() || getVisibility() != 0 || pn6Var2.g0) {
                    return false;
                }
                nn6 nn6Var = pn6Var2.w;
                if ((nn6Var != null && nn6Var.getVisibility() != 8) || pn6Var2.l0) {
                    return false;
                }
                return true;
            default:
                if (getVisibility() != 0) {
                    return false;
                }
                nm6 nm6Var = (nm6) twaVar;
                if (nm6Var.Q > 0 && nm6Var.O != null) {
                    return false;
                }
                return true;
        }
    }

    public nn6(nm6 nm6Var, Context context) {
        super(nm6Var.b0, context);
        this.e = (byte) 2;
        this.f = nm6Var;
    }
}
