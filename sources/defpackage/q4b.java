package defpackage;

import android.content.Context;
public final class q4b extends ra9 {
    public int f3;
    public final q5b g3;

    public q4b(q5b q5bVar, Context context) {
        super(context, null);
        this.g3 = q5bVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        v4b v4bVar;
        super.onMeasure(i, i2);
        if (this.f3 != getMeasuredHeight() && (v4bVar = this.g3.X) != null) {
            v4bVar.f();
        }
        this.f3 = getMeasuredHeight();
    }
}
