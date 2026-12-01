package defpackage;

import android.content.Context;
public final class mi4 extends rm4 {
    public final byte V;
    public final Object W;

    public mi4(byte b, Context context, Object obj) {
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
                return ((zi4) obj).s;
            default:
                return ((xi4) obj).d.s;
        }
    }
}
