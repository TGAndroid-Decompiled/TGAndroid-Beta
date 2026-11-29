package defpackage;

import android.content.Context;
public final class rh4 extends xl4 {
    public final byte V;
    public final Object W;

    public rh4(byte b, Context context, Object obj) {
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
                return ((fi4) obj).s;
            default:
                return ((di4) obj).d.s;
        }
    }
}
