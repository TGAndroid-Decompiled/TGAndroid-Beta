package defpackage;

import android.location.Location;
import android.view.View;
public final class t72 implements Runnable {
    public final byte a;
    public final f82 b;

    public t72(f82 f82Var, byte b) {
        this.a = b;
        this.b = f82Var;
    }

    @Override
    public final void run() {
        Location location;
        byte b = this.a;
        f82 f82Var = this.b;
        switch (b) {
            case 0:
            case 3:
                f82Var.d0();
                return;
            case 1:
                f82Var.q0();
                return;
            case 2:
                double[] dArr = f82Var.d.C4;
                f82Var.w0(dArr[0], dArr[1]);
                return;
            case 4:
                f82Var.getClass();
                cn.g3(new t72(f82Var, (byte) 7));
                return;
            case 5:
                cq6 cq6Var = f82Var.i0;
                f82Var.r0();
                if (f82Var.F0) {
                    f82Var.F0 = false;
                    return;
                }
                pc5 pc5Var = f82Var.b0;
                if (pc5Var != null && (location = f82Var.D0) != null) {
                    location.setLatitude(((hw5) pc5Var.d().b).a);
                    f82Var.D0.setLongitude(((hw5) f82Var.b0.d().b).b);
                }
                cq6Var.L(f82Var.D0);
                cq6Var.H();
                return;
            case 6:
                View view = f82Var.g0;
                if (view.getTag() == null) {
                    view.animate().alpha(0.0f).setDuration(180L).start();
                    return;
                }
                return;
            case 7:
                View view2 = f82Var.g0;
                view2.setTag(1);
                view2.animate().alpha(0.0f).setDuration(180L).start();
                f82Var.r0();
                return;
            case 8:
                f82Var.w0(0.0d, 0.0d);
                return;
            default:
                f82Var.o();
                f82Var.invalidate();
                return;
        }
    }
}
