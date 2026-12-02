package defpackage;

import android.content.Context;
import android.view.View;
public final class iab extends r8b {
    public final jab P;

    public iab(jab jabVar, Context context, stb stbVar) {
        super(stbVar, context, false);
        this.P = jabVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        nab nabVar = this.P.r;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(nabVar.E1, 1073741824), View.MeasureSpec.makeMeasureSpec(nabVar.E1, 1073741824));
    }
}
