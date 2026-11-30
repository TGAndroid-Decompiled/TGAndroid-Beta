package defpackage;

import android.content.Context;
import android.view.View;
public final class d7b extends m5b {
    public final e7b P;

    public d7b(e7b e7bVar, Context context, kqb kqbVar) {
        super(kqbVar, context, false);
        this.P = e7bVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        i7b i7bVar = this.P.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i7bVar.I1, 1073741824), View.MeasureSpec.makeMeasureSpec(i7bVar.I1, 1073741824));
    }
}
