package defpackage;

import android.content.Context;
public final class f34 extends fi6 {
    public final byte q;
    public final Object r;

    public f34(byte b, Context context, Object obj) {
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
                ((h34) obj).m3 = true;
                return;
            case 1:
                ((p94) obj).j0 = true;
                return;
            case 2:
            case 3:
            default:
                return;
            case 4:
                ((xja) obj).B1 = true;
                return;
        }
    }

    @Override
    public final void i() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((h34) obj).m3 = false;
                return;
            case 1:
                ((p94) obj).j0 = false;
                return;
            case 2:
                ((r74) obj).Q.j0 = false;
                return;
            case 3:
                ((lia) obj).R.B1 = false;
                return;
            case 4:
                ((xja) obj).B1 = false;
                return;
            default:
                ((lia) obj).R.B1 = false;
                return;
        }
    }
}
