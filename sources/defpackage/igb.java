package defpackage;

import android.content.Context;
import android.view.View;
public final class igb extends reb {
    public final jgb P;

    public igb(jgb jgbVar, Context context, k0c k0cVar) {
        super(k0cVar, context, false);
        this.P = jgbVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ngb ngbVar = this.P.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(ngbVar.E1, 1073741824), View.MeasureSpec.makeMeasureSpec(ngbVar.E1, 1073741824));
    }
}
