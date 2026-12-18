package defpackage;

import android.content.Context;
import android.view.View;
public final class gmb extends pkb {
    public final hmb S;

    public gmb(hmb hmbVar, Context context, f6c f6cVar) {
        super(f6cVar, context, false);
        this.S = hmbVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        lmb lmbVar = this.S.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(lmbVar.H1, 1073741824), View.MeasureSpec.makeMeasureSpec(lmbVar.H1, 1073741824));
    }
}
