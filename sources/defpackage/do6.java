package defpackage;

import android.content.Context;
public final class do6 extends dm6 {
    public final byte e;
    public final uya f;

    public do6(fo6 fo6Var, Context context, byte b) {
        super(fo6Var.v0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = fo6Var;
                super(fo6Var.v0, context);
                return;
            default:
                this.f = fo6Var;
                return;
        }
    }

    @Override
    public final boolean a() {
        byte b = this.e;
        uya uyaVar = this.f;
        switch (b) {
            case 0:
                return ((fo6) uyaVar).l0;
            case 1:
                return ((fo6) uyaVar).l0;
            default:
                return ((cn6) uyaVar).N;
        }
    }

    @Override
    public final boolean b() {
        byte b = this.e;
        uya uyaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() != 0) {
                    return false;
                }
                fo6 fo6Var = (fo6) uyaVar;
                if (fo6Var.b0 > 0 && fo6Var.U != null) {
                    return false;
                }
                return true;
            case 1:
                fo6 fo6Var2 = (fo6) uyaVar;
                if (!isClickable() || getVisibility() != 0 || fo6Var2.g0) {
                    return false;
                }
                do6 do6Var = fo6Var2.w;
                if ((do6Var != null && do6Var.getVisibility() != 8) || fo6Var2.l0) {
                    return false;
                }
                return true;
            default:
                if (getVisibility() != 0) {
                    return false;
                }
                cn6 cn6Var = (cn6) uyaVar;
                if (cn6Var.Q > 0 && cn6Var.O != null) {
                    return false;
                }
                return true;
        }
    }

    public do6(cn6 cn6Var, Context context) {
        super(cn6Var.b0, context);
        this.e = (byte) 2;
        this.f = cn6Var;
    }
}
