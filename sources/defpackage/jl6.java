package defpackage;

import android.content.Context;
public final class jl6 extends lj6 {
    public final byte e;
    public final qua f;

    public jl6(ll6 ll6Var, Context context, byte b) {
        super(ll6Var.v0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = ll6Var;
                super(ll6Var.v0, context);
                return;
            default:
                this.f = ll6Var;
                return;
        }
    }

    @Override
    public final boolean a() {
        byte b = this.e;
        qua quaVar = this.f;
        switch (b) {
            case 0:
                return ((ll6) quaVar).l0;
            case 1:
                return ((ll6) quaVar).l0;
            default:
                return ((kk6) quaVar).N;
        }
    }

    @Override
    public final boolean b() {
        byte b = this.e;
        qua quaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() != 0) {
                    return false;
                }
                ll6 ll6Var = (ll6) quaVar;
                if (ll6Var.b0 > 0 && ll6Var.U != null) {
                    return false;
                }
                return true;
            case 1:
                ll6 ll6Var2 = (ll6) quaVar;
                if (!isClickable() || getVisibility() != 0 || ll6Var2.g0) {
                    return false;
                }
                jl6 jl6Var = ll6Var2.w;
                if ((jl6Var != null && jl6Var.getVisibility() != 8) || ll6Var2.l0) {
                    return false;
                }
                return true;
            default:
                if (getVisibility() != 0) {
                    return false;
                }
                kk6 kk6Var = (kk6) quaVar;
                if (kk6Var.Q > 0 && kk6Var.O != null) {
                    return false;
                }
                return true;
        }
    }

    public jl6(kk6 kk6Var, Context context) {
        super(kk6Var.b0, context);
        this.e = (byte) 2;
        this.f = kk6Var;
    }
}
