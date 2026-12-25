package defpackage;

import android.graphics.Point;
public final class h9c extends vfe {
    public final byte a;
    public final r28 b;

    public h9c(r28 r28Var, byte b) {
        this.a = b;
        this.b = r28Var;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 1:
                ((h6d) this.b).w.invalidate();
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
                Point point = cn.q;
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
                    ((y9c) this.b).C0.invalidate();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
