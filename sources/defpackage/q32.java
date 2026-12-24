package defpackage;

import android.content.Context;
import android.view.View;
public final class q32 extends dc6 {
    public final r32 r;

    public q32(r32 r32Var, Context context) {
        super(context);
        this.r = r32Var;
    }

    @Override
    public final int k(int i, View view) {
        return nu9.f(7.0f, ((t32) this.r.R).J.getPaddingTop(), super.k(i, view));
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
