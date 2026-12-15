package defpackage;

import android.content.Context;
public final class mk4 extends ro4 {
    public final byte V;
    public final Object W;

    public mk4(byte b, Context context, Object obj) {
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
                return ((zk4) obj).s;
            default:
                return ((xk4) obj).d.s;
        }
    }
}
