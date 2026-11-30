package defpackage;

import android.content.Context;
import android.view.View;
public final class u22 extends b66 {
    public final v22 r;

    public u22(v22 v22Var, Context context) {
        super(context);
        this.r = v22Var;
    }

    @Override
    public final int k(int i, View view) {
        return ck9.f(8.0f, ((g32) this.r.V).s.getPaddingTop() - gl.m, super.k(i, view));
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
