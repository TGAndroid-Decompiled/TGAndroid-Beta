package defpackage;

import android.graphics.Point;
public final class std extends k0g {
    public final byte a;
    public final a38 b;

    public std(a38 a38Var, byte b) {
        this.a = b;
        this.b = a38Var;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 1:
                ((yqe) this.b).w.invalidate();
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
                Point point = an.q;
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
                    ((jud) this.b).C0.invalidate();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
