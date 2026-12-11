package defpackage;

import android.view.View;
public final class pu1 extends ro {
    public final byte b;
    public final ou1 c;

    public pu1(ou1 ou1Var, byte b) {
        super("p2", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = ou1Var;
                super("progress", (byte) 0);
                return;
            case 2:
                this.c = ou1Var;
                super("alpha", (byte) 0);
                return;
            default:
                this.c = ou1Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        byte b = this.b;
        ou1 ou1Var = this.c;
        switch (b) {
            case 0:
                ((y97) obj).e = f;
                View view = ou1Var.c.R.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                ((y97) obj).g = f;
                View view2 = ou1Var.c.R.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            default:
                ((y97) obj).f = f;
                View view3 = ou1Var.c.R.fragmentView;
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
                return Float.valueOf(((y97) obj).e);
            case 1:
                return Float.valueOf(((y97) obj).g);
            default:
                return Float.valueOf(((y97) obj).f);
        }
    }
}
