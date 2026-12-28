package defpackage;

import android.location.Location;
import android.view.View;
public final class o52 implements Runnable {
    public final byte a;
    public final a62 b;

    public o52(a62 a62Var, byte b) {
        this.a = b;
        this.b = a62Var;
    }

    @Override
    public final void run() {
        Location location;
        byte b = this.a;
        a62 a62Var = this.b;
        switch (b) {
            case 0:
            case 3:
                a62Var.e0();
                return;
            case 1:
                a62Var.r0();
                return;
            case 2:
                double[] dArr = a62Var.d.C4;
                a62Var.w0(dArr[0], dArr[1]);
                return;
            case 4:
                a62Var.getClass();
                nm.h3(new o52(a62Var, (byte) 7));
                return;
            case 5:
                rj6 rj6Var = a62Var.i0;
                a62Var.s0();
                if (a62Var.F0) {
                    a62Var.F0 = false;
                    return;
                }
                j85 j85Var = a62Var.b0;
                if (j85Var != null && (location = a62Var.D0) != null) {
                    location.setLatitude(((nq5) j85Var.d().b).a);
                    a62Var.D0.setLongitude(((nq5) a62Var.b0.d().b).b);
                }
                rj6Var.L(a62Var.D0);
                rj6Var.H();
                return;
            case 6:
                View view = a62Var.g0;
                if (view.getTag() == null) {
                    view.animate().alpha(0.0f).setDuration(180L).start();
                    return;
                }
                return;
            case 7:
                View view2 = a62Var.g0;
                view2.setTag(1);
                view2.animate().alpha(0.0f).setDuration(180L).start();
                a62Var.s0();
                return;
            case 8:
                a62Var.w0(0.0d, 0.0d);
                return;
            default:
                a62Var.o();
                a62Var.invalidate();
                return;
        }
    }
}
