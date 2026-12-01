package defpackage;

import android.content.Context;
import android.view.View;
public final class p8a extends View {
    public final byte a;
    public final r8a b;

    public p8a(r8a r8aVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = r8aVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        r8a r8aVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(r8aVar.d.e), 1073741824));
                return;
            default:
                v8a v8aVar = r8aVar.d;
                int i3 = v8aVar.y.J;
                if (i3 >= v8aVar.r.getPaddingTop() && !v8aVar.S) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                return;
        }
    }
}
