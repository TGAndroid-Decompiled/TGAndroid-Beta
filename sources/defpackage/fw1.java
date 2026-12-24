package defpackage;

import android.view.View;
public final class fw1 extends tp {
    public final byte b;
    public final ew1 c;

    public fw1(ew1 ew1Var, byte b) {
        super("p2", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = ew1Var;
                super("progress", (byte) 0);
                return;
            case 2:
                this.c = ew1Var;
                super("alpha", (byte) 0);
                return;
            default:
                this.c = ew1Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        byte b = this.b;
        ew1 ew1Var = this.c;
        switch (b) {
            case 0:
                ((bi7) obj).e = f;
                View view = ew1Var.c.U.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                ((bi7) obj).g = f;
                View view2 = ew1Var.c.U.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            default:
                ((bi7) obj).f = f;
                View view3 = ew1Var.c.U.fragmentView;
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
                return Float.valueOf(((bi7) obj).e);
            case 1:
                return Float.valueOf(((bi7) obj).g);
            default:
                return Float.valueOf(((bi7) obj).f);
        }
    }
}
