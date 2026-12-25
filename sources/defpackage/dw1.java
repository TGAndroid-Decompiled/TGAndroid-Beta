package defpackage;

import android.view.View;
public final class dw1 extends tp {
    public final byte b;
    public final cw1 c;

    public dw1(cw1 cw1Var, byte b) {
        super("p2", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = cw1Var;
                super("progress", (byte) 0);
                return;
            case 2:
                this.c = cw1Var;
                super("alpha", (byte) 0);
                return;
            default:
                this.c = cw1Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        byte b = this.b;
        cw1 cw1Var = this.c;
        switch (b) {
            case 0:
                ((mh7) obj).e = f;
                View view = cw1Var.c.U.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                ((mh7) obj).g = f;
                View view2 = cw1Var.c.U.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            default:
                ((mh7) obj).f = f;
                View view3 = cw1Var.c.U.fragmentView;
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
                return Float.valueOf(((mh7) obj).e);
            case 1:
                return Float.valueOf(((mh7) obj).g);
            default:
                return Float.valueOf(((mh7) obj).f);
        }
    }
}
