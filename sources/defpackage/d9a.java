package defpackage;

import android.content.Context;
import android.view.View;
public final class d9a extends View {
    public final byte a;
    public final f9a b;

    public d9a(f9a f9aVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = f9aVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        f9a f9aVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(f9aVar.d.e), 1073741824));
                return;
            default:
                j9a j9aVar = f9aVar.d;
                int i3 = j9aVar.y.J;
                if (i3 >= j9aVar.r.getPaddingTop() && !j9aVar.S) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                return;
        }
    }
}
