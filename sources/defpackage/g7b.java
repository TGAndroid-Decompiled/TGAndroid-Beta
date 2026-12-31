package defpackage;

import android.content.Context;
import android.view.View;
public final class g7b extends p5b {
    public final h7b S;

    public g7b(h7b h7bVar, Context context, wue wueVar) {
        super(wueVar, context, false);
        this.S = h7bVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        l7b l7bVar = this.S.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(l7bVar.H1, 1073741824), View.MeasureSpec.makeMeasureSpec(l7bVar.H1, 1073741824));
    }
}
