package defpackage;

import android.content.Context;
public final class d22 extends i02 {
    public final b32 z0;

    public d22(b32 b32Var, cyb cybVar, Context context) {
        super(2131232720, cybVar, context, false);
        this.z0 = b32Var;
    }

    @Override
    public final boolean b() {
        return false;
    }

    @Override
    public final boolean c() {
        return !this.z0.d2;
    }

    @Override
    public final int getFillColor() {
        return gyb.u0(gyb.M5, this.z0.a);
    }
}
