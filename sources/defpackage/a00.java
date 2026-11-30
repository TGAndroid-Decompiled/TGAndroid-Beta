package defpackage;

import android.content.Context;
public final class a00 implements cib {
    public final byte a;
    public final Context b;

    public a00(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override
    public final Object get() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                return i00.e(context);
            case 1:
                return new sc3(context, new mb3());
            case 2:
                return new xc3(context);
            case 3:
                return new sc3(context, new mb3());
            case 4:
                return new ud3(context, new cdf((byte) 13));
            default:
                return ua3.d(context);
        }
    }
}
