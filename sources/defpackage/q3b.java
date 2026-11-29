package defpackage;

import android.content.Context;
public final class q3b extends u99 {
    public int f3;
    public final q4b g3;

    public q3b(q4b q4bVar, Context context) {
        super(context, null);
        this.g3 = q4bVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        v3b v3bVar;
        super.onMeasure(i, i2);
        if (this.f3 != getMeasuredHeight() && (v3bVar = this.g3.X) != null) {
            v3bVar.f();
        }
        this.f3 = getMeasuredHeight();
    }
}
