package defpackage;

import android.content.Context;
import android.view.View;
public final class o9b extends x7b {
    public final p9b P;

    public o9b(p9b p9bVar, Context context, ysb ysbVar) {
        super(ysbVar, context, false);
        this.P = p9bVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        t9b t9bVar = this.P.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(t9bVar.E1, 1073741824), View.MeasureSpec.makeMeasureSpec(t9bVar.E1, 1073741824));
    }
}
