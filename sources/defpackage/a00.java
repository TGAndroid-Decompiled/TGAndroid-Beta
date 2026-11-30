package defpackage;

import android.content.Context;
public final class a00 implements jjb {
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
                return new vc3(context, new pb3());
            case 2:
                return new ad3(context);
            case 3:
                return new vc3(context, new pb3());
            case 4:
                return new xd3(context, new uef((byte) 13));
            default:
                return xa3.d(context);
        }
    }
}
