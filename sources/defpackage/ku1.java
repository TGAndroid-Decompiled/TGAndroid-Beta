package defpackage;

import android.view.View;
public final class ku1 extends fo {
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
                ((q87) obj).e = f;
                View view = ju1Var.c.R.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                ((q87) obj).g = f;
                View view2 = ju1Var.c.R.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            default:
                ((q87) obj).f = f;
                View view3 = ju1Var.c.R.fragmentView;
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
                return Float.valueOf(((q87) obj).e);
            case 1:
                return Float.valueOf(((q87) obj).g);
            default:
                return Float.valueOf(((q87) obj).f);
        }
    }
}
