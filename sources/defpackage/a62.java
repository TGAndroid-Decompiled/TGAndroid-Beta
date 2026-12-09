package defpackage;

import android.location.Location;
import android.view.View;
public final class a62 implements Runnable {
    public final byte a;
    public final l62 b;

    public a62(l62 l62Var, byte b) {
        this.a = b;
        this.b = l62Var;
    }

    @Override
    public final void run() {
        Location location;
        byte b = this.a;
        l62 l62Var = this.b;
        switch (b) {
            case 0:
            case 3:
                l62Var.d0();
                return;
            case 1:
                l62Var.q0();
                return;
            case 2:
                double[] dArr = l62Var.d.z4;
                l62Var.v0(dArr[0], dArr[1]);
                return;
            case 4:
                l62Var.getClass();
                bm.f3(new a62(l62Var, (byte) 7));
                return;
            case 5:
                ri6 ri6Var = l62Var.f0;
                l62Var.r0();
                if (l62Var.C0) {
                    l62Var.C0 = false;
                    return;
                }
                a65 a65Var = l62Var.V;
                if (a65Var != null && (location = l62Var.A0) != null) {
                    location.setLatitude(((np5) a65Var.d().b).a);
                    l62Var.A0.setLongitude(((np5) l62Var.V.d().b).b);
                }
                ri6Var.L(l62Var.A0);
                ri6Var.H();
                return;
            case 6:
                View view = l62Var.d0;
                if (view.getTag() == null) {
                    view.animate().alpha(0.0f).setDuration(180L).start();
                    return;
                }
                return;
            case 7:
                View view2 = l62Var.d0;
                view2.setTag(1);
                view2.animate().alpha(0.0f).setDuration(180L).start();
                l62Var.r0();
                return;
            case 8:
                l62Var.v0(0.0d, 0.0d);
                return;
            default:
                l62Var.d.e.g();
                l62Var.invalidate();
                return;
        }
    }
}
