package defpackage;

import android.content.Context;
public final class hj4 extends ln4 {
    public final byte V;
    public final Object W;

    public hj4(byte b, Context context, Object obj) {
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
                return ((uj4) obj).s;
            default:
                return ((sj4) obj).d.s;
        }
    }
}
