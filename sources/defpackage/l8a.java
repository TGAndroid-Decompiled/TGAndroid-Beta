package defpackage;

import android.content.Context;
import android.view.View;
public final class l8a extends View {
    public final byte a;
    public final n8a b;

    public l8a(n8a n8aVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = n8aVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        n8a n8aVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(n8aVar.d.e), 1073741824));
                return;
            default:
                r8a r8aVar = n8aVar.d;
                int i3 = r8aVar.y.J;
                if (i3 >= r8aVar.r.getPaddingTop() && !r8aVar.S) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                return;
        }
    }
}
