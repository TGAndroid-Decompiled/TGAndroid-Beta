package defpackage;

import android.location.Location;
import android.view.View;
public final class e52 implements Runnable {
    public final byte a;
    public final p52 b;

    public e52(p52 p52Var, byte b) {
        this.a = b;
        this.b = p52Var;
    }

    @Override
    public final void run() {
        Location location;
        byte b = this.a;
        p52 p52Var = this.b;
        switch (b) {
            case 0:
            case 3:
                p52Var.d0();
                return;
            case 1:
                p52Var.q0();
                return;
            case 2:
                double[] dArr = p52Var.d.z4;
                p52Var.v0(dArr[0], dArr[1]);
                return;
            case 4:
                p52Var.getClass();
                gl.d3(new e52(p52Var, (byte) 7));
                return;
            case 5:
                cg6 cg6Var = p52Var.f0;
                p52Var.r0();
                if (p52Var.C0) {
                    p52Var.C0 = false;
                    return;
                }
                n35 n35Var = p52Var.V;
                if (n35Var != null && (location = p52Var.A0) != null) {
                    location.setLatitude(((bn5) n35Var.d().b).a);
                    p52Var.A0.setLongitude(((bn5) p52Var.V.d().b).b);
                }
                cg6Var.L(p52Var.A0);
                cg6Var.H();
                return;
            case 6:
                View view = p52Var.d0;
                if (view.getTag() == null) {
                    view.animate().alpha(0.0f).setDuration(180L).start();
                    return;
                }
                return;
            case 7:
                View view2 = p52Var.d0;
                view2.setTag(1);
                view2.animate().alpha(0.0f).setDuration(180L).start();
                p52Var.r0();
                return;
            case 8:
                p52Var.v0(0.0d, 0.0d);
                return;
            default:
                p52Var.d.e.g();
                p52Var.invalidate();
                return;
        }
    }
}
