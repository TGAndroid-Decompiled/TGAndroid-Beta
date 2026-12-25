package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
public final class qr extends RatingBar {
    public final zl2 a;

    public qr(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968908);
        lac.a(getContext(), this);
        zl2 zl2Var = new zl2(this, (byte) 1);
        this.a = zl2Var;
        zl2Var.V(attributeSet, 2130968908);
    }

    @Override
    public final synchronized void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        Bitmap bitmap = (Bitmap) this.a.c;
        if (bitmap != null) {
            setMeasuredDimension(View.resolveSizeAndState(bitmap.getWidth() * getNumStars(), i, 0), getMeasuredHeight());
        }
    }
}
