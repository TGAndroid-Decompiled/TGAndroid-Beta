package defpackage;

import android.content.Context;
public final class pn6 extends ql6 {
    public final byte e;
    public final vwa f;

    public pn6(rn6 rn6Var, Context context, byte b) {
        super(rn6Var.v0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = rn6Var;
                super(rn6Var.v0, context);
                return;
            default:
                this.f = rn6Var;
                return;
        }
    }

    @Override
    public final boolean a() {
        byte b = this.e;
        vwa vwaVar = this.f;
        switch (b) {
            case 0:
                return ((rn6) vwaVar).l0;
            case 1:
                return ((rn6) vwaVar).l0;
            default:
                return ((pm6) vwaVar).N;
        }
    }

    @Override
    public final boolean b() {
        byte b = this.e;
        vwa vwaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() != 0) {
                    return false;
                }
                rn6 rn6Var = (rn6) vwaVar;
                if (rn6Var.b0 > 0 && rn6Var.U != null) {
                    return false;
                }
                return true;
            case 1:
                rn6 rn6Var2 = (rn6) vwaVar;
                if (!isClickable() || getVisibility() != 0 || rn6Var2.g0) {
                    return false;
                }
                pn6 pn6Var = rn6Var2.w;
                if ((pn6Var != null && pn6Var.getVisibility() != 8) || rn6Var2.l0) {
                    return false;
                }
                return true;
            default:
                if (getVisibility() != 0) {
                    return false;
                }
                pm6 pm6Var = (pm6) vwaVar;
                if (pm6Var.Q > 0 && pm6Var.O != null) {
                    return false;
                }
                return true;
        }
    }

    public pn6(pm6 pm6Var, Context context) {
        super(pm6Var.b0, context);
        this.e = (byte) 2;
        this.f = pm6Var;
    }
}
