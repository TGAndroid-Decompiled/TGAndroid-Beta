package defpackage;

import android.content.Context;
public final class uk6 extends wi6 {
    public final byte e;
    public final vsa f;

    public uk6(wk6 wk6Var, Context context, byte b) {
        super(wk6Var.v0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = wk6Var;
                super(wk6Var.v0, context);
                return;
            default:
                this.f = wk6Var;
                return;
        }
    }

    @Override
    public final boolean a() {
        byte b = this.e;
        vsa vsaVar = this.f;
        switch (b) {
            case 0:
                return ((wk6) vsaVar).l0;
            case 1:
                return ((wk6) vsaVar).l0;
            default:
                return ((vj6) vsaVar).N;
        }
    }

    @Override
    public final boolean b() {
        byte b = this.e;
        vsa vsaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() != 0) {
                    return false;
                }
                wk6 wk6Var = (wk6) vsaVar;
                if (wk6Var.b0 > 0 && wk6Var.U != null) {
                    return false;
                }
                return true;
            case 1:
                wk6 wk6Var2 = (wk6) vsaVar;
                if (!isClickable() || getVisibility() != 0 || wk6Var2.g0) {
                    return false;
                }
                uk6 uk6Var = wk6Var2.w;
                if ((uk6Var != null && uk6Var.getVisibility() != 8) || wk6Var2.l0) {
                    return false;
                }
                return true;
            default:
                if (getVisibility() != 0) {
                    return false;
                }
                vj6 vj6Var = (vj6) vsaVar;
                if (vj6Var.Q > 0 && vj6Var.O != null) {
                    return false;
                }
                return true;
        }
    }

    public uk6(vj6 vj6Var, Context context) {
        super(vj6Var.b0, context);
        this.e = (byte) 2;
        this.f = vj6Var;
    }
}
