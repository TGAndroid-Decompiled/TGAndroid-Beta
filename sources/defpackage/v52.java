package defpackage;

import android.content.Context;
import android.view.View;
public final class v52 extends ei6 {
    public final w52 r;

    public v52(w52 w52Var, Context context) {
        super(context);
        this.r = w52Var;
    }

    @Override
    public final int k(int i, View view) {
        return dg9.f(7.0f, ((y52) this.r.R).M.getPaddingTop(), super.k(i, view));
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
