package defpackage;

import android.content.Context;
import android.view.View;
public final class gma extends View {
    public final byte a;
    public final ima b;

    public gma(ima imaVar, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = imaVar;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        byte b = this.a;
        ima imaVar = this.b;
        switch (b) {
            case 0:
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(imaVar.d.e), 1073741824));
                return;
            default:
                mma mmaVar = imaVar.d;
                int i3 = mmaVar.y.J;
                if (i3 >= mmaVar.r.getPaddingTop() && !mmaVar.V) {
                    i3 = 0;
                }
                super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3, 1073741824));
                return;
        }
    }
}
