package defpackage;

import android.content.Context;
public final class l8b extends ce9 {
    public int g3;
    public final l9b h3;

    public l8b(l9b l9bVar, Context context) {
        super(context, null);
        this.h3 = l9bVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        q8b q8bVar;
        super.onMeasure(i, i2);
        if (this.g3 != getMeasuredHeight() && (q8bVar = this.h3.X) != null) {
            q8bVar.f();
        }
        this.g3 = getMeasuredHeight();
    }
}
