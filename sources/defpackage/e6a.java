package defpackage;

import android.content.Context;
import android.view.View;
public final class e6a extends View {
    public final byte a;
    public final g6a b;

    public e6a(g6a g6aVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = g6aVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        g6a g6aVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(g6aVar.d.e), 1073741824));
                return;
            default:
                k6a k6aVar = g6aVar.d;
                int i3 = k6aVar.y.J;
                if (i3 >= k6aVar.r.getPaddingTop() && !k6aVar.S) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                return;
        }
    }
}
