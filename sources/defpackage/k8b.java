package defpackage;

import android.content.Context;
import android.view.View;
public final class k8b extends s6b {
    public final l8b P;

    public k8b(l8b l8bVar, Context context, trb trbVar) {
        super(trbVar, context, false);
        this.P = l8bVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        p8b p8bVar = this.P.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(p8bVar.I1, 1073741824), View.MeasureSpec.makeMeasureSpec(p8bVar.I1, 1073741824));
    }
}
