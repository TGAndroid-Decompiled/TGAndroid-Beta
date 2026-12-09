package defpackage;

import android.content.Context;
public final class j10 implements znb {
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
                return r10.e(context);
            case 1:
                return new te3(context, new nd3());
            case 2:
                return new ye3(context);
            case 3:
                return new te3(context, new nd3());
            case 4:
                return new vf3(context, new kjf((byte) 13));
            default:
                return uc3.d(context);
        }
    }
}
