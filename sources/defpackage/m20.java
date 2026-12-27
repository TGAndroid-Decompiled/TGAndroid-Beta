package defpackage;

import android.content.Context;
public final class m20 implements ozb {
    public final byte a;
    public final Context b;

    public m20(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override
    public final Object get() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                return z20.e(context);
            case 1:
                return new vh3(context, new qg3());
            case 2:
                return new bi3(context);
            case 3:
                return new vh3(context, new qg3());
            case 4:
                return new bj3(context);
            default:
                return qf3.d(context);
        }
    }
}
