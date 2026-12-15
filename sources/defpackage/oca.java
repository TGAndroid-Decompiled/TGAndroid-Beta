package defpackage;

import android.content.Context;
import android.view.View;
public final class oca extends View {
    public final byte a;
    public final qca b;

    public oca(qca qcaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = qcaVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        qca qcaVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(qcaVar.d.e), 1073741824));
                return;
            default:
                uca ucaVar = qcaVar.d;
                int i3 = ucaVar.y.J;
                if (i3 >= ucaVar.r.getPaddingTop() && !ucaVar.S) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                return;
        }
    }
}
