package defpackage;

import android.content.Context;
import android.view.View;
public final class o8a extends View {
    public final byte a;
    public final q8a b;

    public o8a(q8a q8aVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = q8aVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        q8a q8aVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(q8aVar.d.e), 1073741824));
                return;
            default:
                u8a u8aVar = q8aVar.d;
                int i3 = u8aVar.y.J;
                if (i3 >= u8aVar.r.getPaddingTop() && !u8aVar.S) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                return;
        }
    }
}
