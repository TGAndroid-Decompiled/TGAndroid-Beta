package defpackage;

import android.graphics.Point;
public final class sxb extends d1e {
    public final byte a;
    public final ut7 b;

    public sxb(ut7 ut7Var, byte b) {
        this.a = b;
        this.b = ut7Var;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 1:
                ((msc) this.b).w.invalidate();
                return;
            default:
                return;
        }
    }

    @Override
    public final void b(int i, int i2) {
        boolean z;
        switch (this.a) {
            case 0:
                Point point = ul.q;
                boolean z2 = false;
                if (point.x <= point.y) {
                    z = true;
                } else {
                    z = false;
                }
                if (i <= i2) {
                    z2 = true;
                }
                if (z == z2) {
                    ((jyb) this.b).z0.invalidate();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
