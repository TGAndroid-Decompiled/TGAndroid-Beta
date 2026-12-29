package defpackage;

import android.content.Context;
public final class pca extends yca {
    public final qca O;

    public pca(qca qcaVar, Context context, ule uleVar) {
        super(context, uleVar);
        this.O = qcaVar;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int measuredHeight = getMeasuredHeight();
        qca qcaVar = this.O;
        qcaVar.j2 = nm.M(78.0f) + measuredHeight;
        qcaVar.i2.G();
    }
}
