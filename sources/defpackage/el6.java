package defpackage;

import android.content.Context;
public final class el6 extends gj6 {
    public final byte e;
    public final hua f;

    public el6(gl6 gl6Var, Context context, byte b) {
        super(gl6Var.v0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = gl6Var;
                super(gl6Var.v0, context);
                return;
            default:
                this.f = gl6Var;
                return;
        }
    }

    @Override
    public final boolean a() {
        byte b = this.e;
        hua huaVar = this.f;
        switch (b) {
            case 0:
                return ((gl6) huaVar).l0;
            case 1:
                return ((gl6) huaVar).l0;
            default:
                return ((fk6) huaVar).N;
        }
    }

    @Override
    public final boolean b() {
        byte b = this.e;
        hua huaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() != 0) {
                    return false;
                }
                gl6 gl6Var = (gl6) huaVar;
                if (gl6Var.b0 > 0 && gl6Var.U != null) {
                    return false;
                }
                return true;
            case 1:
                gl6 gl6Var2 = (gl6) huaVar;
                if (!isClickable() || getVisibility() != 0 || gl6Var2.g0) {
                    return false;
                }
                el6 el6Var = gl6Var2.w;
                if ((el6Var != null && el6Var.getVisibility() != 8) || gl6Var2.l0) {
                    return false;
                }
                return true;
            default:
                if (getVisibility() != 0) {
                    return false;
                }
                fk6 fk6Var = (fk6) huaVar;
                if (fk6Var.Q > 0 && fk6Var.O != null) {
                    return false;
                }
                return true;
        }
    }

    public el6(fk6 fk6Var, Context context) {
        super(fk6Var.b0, context);
        this.e = (byte) 2;
        this.f = fk6Var;
    }
}
