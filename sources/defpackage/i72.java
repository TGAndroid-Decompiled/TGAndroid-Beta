package defpackage;

import android.content.Context;
import android.view.View;
public final class i72 extends f76 {
    public final v22 r;

    public i72(v22 v22Var, Context context) {
        super(context);
        this.r = v22Var;
    }

    @Override
    public final int k(int i, View view) {
        return jl9.f(8.0f, ((m72) this.r.V).s.getPaddingTop() - hl.m, super.k(i, view));
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
