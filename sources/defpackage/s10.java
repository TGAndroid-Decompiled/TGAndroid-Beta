package defpackage;

import android.content.Context;
public final class s10 implements nib {
    public final byte a;
    public final Context b;

    public s10(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override
    public final Object get() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                return f20.e(context);
            case 1:
                return new kd3(context, new fc3());
            case 2:
                return new qd3(context);
            case 3:
                return new kd3(context, new fc3());
            case 4:
                return new qe3(context);
            default:
                return fb3.d(context);
        }
    }
}
