package defpackage;

import android.view.View;
public final class mt1 extends gp {
    public final byte b;
    public final lt1 c;

    public mt1(lt1 lt1Var, byte b) {
        super("p2", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = lt1Var;
                super("progress", (byte) 0);
                return;
            case 2:
                this.c = lt1Var;
                super("alpha", (byte) 0);
                return;
            default:
                this.c = lt1Var;
                return;
        }
    }

    @Override
    public final void c(Object obj, float f) {
        byte b = this.b;
        lt1 lt1Var = this.c;
        switch (b) {
            case 0:
                ((v77) obj).e = f;
                View view = lt1Var.c.U.fragmentView;
                if (view != null) {
                    view.invalidate();
                    return;
                }
                return;
            case 1:
                ((v77) obj).g = f;
                View view2 = lt1Var.c.U.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    return;
                }
                return;
            default:
                ((v77) obj).f = f;
                View view3 = lt1Var.c.U.fragmentView;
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
                return Float.valueOf(((v77) obj).e);
            case 1:
                return Float.valueOf(((v77) obj).g);
            default:
                return Float.valueOf(((v77) obj).f);
        }
    }
}
