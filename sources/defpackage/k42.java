package defpackage;

import android.content.Context;
import android.view.View;
public final class k42 extends w66 {
    public final r32 r;

    public k42(r32 r32Var, Context context) {
        super(context);
        this.r = r32Var;
    }

    @Override
    public final int k(int i, View view) {
        return mk9.f(56.0f, ((v42) this.r.V).r.getPaddingTop() - hm.m, super.k(i, view));
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
