package defpackage;

import android.content.Context;
public final class a10 implements mib {
    public final byte a;
    public final Context b;

    public a10(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override
    public final Object get() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                return i10.e(context);
            case 1:
                return new rd3(context, new lc3());
            case 2:
                return new wd3(context);
            case 3:
                return new rd3(context, new lc3());
            case 4:
                return new ue3(context, new odf((byte) 13));
            default:
                return tb3.d(context);
        }
    }
}
