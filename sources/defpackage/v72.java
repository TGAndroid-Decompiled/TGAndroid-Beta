package defpackage;

import android.location.Location;
import android.view.View;
public final class v72 implements Runnable {
    public final byte a;
    public final h82 b;

    public v72(h82 h82Var, byte b) {
        this.a = b;
        this.b = h82Var;
    }

    @Override
    public final void run() {
        Location location;
        byte b = this.a;
        h82 h82Var = this.b;
        switch (b) {
            case 0:
            case 3:
                h82Var.d0();
                return;
            case 1:
                h82Var.q0();
                return;
            case 2:
                double[] dArr = h82Var.d.C4;
                h82Var.w0(dArr[0], dArr[1]);
                return;
            case 4:
                h82Var.getClass();
                cn.g3(new v72(h82Var, (byte) 7));
                return;
            case 5:
                fq6 fq6Var = h82Var.i0;
                h82Var.r0();
                if (h82Var.F0) {
                    h82Var.F0 = false;
                    return;
                }
                sc5 sc5Var = h82Var.b0;
                if (sc5Var != null && (location = h82Var.D0) != null) {
                    location.setLatitude(((lw5) sc5Var.d().b).a);
                    h82Var.D0.setLongitude(((lw5) h82Var.b0.d().b).b);
                }
                fq6Var.L(h82Var.D0);
                fq6Var.H();
                return;
            case 6:
                View view = h82Var.g0;
                if (view.getTag() == null) {
                    view.animate().alpha(0.0f).setDuration(180L).start();
                    return;
                }
                return;
            case 7:
                View view2 = h82Var.g0;
                view2.setTag(1);
                view2.animate().alpha(0.0f).setDuration(180L).start();
                h82Var.r0();
                return;
            case 8:
                h82Var.w0(0.0d, 0.0d);
                return;
            default:
                h82Var.o();
                h82Var.invalidate();
                return;
        }
    }
}
