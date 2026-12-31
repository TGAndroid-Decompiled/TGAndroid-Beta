package defpackage;

import android.content.Context;
public final class iy3 extends n86 {
    public final byte q;
    public final Object r;

    public iy3(byte b, Context context, Object obj) {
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
                ((ky3) obj).m3 = true;
                return;
            case 1:
                ((w34) obj).j0 = true;
                return;
            case 2:
            case 3:
            default:
                return;
            case 4:
                ((q5a) obj).B1 = true;
                return;
        }
    }

    @Override
    public final void i() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((ky3) obj).m3 = false;
                return;
            case 1:
                ((w34) obj).j0 = false;
                return;
            case 2:
                ((t14) obj).R.j0 = false;
                return;
            case 3:
                ((e4a) obj).R.B1 = false;
                return;
            case 4:
                ((q5a) obj).B1 = false;
                return;
            default:
                ((e4a) obj).R.B1 = false;
                return;
        }
    }
}
