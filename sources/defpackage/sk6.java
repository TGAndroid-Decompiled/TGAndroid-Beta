package defpackage;

import android.content.Context;
public final class sk6 extends ui6 {
    public final byte e;
    public final usa f;

    public sk6(uk6 uk6Var, Context context, byte b) {
        super(uk6Var.v0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = uk6Var;
                super(uk6Var.v0, context);
                return;
            default:
                this.f = uk6Var;
                return;
        }
    }

    @Override
    public final boolean a() {
        byte b = this.e;
        usa usaVar = this.f;
        switch (b) {
            case 0:
                return ((uk6) usaVar).l0;
            case 1:
                return ((uk6) usaVar).l0;
            default:
                return ((tj6) usaVar).N;
        }
    }

    @Override
    public final boolean b() {
        byte b = this.e;
        usa usaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() != 0) {
                    return false;
                }
                uk6 uk6Var = (uk6) usaVar;
                if (uk6Var.b0 > 0 && uk6Var.U != null) {
                    return false;
                }
                return true;
            case 1:
                uk6 uk6Var2 = (uk6) usaVar;
                if (!isClickable() || getVisibility() != 0 || uk6Var2.g0) {
                    return false;
                }
                sk6 sk6Var = uk6Var2.w;
                if ((sk6Var != null && sk6Var.getVisibility() != 8) || uk6Var2.l0) {
                    return false;
                }
                return true;
            default:
                if (getVisibility() != 0) {
                    return false;
                }
                tj6 tj6Var = (tj6) usaVar;
                if (tj6Var.Q > 0 && tj6Var.O != null) {
                    return false;
                }
                return true;
        }
    }

    public sk6(tj6 tj6Var, Context context) {
        super(tj6Var.b0, context);
        this.e = (byte) 2;
        this.f = tj6Var;
    }
}
