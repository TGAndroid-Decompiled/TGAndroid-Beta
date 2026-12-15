package defpackage;

import android.content.Context;
import android.view.View;
public final class keb extends ucb {
    public final leb P;

    public keb(leb lebVar, Context context, yxb yxbVar) {
        super(yxbVar, context, false);
        this.P = lebVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        peb pebVar = this.P.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(pebVar.E1, 1073741824), View.MeasureSpec.makeMeasureSpec(pebVar.E1, 1073741824));
    }
}
