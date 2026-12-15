package defpackage;

import android.content.Context;
public final class kn6 extends ll6 {
    public final byte e;
    public final pwa f;

    public kn6(mn6 mn6Var, Context context, byte b) {
        super(mn6Var.v0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = mn6Var;
                super(mn6Var.v0, context);
                return;
            default:
                this.f = mn6Var;
                return;
        }
    }

    @Override
    public final boolean a() {
        byte b = this.e;
        pwa pwaVar = this.f;
        switch (b) {
            case 0:
                return ((mn6) pwaVar).l0;
            case 1:
                return ((mn6) pwaVar).l0;
            default:
                return ((km6) pwaVar).N;
        }
    }

    @Override
    public final boolean b() {
        byte b = this.e;
        pwa pwaVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() != 0) {
                    return false;
                }
                mn6 mn6Var = (mn6) pwaVar;
                if (mn6Var.b0 > 0 && mn6Var.U != null) {
                    return false;
                }
                return true;
            case 1:
                mn6 mn6Var2 = (mn6) pwaVar;
                if (!isClickable() || getVisibility() != 0 || mn6Var2.g0) {
                    return false;
                }
                kn6 kn6Var = mn6Var2.w;
                if ((kn6Var != null && kn6Var.getVisibility() != 8) || mn6Var2.l0) {
                    return false;
                }
                return true;
            default:
                if (getVisibility() != 0) {
                    return false;
                }
                km6 km6Var = (km6) pwaVar;
                if (km6Var.Q > 0 && km6Var.O != null) {
                    return false;
                }
                return true;
        }
    }

    public kn6(km6 km6Var, Context context) {
        super(km6Var.b0, context);
        this.e = (byte) 2;
        this.f = km6Var;
    }
}
