package defpackage;

import android.content.Context;
import android.view.View;
public final class r32 extends yb6 {
    public final s32 r;

    public r32(s32 s32Var, Context context) {
        super(context);
        this.r = s32Var;
    }

    @Override
    public final int k(int i, View view) {
        return y69.f(7.0f, ((u32) this.r.R).M.getPaddingTop(), super.k(i, view));
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
