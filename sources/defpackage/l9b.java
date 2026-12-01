package defpackage;

import android.content.Context;
import android.view.View;
public final class l9b extends u7b {
    public final m9b P;

    public l9b(m9b m9bVar, Context context, vsb vsbVar) {
        super(vsbVar, context, false);
        this.P = m9bVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        q9b q9bVar = this.P.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(q9bVar.E1, 1073741824), View.MeasureSpec.makeMeasureSpec(q9bVar.E1, 1073741824));
    }
}
