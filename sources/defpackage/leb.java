package defpackage;

import android.content.Context;
import android.view.View;
public final class leb extends vcb {
    public final meb P;

    public leb(meb mebVar, Context context, ayb aybVar) {
        super(aybVar, context, false);
        this.P = mebVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        qeb qebVar = this.P.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(qebVar.E1, 1073741824), View.MeasureSpec.makeMeasureSpec(qebVar.E1, 1073741824));
    }
}
