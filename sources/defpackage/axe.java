package defpackage;

import android.graphics.Point;
public final class axe extends p2h {
    public final byte a;
    public final ss7 b;

    public axe(ss7 ss7Var, byte b) {
        this.a = b;
        this.b = ss7Var;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 1:
                ((mtf) this.b).w.invalidate();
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
                Point point = pm.q;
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
                    ((kxe) this.b).C0.invalidate();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
