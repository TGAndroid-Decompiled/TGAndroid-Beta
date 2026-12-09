package defpackage;

import android.content.Context;
import android.view.View;
public final class b42 extends sa6 {
    public final is0 r;

    public b42(is0 is0Var, Context context) {
        super(context);
        this.r = is0Var;
    }

    @Override
    public final int k(int i, View view) {
        return op9.f(7.0f, ((d42) this.r.R).J.getPaddingTop(), super.k(i, view));
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
