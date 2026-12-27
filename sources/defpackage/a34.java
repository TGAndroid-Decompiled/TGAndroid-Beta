package defpackage;

import android.content.Context;
public final class a34 extends zh6 {
    public final byte q;
    public final Object r;

    public a34(byte b, Context context, Object obj) {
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
                ((c34) obj).m3 = true;
                return;
            case 1:
                ((j94) obj).j0 = true;
                return;
            case 2:
            case 3:
            default:
                return;
            case 4:
                ((pja) obj).B1 = true;
                return;
        }
    }

    @Override
    public final void i() {
        byte b = this.q;
        Object obj = this.r;
        switch (b) {
            case 0:
                ((c34) obj).m3 = false;
                return;
            case 1:
                ((j94) obj).j0 = false;
                return;
            case 2:
                ((l74) obj).Q.j0 = false;
                return;
            case 3:
                ((eia) obj).R.B1 = false;
                return;
            case 4:
                ((pja) obj).B1 = false;
                return;
            default:
                ((eia) obj).R.B1 = false;
                return;
        }
    }
}
