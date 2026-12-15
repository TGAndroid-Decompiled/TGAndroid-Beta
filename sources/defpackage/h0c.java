package defpackage;

import android.graphics.Point;
public final class h0c extends t3e {
    public final byte a;
    public final ov7 b;

    public h0c(ov7 ov7Var, byte b) {
        this.a = b;
        this.b = ov7Var;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 1:
                ((yuc) this.b).w.invalidate();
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
                Point point = bm.q;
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
                    ((y0c) this.b).z0.invalidate();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
