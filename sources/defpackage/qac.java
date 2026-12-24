package defpackage;

import android.graphics.Point;
public final class qac extends dhe {
    public final byte a;
    public final f38 b;

    public qac(f38 f38Var, byte b) {
        this.a = b;
        this.b = f38Var;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 1:
                ((r7d) this.b).w.invalidate();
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
                    ((hbc) this.b).C0.invalidate();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
