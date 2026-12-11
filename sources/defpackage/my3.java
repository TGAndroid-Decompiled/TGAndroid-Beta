package defpackage;

import android.content.Context;
public final class my3 extends ra6 {
    public final byte q;
    public final Object r;

    public my3(byte b, Context context, Object obj) {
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
                ((py3) obj).k3 = true;
                return;
            case 1:
                ((y44) obj).g0 = true;
                return;
            case 2:
            case 3:
            default:
                return;
            case 4:
                ((e9a) obj).y1 = true;
                return;
        }
    }

    @Override
    public final void i() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((py3) obj).k3 = false;
                return;
            case 1:
                ((y44) obj).g0 = false;
                return;
            case 2:
                ((z24) obj).Q.g0 = false;
                return;
            case 3:
                ((s7a) obj).R.y1 = false;
                return;
            case 4:
                ((e9a) obj).y1 = false;
                return;
            default:
                ((s7a) obj).R.y1 = false;
                return;
        }
    }
}
