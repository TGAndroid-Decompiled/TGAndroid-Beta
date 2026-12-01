package defpackage;

import android.content.Context;
public final class u5b extends tb9 {
    public int f3;
    public final v6b g3;

    public u5b(v6b v6bVar, Context context) {
        super(context, null);
        this.g3 = v6bVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        a6b a6bVar;
        super.onMeasure(i, i2);
        if (this.f3 != getMeasuredHeight() && (a6bVar = this.g3.X) != null) {
            a6bVar.f();
        }
        this.f3 = getMeasuredHeight();
    }
}
