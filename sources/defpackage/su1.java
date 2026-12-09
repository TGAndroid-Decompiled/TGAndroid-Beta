package defpackage;

import android.view.View;
public final class su1 extends ro {
    public final byte b;
    public final ru1 c;

    public su1(ru1 ru1Var, byte b) {
        super("p2", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = ru1Var;
                super("progress", (byte) 0);
                return;
            case 2:
                this.c = ru1Var;
                super("alpha", (byte) 0);
                return;
            default:
                this.c = ru1Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        byte b = this.b;
        ru1 ru1Var = this.c;
        switch (b) {
            case 0:
                ((la7) obj).e = f;
                View view = ru1Var.c.R.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                ((la7) obj).g = f;
                View view2 = ru1Var.c.R.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            default:
                ((la7) obj).f = f;
                View view3 = ru1Var.c.R.fragmentView;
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
                return Float.valueOf(((la7) obj).e);
            case 1:
                return Float.valueOf(((la7) obj).g);
            default:
                return Float.valueOf(((la7) obj).f);
        }
    }
}
