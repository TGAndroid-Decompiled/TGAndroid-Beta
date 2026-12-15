package defpackage;

import android.content.Context;
public final class lk4 extends qo4 {
    public final byte V;
    public final Object W;

    public lk4(byte b, Context context, Object obj) {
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
                return ((yk4) obj).s;
            default:
                return ((wk4) obj).d.s;
        }
    }
}
