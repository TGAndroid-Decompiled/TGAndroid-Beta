package defpackage;

import android.view.View;
public final class kt1 extends rn {
    public final byte b;
    public final jt1 c;

    public kt1(jt1 jt1Var, byte b) {
        super("p2", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = jt1Var;
                super("progress", (byte) 0);
                return;
            case 2:
                this.c = jt1Var;
                super("alpha", (byte) 0);
                return;
            default:
                this.c = jt1Var;
                return;
        }
    }

    @Override
    public final void b(Object obj, float f) {
        byte b = this.b;
        jt1 jt1Var = this.c;
        switch (b) {
            case 0:
                ((w67) obj).e = f;
                View view = jt1Var.c.R.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                ((w67) obj).g = f;
                View view2 = jt1Var.c.R.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            default:
                ((w67) obj).f = f;
                View view3 = jt1Var.c.R.fragmentView;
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
                return Float.valueOf(((w67) obj).e);
            case 1:
                return Float.valueOf(((w67) obj).g);
            default:
                return Float.valueOf(((w67) obj).f);
        }
    }
}
