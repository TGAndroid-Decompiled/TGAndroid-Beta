package defpackage;

import android.content.Context;
import android.view.View;
public final class t52 extends ci6 {
    public final u52 r;

    public t52(u52 u52Var, Context context) {
        super(context);
        this.r = u52Var;
    }

    @Override
    public final int k(int i, View view) {
        return hd9.f(7.0f, ((w52) this.r.R).M.getPaddingTop(), super.k(i, view));
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
