package defpackage;

import android.content.Context;
public final class c8b extends td9 {
    public int f3;
    public final c9b g3;

    public c8b(c9b c9bVar, Context context) {
        super(context, null);
        this.g3 = c9bVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        h8b h8bVar;
        super.onMeasure(i, i2);
        if (this.f3 != getMeasuredHeight() && (h8bVar = this.g3.X) != null) {
            h8bVar.f();
        }
        this.f3 = getMeasuredHeight();
    }
}
