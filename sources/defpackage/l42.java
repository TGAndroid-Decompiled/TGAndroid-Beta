package defpackage;

import android.location.Location;
import android.view.View;
public final class l42 implements Runnable {
    public final byte a;
    public final x42 b;

    public l42(x42 x42Var, byte b) {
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
                x42Var.d0();
                return;
            case 1:
                x42Var.q0();
                return;
            case 2:
                double[] dArr = x42Var.d.C4;
                x42Var.v0(dArr[0], dArr[1]);
                return;
            case 4:
                x42Var.getClass();
                pm.h3(new l42(x42Var, (byte) 7));
                return;
            case 5:
                wg6 wg6Var = x42Var.i0;
                x42Var.r0();
                if (x42Var.F0) {
                    x42Var.F0 = false;
                    return;
                }
                p55 p55Var = x42Var.b0;
                if (p55Var != null && (location = x42Var.D0) != null) {
                    location.setLatitude(((jn5) p55Var.d().b).a);
                    x42Var.D0.setLongitude(((jn5) x42Var.b0.d().b).b);
                }
                wg6Var.L(x42Var.D0);
                wg6Var.H();
                return;
            case 6:
                View view = x42Var.g0;
                if (view.getTag() == null) {
                    view.animate().alpha(0.0f).setDuration(180L).start();
                    return;
                }
                return;
            case 7:
                View view2 = x42Var.g0;
                view2.setTag(1);
                view2.animate().alpha(0.0f).setDuration(180L).start();
                x42Var.r0();
                return;
            case 8:
                x42Var.v0(0.0d, 0.0d);
                return;
            default:
                x42Var.o();
                x42Var.invalidate();
                return;
        }
    }
}
