package defpackage;

import android.content.Context;
public final class h9b extends hf9 {
    public int g3;
    public final hab h3;

    public h9b(hab habVar, Context context) {
        super(context, null);
        this.h3 = habVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        m9b m9bVar;
        super.onMeasure(i, i2);
        if (this.g3 != getMeasuredHeight() && (m9bVar = this.h3.X) != null) {
            m9bVar.f();
        }
        this.g3 = getMeasuredHeight();
    }
}
