package defpackage;

import android.content.Context;
public final class pm6 extends qk6 {
    public final byte e;
    public final nva f;

    public pm6(rm6 rm6Var, Context context, byte b) {
        super(rm6Var.v0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = rm6Var;
                super(rm6Var.v0, context);
                return;
            default:
                this.f = rm6Var;
                return;
        }
    }

    @Override
    public final boolean a() {
        byte b = this.e;
        nva nvaVar = this.f;
        switch (b) {
            case 0:
                return ((rm6) nvaVar).l0;
            case 1:
                return ((rm6) nvaVar).l0;
            default:
                return ((pl6) nvaVar).N;
        }
    }

    @Override
    public final boolean b() {
        byte b = this.e;
        nva nvaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() != 0) {
                    return false;
                }
                rm6 rm6Var = (rm6) nvaVar;
                if (rm6Var.b0 > 0 && rm6Var.U != null) {
                    return false;
                }
                return true;
            case 1:
                rm6 rm6Var2 = (rm6) nvaVar;
                if (!isClickable() || getVisibility() != 0 || rm6Var2.g0) {
                    return false;
                }
                pm6 pm6Var = rm6Var2.w;
                if ((pm6Var != null && pm6Var.getVisibility() != 8) || rm6Var2.l0) {
                    return false;
                }
                return true;
            default:
                if (getVisibility() != 0) {
                    return false;
                }
                pl6 pl6Var = (pl6) nvaVar;
                if (pl6Var.Q > 0 && pl6Var.O != null) {
                    return false;
                }
                return true;
        }
    }

    public pm6(pl6 pl6Var, Context context) {
        super(pl6Var.b0, context);
        this.e = (byte) 2;
        this.f = pl6Var;
    }
}
