package defpackage;

import android.graphics.Point;
public final class t2c extends z6e {
    public final byte a;
    public final tw7 b;

    public t2c(tw7 tw7Var, byte b) {
        this.a = b;
        this.b = tw7Var;
    }

    @Override
    public final void a() {
        switch (this.a) {
            case 1:
                ((hyc) this.b).w.invalidate();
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
                    ((k3c) this.b).z0.invalidate();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
