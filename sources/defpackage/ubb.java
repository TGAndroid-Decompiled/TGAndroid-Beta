package defpackage;

import android.content.Context;
import android.view.View;
public final class ubb extends eab {
    public final vbb P;

    public ubb(vbb vbbVar, Context context, hvb hvbVar) {
        super(hvbVar, context, false);
        this.P = vbbVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        zbb zbbVar = this.P.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(zbbVar.E1, 1073741824), View.MeasureSpec.makeMeasureSpec(zbbVar.E1, 1073741824));
    }
}
