package defpackage;

import android.view.View;
public final class ku1 extends ep {
    public final byte b;
    public final ju1 c;

    public ku1(ju1 ju1Var, byte b) {
        super("p2", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = ju1Var;
                super("progress", (byte) 0);
                return;
            case 2:
                this.c = ju1Var;
                super("alpha", (byte) 0);
                return;
            default:
                this.c = ju1Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        byte b = this.b;
        ju1 ju1Var = this.c;
        switch (b) {
            case 0:
                ((yb7) obj).e = f;
                View view = ju1Var.c.U.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                ((yb7) obj).g = f;
                View view2 = ju1Var.c.U.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            default:
                ((yb7) obj).f = f;
                View view3 = ju1Var.c.U.fragmentView;
                if (view3 != null) {
                    view3.invalidate();
                    return;
                }
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Float.valueOf(((yb7) obj).e);
            case 1:
                return Float.valueOf(((yb7) obj).g);
            default:
                return Float.valueOf(((yb7) obj).f);
        }
    }
}
