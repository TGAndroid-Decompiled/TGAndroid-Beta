package defpackage;

import android.content.Context;
public final class v5b extends ub9 {
    public int f3;
    public final w6b g3;

    public v5b(w6b w6bVar, Context context) {
        super(context, null);
        this.g3 = w6bVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        b6b b6bVar;
        super.onMeasure(i, i2);
        if (this.f3 != getMeasuredHeight() && (b6bVar = this.g3.X) != null) {
            b6bVar.f();
        }
        this.f3 = getMeasuredHeight();
    }
}
