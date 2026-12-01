package defpackage;

import android.content.Context;
public final class r5b extends qb9 {
    public int f3;
    public final s6b g3;

    public r5b(s6b s6bVar, Context context) {
        super(context, null);
        this.g3 = s6bVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        x5b x5bVar;
        super.onMeasure(i, i2);
        if (this.f3 != getMeasuredHeight() && (x5bVar = this.g3.X) != null) {
            x5bVar.f();
        }
        this.f3 = getMeasuredHeight();
    }
}
