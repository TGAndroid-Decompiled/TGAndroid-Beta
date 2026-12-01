package defpackage;

import android.content.Context;
import android.view.View;
public final class f32 extends b86 {
    public final lr0 r;

    public f32(lr0 lr0Var, Context context) {
        super(context);
        this.r = lr0Var;
    }

    @Override
    public final int k(int i, View view) {
        return jm9.f(7.0f, ((h32) this.r.R).J.getPaddingTop(), super.k(i, view));
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
