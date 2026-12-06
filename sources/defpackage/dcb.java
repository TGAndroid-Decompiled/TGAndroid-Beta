package defpackage;

import android.content.Context;
import android.view.View;
public final class dcb extends nab {
    public final ecb P;

    public dcb(ecb ecbVar, Context context, nvb nvbVar) {
        super(nvbVar, context, false);
        this.P = ecbVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        icb icbVar = this.P.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(icbVar.E1, 1073741824), View.MeasureSpec.makeMeasureSpec(icbVar.E1, 1073741824));
    }
}
