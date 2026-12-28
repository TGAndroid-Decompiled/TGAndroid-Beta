package defpackage;

import android.content.Context;
public final class il4 extends kp4 {
    public final byte b0;
    public final Object c0;

    public il4(byte b, Context context, Object obj) {
        super(context, null);
        this.b0 = b;
        this.c0 = obj;
    }

    @Override
    public final int getColumnsCount() {
        byte b = this.b0;
        Object obj = this.c0;
        switch (b) {
            case 0:
                return ((ul4) obj).s;
            default:
                return ((sl4) obj).d.s;
        }
    }
}
