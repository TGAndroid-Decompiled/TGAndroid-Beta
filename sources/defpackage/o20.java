package defpackage;

import android.content.Context;
public final class o20 implements oyb {
    public final byte a;
    public final Context b;

    public o20(Context context, byte b) {
        this.a = b;
        this.b = context;
    }

    @Override
    public final Object get() {
        byte b = this.a;
        Context context = this.b;
        switch (b) {
            case 0:
                return b30.e(context);
            case 1:
                return new bi3(context, new wg3());
            case 2:
                return new ii3(context);
            case 3:
                return new bi3(context, new wg3());
            case 4:
                return new ij3(context);
            default:
                return wf3.d(context);
        }
    }
}
