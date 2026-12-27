package defpackage;

import android.content.Context;
import android.view.View;
public final class o52 extends yh6 {
    public final p52 r;

    public o52(p52 p52Var, Context context) {
        super(context);
        this.r = p52Var;
    }

    @Override
    public final int k(int i, View view) {
        return de9.f(7.0f, ((r52) this.r.R).M.getPaddingTop(), super.k(i, view));
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
