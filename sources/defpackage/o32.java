package defpackage;

import android.content.Context;
import android.view.View;
public final class o32 extends f76 {
    public final v22 r;

    public o32(v22 v22Var, Context context) {
        super(context);
        this.r = v22Var;
    }

    @Override
    public final int k(int i, View view) {
        return jl9.f(56.0f, ((z32) this.r.V).r.getPaddingTop() - hl.m, super.k(i, view));
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
