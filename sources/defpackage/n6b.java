package defpackage;

import android.content.Context;
public final class n6b extends lc9 {
    public int f3;
    public final o7b g3;

    public n6b(o7b o7bVar, Context context) {
        super(context, null);
        this.g3 = o7bVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        t6b t6bVar;
        super.onMeasure(i, i2);
        if (this.f3 != getMeasuredHeight() && (t6bVar = this.g3.X) != null) {
            t6bVar.f();
        }
        this.f3 = getMeasuredHeight();
    }
}
