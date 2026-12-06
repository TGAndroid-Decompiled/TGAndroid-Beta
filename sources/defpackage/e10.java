package defpackage;

import android.content.Context;
public final class e10 implements dnb {
    public final byte a;
    public final Context b;

    public e10(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override
    public final Object get() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                return m10.e(context);
            case 1:
                return new oe3(context, new id3());
            case 2:
                return new te3(context);
            case 3:
                return new oe3(context, new id3());
            case 4:
                return new rf3(context, new rif((byte) 13));
            default:
                return pc3.d(context);
        }
    }
}
