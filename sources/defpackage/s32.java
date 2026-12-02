package defpackage;

import android.content.Context;
import android.view.View;
public final class s32 extends w86 {
    public final xr0 r;

    public s32(xr0 xr0Var, Context context) {
        super(context);
        this.r = xr0Var;
    }

    @Override
    public final int k(int i, View view) {
        return dn9.f(7.0f, ((u32) this.r.R).J.getPaddingTop(), super.k(i, view));
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
