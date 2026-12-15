package defpackage;

import android.content.Context;
public final class mn6 extends nl6 {
    public final byte e;
    public final swa f;

    public mn6(on6 on6Var, Context context, byte b) {
        super(on6Var.v0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = on6Var;
                super(on6Var.v0, context);
                return;
            default:
                this.f = on6Var;
                return;
        }
    }

    @Override
    public final boolean a() {
        byte b = this.e;
        swa swaVar = this.f;
        switch (b) {
            case 0:
                return ((on6) swaVar).l0;
            case 1:
                return ((on6) swaVar).l0;
            default:
                return ((mm6) swaVar).N;
        }
    }

    @Override
    public final boolean b() {
        byte b = this.e;
        swa swaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() != 0) {
                    return false;
                }
                on6 on6Var = (on6) swaVar;
                if (on6Var.b0 > 0 && on6Var.U != null) {
                    return false;
                }
                return true;
            case 1:
                on6 on6Var2 = (on6) swaVar;
                if (!isClickable() || getVisibility() != 0 || on6Var2.g0) {
                    return false;
                }
                mn6 mn6Var = on6Var2.w;
                if ((mn6Var != null && mn6Var.getVisibility() != 8) || on6Var2.l0) {
                    return false;
                }
                return true;
            default:
                if (getVisibility() != 0) {
                    return false;
                }
                mm6 mm6Var = (mm6) swaVar;
                if (mm6Var.Q > 0 && mm6Var.O != null) {
                    return false;
                }
                return true;
        }
    }

    public mn6(mm6 mm6Var, Context context) {
        super(mm6Var.b0, context);
        this.e = (byte) 2;
        this.f = mm6Var;
    }
}
