package defpackage;

import android.content.Context;
public final class mw3 extends g76 {
    public final byte q;
    public final Object r;

    public mw3(byte b, Context context, Object obj) {
        super(context, 2);
        this.q = b;
        this.r = obj;
    }

    @Override
    public final void e() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((pw3) obj).j3 = true;
                return;
            case 1:
                ((a34) obj).g0 = true;
                return;
            case 2:
            case 3:
            default:
                return;
            case 4:
                ((f5a) obj).y1 = true;
                return;
        }
    }

    @Override
    public final void i() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((pw3) obj).j3 = false;
                return;
            case 1:
                ((a34) obj).g0 = false;
                return;
            case 2:
                ((b14) obj).Q.g0 = false;
                return;
            case 3:
                ((t3a) obj).R.y1 = false;
                return;
            case 4:
                ((f5a) obj).y1 = false;
                return;
            default:
                ((t3a) obj).R.y1 = false;
                return;
        }
    }
}
