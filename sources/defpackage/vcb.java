package defpackage;

import android.content.Context;
import android.view.View;
public final class vcb extends ebb {
    public final wcb P;

    public vcb(wcb wcbVar, Context context, ewb ewbVar) {
        super(ewbVar, context, false);
        this.P = wcbVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        adb adbVar = this.P.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(adbVar.E1, 1073741824), View.MeasureSpec.makeMeasureSpec(adbVar.E1, 1073741824));
    }
}
