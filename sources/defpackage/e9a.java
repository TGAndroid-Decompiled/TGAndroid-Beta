package defpackage;

import android.content.Context;
import android.view.View;
public final class e9a extends View {
    public final byte a;
    public final g9a b;

    public e9a(g9a g9aVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = g9aVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        g9a g9aVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(g9aVar.d.e), 1073741824));
                return;
            default:
                k9a k9aVar = g9aVar.d;
                int i3 = k9aVar.y.J;
                if (i3 >= k9aVar.r.getPaddingTop() && !k9aVar.S) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                return;
        }
    }
}
