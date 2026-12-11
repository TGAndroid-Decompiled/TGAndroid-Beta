package defpackage;

import android.content.Context;
public final class i10 implements vnb {
    public final byte a;
    public final Context b;

    public i10(Context context, byte b) {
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
                return new re3(context, new ld3());
            case 2:
                return new we3(context);
            case 3:
                return new re3(context, new ld3());
            case 4:
                return new uf3(context, new cjf((byte) 13));
            default:
                return sc3.d(context);
        }
    }
}
