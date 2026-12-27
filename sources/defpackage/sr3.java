package defpackage;

import android.content.Context;
public final class sr3 extends vl3 {
    public final byte e5;

    public sr3(zp3 zp3Var, Context context, boolean z, int i, krd krdVar) {
        super(zp3Var, context, z, i, krdVar);
        this.e5 = (byte) 2;
    }

    @Override
    public final boolean U() {
        byte b = this.e5;
        return false;
    }

    public sr3(byte b, Context context, boolean z) {
        super(context, z);
        this.e5 = b;
    }
}
