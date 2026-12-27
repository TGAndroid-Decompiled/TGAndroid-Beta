package defpackage;

import android.content.Context;
import android.view.View;
public final class vk9 extends oo9 {
    public final dl9 i3;

    public vk9(dl9 dl9Var, Context context, krd krdVar) {
        super(context, krdVar);
        this.i3 = dl9Var;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        dl9 dl9Var = this.i3;
        rg7 rg7Var = dl9Var.N;
        if (rg7Var != null) {
            rg7Var.measure(i, View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 0));
        }
        super.onMeasure(i, i2);
        dl9Var.f();
    }
}
