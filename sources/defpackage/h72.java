package defpackage;

import android.content.Context;
import android.view.View;
public final class h72 extends b66 {
    public final v22 r;

    public h72(v22 v22Var, Context context) {
        super(context);
        this.r = v22Var;
    }

    @Override
    public final int k(int i, View view) {
        return ck9.f(8.0f, ((l72) this.r.V).s.getPaddingTop() - gl.m, super.k(i, view));
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
