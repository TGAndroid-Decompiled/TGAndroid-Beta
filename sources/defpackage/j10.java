package defpackage;

import android.content.Context;
public final class j10 implements zrb {
    public final byte a;
    public final Context b;

    public j10(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override
    public final Object get() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                return q10.e(context);
            case 1:
                return new bf3(context, new td3());
            case 2:
                return new gf3(context);
            case 3:
                return new bf3(context, new td3());
            case 4:
                return new eg3(context, new qof((byte) 13));
            default:
                return bd3.d(context);
        }
    }
}
