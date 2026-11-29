package defpackage;

import android.view.View;
public final class hu1 extends so {
    public final byte b;
    public final gu1 c;

    public hu1(gu1 gu1Var, byte b) {
        super("p2", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = gu1Var;
                super("progress", (byte) 0);
                return;
            case 2:
                this.c = gu1Var;
                super("alpha", (byte) 0);
                return;
            default:
                this.c = gu1Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        byte b = this.b;
        gu1 gu1Var = this.c;
        switch (b) {
            case 0:
                ((o67) obj).e = f;
                View view = gu1Var.c.R.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                ((o67) obj).g = f;
                View view2 = gu1Var.c.R.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            default:
                ((o67) obj).f = f;
                View view3 = gu1Var.c.R.fragmentView;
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
                return Float.valueOf(((o67) obj).e);
            case 1:
                return Float.valueOf(((o67) obj).g);
            default:
                return Float.valueOf(((o67) obj).f);
        }
    }
}
