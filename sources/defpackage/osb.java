package defpackage;

import android.graphics.Point;
public final class osb extends hvd {
    public final byte a;
    public final ap7 b;

    public osb(ap7 ap7Var, byte b) {
        this.a = b;
        this.b = ap7Var;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 1:
                ((enc) this.b).w.invalidate();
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
                Point point = gl.q;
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
                    ((ftb) this.b).z0.invalidate();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
