package defpackage;

import android.location.Location;
import android.view.View;
public final class n42 implements Runnable {
    public final byte a;
    public final x42 b;

    public n42(x42 x42Var, byte b) {
        this.a = b;
        this.b = x42Var;
    }

    @Override
    public final void run() {
        Location location;
        byte b = this.a;
        x42 x42Var = this.b;
        switch (b) {
            case 0:
            case 3:
                x42Var.O();
                return;
            case 1:
                x42Var.c0();
                return;
            case 2:
                double[] dArr = x42Var.b.x4;
                x42Var.g0(dArr[0], dArr[1]);
                return;
            case 4:
                x42Var.getClass();
                hl.d3(new n42(x42Var, (byte) 7));
                return;
            case 5:
                ef6 ef6Var = x42Var.L;
                if (x42Var.l0) {
                    x42Var.l0 = false;
                    return;
                }
                p25 p25Var = x42Var.E;
                if (p25Var != null && (location = x42Var.j0) != null) {
                    location.setLatitude(((dm5) p25Var.d().b).a);
                    x42Var.j0.setLongitude(((dm5) x42Var.E.d().b).b);
                }
                ef6Var.L(x42Var.j0);
                ef6Var.H();
                return;
            case 6:
                View view = x42Var.J;
                if (view.getTag() == null) {
                    view.animate().alpha(0.0f).setDuration(180L).start();
                    return;
                }
                return;
            case 7:
                View view2 = x42Var.J;
                view2.setTag(1);
                view2.animate().alpha(0.0f).setDuration(180L).start();
                return;
            default:
                x42Var.g0(0.0d, 0.0d);
                return;
        }
    }
}
