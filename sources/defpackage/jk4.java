package defpackage;

import android.content.Context;
public final class jk4 extends oo4 {
    public final byte V;
    public final Object W;

    public jk4(byte b, Context context, Object obj) {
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
                return ((wk4) obj).s;
            default:
                return ((uk4) obj).d.s;
        }
    }
}
