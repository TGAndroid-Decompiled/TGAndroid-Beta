package defpackage;

import android.content.Context;
public final class oh4 extends ul4 {
    public final byte V;
    public final Object W;

    public oh4(byte b, Context context, Object obj) {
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
                return ((ci4) obj).s;
            default:
                return ((ai4) obj).d.s;
        }
    }
}
