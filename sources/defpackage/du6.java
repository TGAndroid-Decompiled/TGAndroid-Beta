package defpackage;

import android.content.Context;
public final class du6 extends bs6 {
    public final byte e;
    public final p5b f;

    public du6(fu6 fu6Var, Context context, byte b) {
        super(fu6Var.y0, context);
        this.e = b;
        switch (b) {
            case 1:
                this.f = fu6Var;
                super(fu6Var.y0, context);
                return;
            default:
                this.f = fu6Var;
                return;
        }
    }

    @Override
    public final boolean a() {
        byte b = this.e;
        p5b p5bVar = this.f;
        switch (b) {
            case 0:
                return ((fu6) p5bVar).o0;
            case 1:
                return ((fu6) p5bVar).o0;
            default:
                return ((ct6) p5bVar).Q;
        }
    }

    @Override
    public final boolean b() {
        byte b = this.e;
        p5b p5bVar = this.f;
        switch (b) {
            case 0:
                if (getVisibility() != 0) {
                    return false;
                }
                fu6 fu6Var = (fu6) p5bVar;
                if (fu6Var.e0 > 0 && fu6Var.a0 != null) {
                    return false;
                }
                return true;
            case 1:
                fu6 fu6Var2 = (fu6) p5bVar;
                if (!isClickable() || getVisibility() != 0 || fu6Var2.j0) {
                    return false;
                }
                du6 du6Var = fu6Var2.w;
                if ((du6Var != null && du6Var.getVisibility() != 8) || fu6Var2.o0) {
                    return false;
                }
                return true;
            default:
                if (getVisibility() != 0) {
                    return false;
                }
                ct6 ct6Var = (ct6) p5bVar;
                if (ct6Var.T > 0 && ct6Var.R != null) {
                    return false;
                }
                return true;
        }
    }

    public du6(ct6 ct6Var, Context context) {
        super(ct6Var.e0, context);
        this.e = (byte) 2;
        this.f = ct6Var;
    }
}
