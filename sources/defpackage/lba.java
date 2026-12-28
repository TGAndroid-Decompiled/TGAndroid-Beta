package defpackage;

import android.content.Context;
import android.view.View;
public final class lba extends kf9 implements jeb {
    public final cca i3;
    public final cca j3;

    public lba(cca ccaVar, Context context, x73 x73Var) {
        super(context, x73Var);
        this.j3 = ccaVar;
        this.i3 = ccaVar;
    }

    @Override
    public final void b(int[] iArr) {
        iArr[0] = nm.M(this.i3.e);
        iArr[1] = getMeasuredHeight();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        this.j3.n = View.MeasureSpec.getSize(i2);
        super.onMeasure(i, i2);
    }
}
