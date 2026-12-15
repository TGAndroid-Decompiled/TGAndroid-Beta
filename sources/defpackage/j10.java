package defpackage;

import android.content.Context;
public final class j10 implements gpb {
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
                return new ff3(context, new zd3());
            case 2:
                return new kf3(context);
            case 3:
                return new ff3(context, new zd3());
            case 4:
                return new hg3(context, new ukf((byte) 13));
            default:
                return gd3.d(context);
        }
    }
}
