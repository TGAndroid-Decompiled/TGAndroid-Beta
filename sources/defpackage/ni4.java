package defpackage;

import android.content.Context;
public final class ni4 extends sm4 {
    public final byte V;
    public final Object W;

    public ni4(byte b, Context context, Object obj) {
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
                return ((aj4) obj).s;
            default:
                return ((yi4) obj).d.s;
        }
    }
}
