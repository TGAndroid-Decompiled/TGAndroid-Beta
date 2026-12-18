package defpackage;

import android.view.View;
public final class hv1 extends to {
    public final byte b;
    public final gv1 c;

    public hv1(gv1 gv1Var, byte b) {
        super("p2", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = gv1Var;
                super("progress", (byte) 0);
                return;
            case 2:
                this.c = gv1Var;
                super("alpha", (byte) 0);
                return;
            default:
                this.c = gv1Var;
                return;
        }
    }

    @Override
    public final void b(Object obj, float f) {
        byte b = this.b;
        gv1 gv1Var = this.c;
        switch (b) {
            case 0:
                ((qg7) obj).e = f;
                View view = gv1Var.c.U.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                ((qg7) obj).g = f;
                View view2 = gv1Var.c.U.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            default:
                ((qg7) obj).f = f;
                View view3 = gv1Var.c.U.fragmentView;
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
                return Float.valueOf(((qg7) obj).e);
            case 1:
                return Float.valueOf(((qg7) obj).g);
            default:
                return Float.valueOf(((qg7) obj).f);
        }
    }
}
