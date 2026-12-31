package defpackage;

import android.content.Context;
import android.view.View;
public final class t22 extends m86 {
    public final u22 r;

    public t22(u22 u22Var, Context context) {
        super(context);
        this.r = u22Var;
    }

    @Override
    public final int k(int i, View view) {
        int k = super.k(i, view);
        f32 f32Var = (f32) this.r.V;
        return dd8.e(8.0f, f32Var.O.getPaddingTop() - f32Var.d.W.c, k);
    }

    @Override
    public final int m(int i) {
        return super.m(i) << 1;
    }
}
