package defpackage;

import android.content.Context;
import android.view.View;
public final class hab extends q8b {
    public final iab P;

    public hab(iab iabVar, Context context, rtb rtbVar) {
        super(rtbVar, context, false);
        this.P = iabVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        mab mabVar = this.P.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(mabVar.E1, 1073741824), View.MeasureSpec.makeMeasureSpec(mabVar.E1, 1073741824));
    }
}
