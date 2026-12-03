package defpackage;

import android.content.Context;
public final class o6b extends mc9 {
    public int f3;
    public final p7b g3;

    public o6b(p7b p7bVar, Context context) {
        super(context, null);
        this.g3 = p7bVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        u6b u6bVar;
        super.onMeasure(i, i2);
        if (this.f3 != getMeasuredHeight() && (u6bVar = this.g3.X) != null) {
            u6bVar.f();
        }
        this.f3 = getMeasuredHeight();
    }
}
