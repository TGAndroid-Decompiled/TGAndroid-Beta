package defpackage;

import android.content.Context;
import android.view.View;
public final class p9b extends y7b {
    public final q9b P;

    public p9b(q9b q9bVar, Context context, atb atbVar) {
        super(atbVar, context, false);
        this.P = q9bVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        u9b u9bVar = this.P.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(u9bVar.E1, 1073741824), View.MeasureSpec.makeMeasureSpec(u9bVar.E1, 1073741824));
    }
}
