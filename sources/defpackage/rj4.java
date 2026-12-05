package defpackage;

import android.content.Context;
public final class rj4 extends vn4 {
    public final byte V;
    public final Object W;

    public rj4(byte b, Context context, Object obj) {
        super(context, null);
        this.V = b;
        this.W = obj;
    }

    @Override
    public final int getColumnsCount() {
        byte b = this.V;
        Object obj = this.W;
        switch (b) {
            case 0:
                return ((ek4) obj).s;
            default:
                return ((ck4) obj).d.s;
        }
    }
}
