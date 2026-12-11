package defpackage;

import android.content.Context;
public final class c9b extends ye9 {
    public int g3;
    public final cab h3;

    public c9b(cab cabVar, Context context) {
        super(context, null);
        this.h3 = cabVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        h9b h9bVar;
        super.onMeasure(i, i2);
        if (this.g3 != getMeasuredHeight() && (h9bVar = this.h3.X) != null) {
            h9bVar.f();
        }
        this.g3 = getMeasuredHeight();
    }
}
