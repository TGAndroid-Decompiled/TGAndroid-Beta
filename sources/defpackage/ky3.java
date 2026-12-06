package defpackage;

import android.content.Context;
public final class ky3 extends n96 {
    public final byte q;
    public final Object r;

    public ky3(byte b, Context context, Object obj) {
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
                ((ny3) obj).k3 = true;
                return;
            case 1:
                ((w44) obj).g0 = true;
                return;
            case 2:
            case 3:
            default:
                return;
            case 4:
                ((r8a) obj).y1 = true;
                return;
        }
    }

    @Override
    public final void i() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((ny3) obj).k3 = false;
                return;
            case 1:
                ((w44) obj).g0 = false;
                return;
            case 2:
                ((x24) obj).Q.g0 = false;
                return;
            case 3:
                ((f7a) obj).R.y1 = false;
                return;
            case 4:
                ((r8a) obj).y1 = false;
                return;
            default:
                ((f7a) obj).R.y1 = false;
                return;
        }
    }
}
