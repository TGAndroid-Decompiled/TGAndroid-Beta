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
                x42Var.b0();
                return;
            case 2:
                double[] dArr = x42Var.b.x4;
                x42Var.f0(dArr[0], dArr[1]);
                return;
            case 4:
                x42Var.getClass();
                gl.d3(new n42(x42Var, (byte) 7));
                return;
            case 5:
                zd6 zd6Var = x42Var.L;
                if (x42Var.l0) {
                    x42Var.l0 = false;
                    return;
                }
                u15 u15Var = x42Var.E;
                if (u15Var != null && (location = x42Var.j0) != null) {
                    location.setLatitude(((zk5) u15Var.d().b).a);
                    x42Var.j0.setLongitude(((zk5) x42Var.E.d().b).b);
                }
                zd6Var.L(x42Var.j0);
                zd6Var.H();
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
                x42Var.f0(0.0d, 0.0d);
                return;
        }
    }
}
