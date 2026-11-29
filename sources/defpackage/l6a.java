package defpackage;

import android.content.Context;
import android.view.View;
public final class l6a extends View {
    public final byte a;
    public final n6a b;

    public l6a(n6a n6aVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = n6aVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        n6a n6aVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(n6aVar.d.e), 1073741824));
                return;
            default:
                r6a r6aVar = n6aVar.d;
                int i3 = r6aVar.y.J;
                if (i3 >= r6aVar.r.getPaddingTop() && !r6aVar.S) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                return;
        }
    }
}
