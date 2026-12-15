package defpackage;

import android.content.Context;
import android.view.View;
public final class heb extends rcb {
    public final ieb P;

    public heb(ieb iebVar, Context context, rxb rxbVar) {
        super(rxbVar, context, false);
        this.P = iebVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        meb mebVar = this.P.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(mebVar.E1, 1073741824), View.MeasureSpec.makeMeasureSpec(mebVar.E1, 1073741824));
    }
}
