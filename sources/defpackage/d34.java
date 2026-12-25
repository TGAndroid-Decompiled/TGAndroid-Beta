package defpackage;

import android.content.Context;
public final class d34 extends di6 {
    public final byte q;
    public final Object r;

    public d34(byte b, Context context, Object obj) {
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
                ((f34) obj).m3 = true;
                return;
            case 1:
                ((n94) obj).j0 = true;
                return;
            case 2:
            case 3:
            default:
                return;
            case 4:
                ((xia) obj).B1 = true;
                return;
        }
    }

    @Override
    public final void i() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((f34) obj).m3 = false;
                return;
            case 1:
                ((n94) obj).j0 = false;
                return;
            case 2:
                ((p74) obj).Q.j0 = false;
                return;
            case 3:
                ((lha) obj).R.B1 = false;
                return;
            case 4:
                ((xia) obj).B1 = false;
                return;
            default:
                ((lha) obj).R.B1 = false;
                return;
        }
    }
}
