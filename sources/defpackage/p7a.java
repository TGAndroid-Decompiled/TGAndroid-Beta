package defpackage;

import android.content.Context;
import android.view.View;
public final class p7a extends View {
    public final byte a;
    public final st b;

    public p7a(st stVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = stVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        st stVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(((u7a) stVar.e).e), 1073741824));
                return;
            default:
                u7a u7aVar = (u7a) stVar.e;
                int i3 = u7aVar.y.J;
                if (i3 >= u7aVar.r.getPaddingTop() && !u7aVar.V) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                return;
        }
    }
}
