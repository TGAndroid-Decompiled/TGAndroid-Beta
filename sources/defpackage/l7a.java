package defpackage;

import android.content.Context;
import android.view.View;
public final class l7a extends View {
    public final byte a;
    public final n7a b;

    public l7a(n7a n7aVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = n7aVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        n7a n7aVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(n7aVar.d.e), 1073741824));
                return;
            default:
                r7a r7aVar = n7aVar.d;
                int i3 = r7aVar.y.J;
                if (i3 >= r7aVar.r.getPaddingTop() && !r7aVar.S) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                return;
        }
    }
}
