package defpackage;

import android.content.Context;
public final class o20 implements vzb {
    public final byte a;
    public final Context b;

    public o20(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override
    public final Object get() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                return b30.e(context);
            case 1:
                return new di3(context, new yg3());
            case 2:
                return new ki3(context);
            case 3:
                return new di3(context, new yg3());
            case 4:
                return new kj3(context);
            default:
                return yf3.d(context);
        }
    }
}
