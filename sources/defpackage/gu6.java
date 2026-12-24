package defpackage;

import android.content.Context;
public final class gu6 extends es6 {
    public final byte e;
    public final o6b f;

    public gu6(iu6 iu6Var, Context context, byte b) {
        super(iu6Var.y0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = iu6Var;
                super(iu6Var.y0, context);
                return;
            default:
                this.f = iu6Var;
                return;
        }
    }

    @Override
    public final boolean a() {
        byte b = this.e;
        o6b o6bVar = this.f;
        switch (b) {
            case 0:
                return ((iu6) o6bVar).o0;
            case 1:
                return ((iu6) o6bVar).o0;
            default:
                return ((ft6) o6bVar).Q;
        }
    }

    @Override
    public final boolean b() {
        byte b = this.e;
        o6b o6bVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() != 0) {
                    return false;
                }
                iu6 iu6Var = (iu6) o6bVar;
                if (iu6Var.e0 > 0 && iu6Var.a0 != null) {
                    return false;
                }
                return true;
            case 1:
                iu6 iu6Var2 = (iu6) o6bVar;
                if (!isClickable() || getVisibility() != 0 || iu6Var2.j0) {
                    return false;
                }
                gu6 gu6Var = iu6Var2.w;
                if ((gu6Var != null && gu6Var.getVisibility() != 8) || iu6Var2.o0) {
                    return false;
                }
                return true;
            default:
                if (getVisibility() != 0) {
                    return false;
                }
                ft6 ft6Var = (ft6) o6bVar;
                if (ft6Var.T > 0 && ft6Var.R != null) {
                    return false;
                }
                return true;
        }
    }

    public gu6(ft6 ft6Var, Context context) {
        super(ft6Var.e0, context);
        this.e = (byte) 2;
        this.f = ft6Var;
    }
}
