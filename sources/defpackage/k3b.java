package defpackage;

import android.content.Context;
public final class k3b extends l99 {
    public int f3;
    public final k4b g3;

    public k3b(k4b k4bVar, Context context) {
        super(context, null);
        this.g3 = k4bVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        p3b p3bVar;
        super.onMeasure(i, i2);
        if (this.f3 != getMeasuredHeight() && (p3bVar = this.g3.X) != null) {
            p3bVar.f();
        }
        this.f3 = getMeasuredHeight();
    }
}
