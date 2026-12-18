package defpackage;

import android.content.Context;
import android.view.View;
public final class oka extends View {
    public final byte a;
    public final qka b;

    public oka(qka qkaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = qkaVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        qka qkaVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(qkaVar.d.e), 1073741824));
                return;
            default:
                uka ukaVar = qkaVar.d;
                int i3 = ukaVar.y.J;
                if (i3 >= ukaVar.r.getPaddingTop() && !ukaVar.V) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                return;
        }
    }
}
