package defpackage;

import android.content.Context;
public final class bj6 extends dh6 {
    public final byte e;
    public final xqa f;

    public bj6(dj6 dj6Var, Context context, byte b) {
        super(dj6Var.v0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = dj6Var;
                super(dj6Var.v0, context);
                return;
            default:
                this.f = dj6Var;
                return;
        }
    }

    @Override
    public final boolean a() {
        byte b = this.e;
        xqa xqaVar = this.f;
        switch (b) {
            case 0:
                return ((dj6) xqaVar).l0;
            case 1:
                return ((dj6) xqaVar).l0;
            default:
                return ((ci6) xqaVar).N;
        }
    }

    @Override
    public final boolean b() {
        byte b = this.e;
        xqa xqaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() != 0) {
                    return false;
                }
                dj6 dj6Var = (dj6) xqaVar;
                if (dj6Var.b0 > 0 && dj6Var.U != null) {
                    return false;
                }
                return true;
            case 1:
                dj6 dj6Var2 = (dj6) xqaVar;
                if (!isClickable() || getVisibility() != 0 || dj6Var2.g0) {
                    return false;
                }
                bj6 bj6Var = dj6Var2.w;
                if ((bj6Var != null && bj6Var.getVisibility() != 8) || dj6Var2.l0) {
                    return false;
                }
                return true;
            default:
                if (getVisibility() != 0) {
                    return false;
                }
                ci6 ci6Var = (ci6) xqaVar;
                if (ci6Var.Q > 0 && ci6Var.O != null) {
                    return false;
                }
                return true;
        }
    }

    public bj6(ci6 ci6Var, Context context) {
        super(ci6Var.b0, context);
        this.e = (byte) 2;
        this.f = ci6Var;
    }
}
