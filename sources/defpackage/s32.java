package defpackage;

import android.content.Context;
import android.view.View;
public final class s32 extends h96 {
    public final yr0 r;

    public s32(yr0 yr0Var, Context context) {
        super(context);
        this.r = yr0Var;
    }

    @Override
    public final int k(int i, View view) {
        return io9.f(7.0f, ((u32) this.r.R).J.getPaddingTop(), super.k(i, view));
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
