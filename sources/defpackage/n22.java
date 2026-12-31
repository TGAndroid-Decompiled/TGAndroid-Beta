package defpackage;

import android.content.Context;
import android.view.View;
public final class n22 extends m86 {
    public final o22 r;

    public n22(o22 o22Var, Context context) {
        super(context);
        this.r = o22Var;
    }

    @Override
    public final int k(int i, View view) {
        return dd8.e(7.0f, ((q22) this.r.R).M.getPaddingTop(), super.k(i, view));
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
