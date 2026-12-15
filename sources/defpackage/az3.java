package defpackage;

import android.content.Context;
public final class az3 extends nb6 {
    public final byte q;
    public final Object r;

    public az3(byte b, Context context, Object obj) {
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
                ((dz3) obj).k3 = true;
                return;
            case 1:
                ((m54) obj).g0 = true;
                return;
            case 2:
            case 3:
            default:
                return;
            case 4:
                ((jaa) obj).y1 = true;
                return;
        }
    }

    @Override
    public final void i() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((dz3) obj).k3 = false;
                return;
            case 1:
                ((m54) obj).g0 = false;
                return;
            case 2:
                ((n34) obj).Q.g0 = false;
                return;
            case 3:
                ((w8a) obj).R.y1 = false;
                return;
            case 4:
                ((jaa) obj).y1 = false;
                return;
            default:
                ((w8a) obj).R.y1 = false;
                return;
        }
    }
}
