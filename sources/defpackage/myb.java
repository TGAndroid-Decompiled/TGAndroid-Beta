package defpackage;

import android.graphics.Point;
public final class myb extends w1e {
    public final byte a;
    public final zu7 b;

    public myb(zu7 zu7Var, byte b) {
        this.a = b;
        this.b = zu7Var;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 1:
                ((etc) this.b).w.invalidate();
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
                    ((dzb) this.b).z0.invalidate();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
