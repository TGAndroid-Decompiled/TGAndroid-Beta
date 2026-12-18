package defpackage;

import android.content.Context;
public final class o10 implements sxb {
    public final byte a;
    public final Context b;

    public o10(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override
    public final Object get() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                return a20.e(context);
            case 1:
                return new zg3(context, new uf3());
            case 2:
                return new gh3(context);
            case 3:
                return new zg3(context, new uf3());
            case 4:
                return new fi3(context);
            default:
                return ve3.d(context);
        }
    }
}
