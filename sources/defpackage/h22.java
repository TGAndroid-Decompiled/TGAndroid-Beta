package defpackage;

import android.content.Context;
public final class h22 extends l02 {
    public final f32 z0;

    public h22(f32 f32Var, iwb iwbVar, Context context) {
        super(2131232720, iwbVar, context, false);
        this.z0 = f32Var;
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
        return nwb.w0(nwb.S5, this.z0.a);
    }
}
