package defpackage;

import android.content.Context;
import android.view.View;
public final class r8a extends View {
    public final fwc a;
    public final float b;

    public r8a(Context context, fwc fwcVar, float f) {
        super(context);
        this.a = fwcVar;
        this.b = f;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.a == null) {
            super.onMeasure(i, i2);
        } else {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) (View.MeasureSpec.getSize(i) * this.b), 1073741824), i2);
        }
    }
}
