package defpackage;

import android.view.View;
public final class ou1 extends so {
    public final byte b;
    public final nu1 c;

    public ou1(nu1 nu1Var, byte b) {
        super("p2", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = nu1Var;
                super("progress", (byte) 0);
                return;
            case 2:
                this.c = nu1Var;
                super("alpha", (byte) 0);
                return;
            default:
                this.c = nu1Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        byte b = this.b;
        nu1 nu1Var = this.c;
        switch (b) {
            case 0:
                ((za7) obj).e = f;
                View view = nu1Var.c.R.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                ((za7) obj).g = f;
                View view2 = nu1Var.c.R.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            default:
                ((za7) obj).f = f;
                View view3 = nu1Var.c.R.fragmentView;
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
                return Float.valueOf(((za7) obj).e);
            case 1:
                return Float.valueOf(((za7) obj).g);
            default:
                return Float.valueOf(((za7) obj).f);
        }
    }
}
