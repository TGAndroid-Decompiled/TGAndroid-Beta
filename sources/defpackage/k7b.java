package defpackage;

import android.content.Context;
import android.view.View;
public final class k7b extends t5b {
    public final l7b P;

    public k7b(l7b l7bVar, Context context, wqb wqbVar) {
        super(wqbVar, context, false);
        this.P = l7bVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        p7b p7bVar = this.P.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(p7bVar.I1, 1073741824), View.MeasureSpec.makeMeasureSpec(p7bVar.I1, 1073741824));
    }
}
