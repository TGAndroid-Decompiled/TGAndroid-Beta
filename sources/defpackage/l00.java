package defpackage;

import android.content.Context;
public final class l00 implements okb {
    public final byte a;
    public final Context b;

    public l00(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override
    public final Object get() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                return t00.e(context);
            case 1:
                return new pd3(context, new jc3());
            case 2:
                return new ud3(context);
            case 3:
                return new pd3(context, new jc3());
            case 4:
                return new se3(context, new wff((byte) 13));
            default:
                return rb3.d(context);
        }
    }
}
