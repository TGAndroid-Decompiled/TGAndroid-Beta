package defpackage;

import android.graphics.Point;
public final class o8c extends nee {
    public final byte a;
    public final r18 b;

    public o8c(r18 r18Var, byte b) {
        this.a = b;
        this.b = r18Var;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 1:
                ((i5d) this.b).w.invalidate();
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
                Point point = cm.q;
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
                    ((f9c) this.b).C0.invalidate();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
