package defpackage;

import android.location.Location;
import android.view.View;
public final class s52 implements Runnable {
    public final byte a;
    public final d62 b;

    public s52(d62 d62Var, byte b) {
        this.a = b;
        this.b = d62Var;
    }

    @Override
    public final void run() {
        Location location;
        byte b = this.a;
        d62 d62Var = this.b;
        switch (b) {
            case 0:
            case 3:
                d62Var.d0();
                return;
            case 1:
                d62Var.q0();
                return;
            case 2:
                double[] dArr = d62Var.d.z4;
                d62Var.v0(dArr[0], dArr[1]);
                return;
            case 4:
                d62Var.getClass();
                pl.e3(new s52(d62Var, (byte) 7));
                return;
            case 5:
                xg6 xg6Var = d62Var.f0;
                d62Var.r0();
                if (d62Var.C0) {
                    d62Var.C0 = false;
                    return;
                }
                i45 i45Var = d62Var.V;
                if (i45Var != null && (location = d62Var.A0) != null) {
                    location.setLatitude(((wn5) i45Var.d().b).a);
                    d62Var.A0.setLongitude(((wn5) d62Var.V.d().b).b);
                }
                xg6Var.L(d62Var.A0);
                xg6Var.H();
                return;
            case 6:
                View view = d62Var.d0;
                if (view.getTag() == null) {
                    view.animate().alpha(0.0f).setDuration(180L).start();
                    return;
                }
                return;
            case 7:
                View view2 = d62Var.d0;
                view2.setTag(1);
                view2.animate().alpha(0.0f).setDuration(180L).start();
                d62Var.r0();
                return;
            case 8:
                d62Var.v0(0.0d, 0.0d);
                return;
            default:
                d62Var.d.e.g();
                d62Var.invalidate();
                return;
        }
    }
}
