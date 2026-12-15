package defpackage;

import android.content.Context;
public final class dz3 extends qb6 {
    public final byte q;
    public final Object r;

    public dz3(byte b, Context context, Object obj) {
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
                ((gz3) obj).k3 = true;
                return;
            case 1:
                ((p54) obj).g0 = true;
                return;
            case 2:
            case 3:
            default:
                return;
            case 4:
                ((naa) obj).y1 = true;
                return;
        }
    }

    @Override
    public final void i() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((gz3) obj).k3 = false;
                return;
            case 1:
                ((p54) obj).g0 = false;
                return;
            case 2:
                ((q34) obj).Q.g0 = false;
                return;
            case 3:
                ((a9a) obj).R.y1 = false;
                return;
            case 4:
                ((naa) obj).y1 = false;
                return;
            default:
                ((a9a) obj).R.y1 = false;
                return;
        }
    }
}
