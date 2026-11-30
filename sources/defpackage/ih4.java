package defpackage;

import android.content.Context;
public final class ih4 extends pl4 {
    public final byte V;
    public final Object W;

    public ih4(byte b, Context context, Object obj) {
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
                return ((vh4) obj).s;
            default:
                return ((th4) obj).d.s;
        }
    }
}
