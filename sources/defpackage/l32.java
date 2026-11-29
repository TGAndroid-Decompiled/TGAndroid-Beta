package defpackage;

import android.content.Context;
import android.view.View;
public final class l32 extends w66 {
    public final as0 r;

    public l32(as0 as0Var, Context context) {
        super(context);
        this.r = as0Var;
    }

    @Override
    public final int k(int i, View view) {
        return mk9.f(7.0f, ((n32) this.r.R).n.getPaddingTop(), super.k(i, view));
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
