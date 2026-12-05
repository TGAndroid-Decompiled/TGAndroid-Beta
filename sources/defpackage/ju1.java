package defpackage;

import android.view.View;
public final class ju1 extends fo {
    public final byte b;
    public final iu1 c;

    public ju1(iu1 iu1Var, byte b) {
        super("p2", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = iu1Var;
                super("progress", (byte) 0);
                return;
            case 2:
                this.c = iu1Var;
                super("alpha", (byte) 0);
                return;
            default:
                this.c = iu1Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        byte b = this.b;
        iu1 iu1Var = this.c;
        switch (b) {
            case 0:
                ((a97) obj).e = f;
                View view = iu1Var.c.R.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                ((a97) obj).g = f;
                View view2 = iu1Var.c.R.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            default:
                ((a97) obj).f = f;
                View view3 = iu1Var.c.R.fragmentView;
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
                return Float.valueOf(((a97) obj).e);
            case 1:
                return Float.valueOf(((a97) obj).g);
            default:
                return Float.valueOf(((a97) obj).f);
        }
    }
}
