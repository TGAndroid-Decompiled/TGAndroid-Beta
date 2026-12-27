package defpackage;

import android.location.Location;
import android.view.View;
public final class o72 implements Runnable {
    public final byte a;
    public final a82 b;

    public o72(a82 a82Var, byte b) {
        this.a = b;
        this.b = a82Var;
    }

    @Override
    public final void run() {
        Location location;
        byte b = this.a;
        a82 a82Var = this.b;
        switch (b) {
            case 0:
            case 3:
                a82Var.d0();
                return;
            case 1:
                a82Var.r0();
                return;
            case 2:
                double[] dArr = a82Var.d.C4;
                a82Var.w0(dArr[0], dArr[1]);
                return;
            case 4:
                a82Var.getClass();
                an.h3(new o72(a82Var, (byte) 7));
                return;
            case 5:
                yp6 yp6Var = a82Var.i0;
                a82Var.s0();
                if (a82Var.F0) {
                    a82Var.F0 = false;
                    return;
                }
                mc5 mc5Var = a82Var.b0;
                if (mc5Var != null && (location = a82Var.D0) != null) {
                    location.setLatitude(((cw5) mc5Var.d().b).a);
                    a82Var.D0.setLongitude(((cw5) a82Var.b0.d().b).b);
                }
                yp6Var.L(a82Var.D0);
                yp6Var.H();
                return;
            case 6:
                View view = a82Var.g0;
                if (view.getTag() == null) {
                    view.animate().alpha(0.0f).setDuration(180L).start();
                    return;
                }
                return;
            case 7:
                View view2 = a82Var.g0;
                view2.setTag(1);
                view2.animate().alpha(0.0f).setDuration(180L).start();
                a82Var.s0();
                return;
            case 8:
                a82Var.w0(0.0d, 0.0d);
                return;
            default:
                a82Var.o();
                a82Var.invalidate();
                return;
        }
    }
}
