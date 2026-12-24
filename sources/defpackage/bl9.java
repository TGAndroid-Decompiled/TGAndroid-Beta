package defpackage;

import android.content.Context;
import android.view.View;
public final class bl9 extends uo9 {
    public final jl9 i3;

    public bl9(jl9 jl9Var, Context context, h8c h8cVar) {
        super(context, h8cVar);
        this.i3 = jl9Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        jl9 jl9Var = this.i3;
        bh7 bh7Var = jl9Var.N;
        if (bh7Var != null) {
            bh7Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        jl9Var.f();
    }
}
