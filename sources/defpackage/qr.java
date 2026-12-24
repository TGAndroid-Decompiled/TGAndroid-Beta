package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
public final class qr extends RatingBar {
    public final bm2 a;

    public qr(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968908);
        ubc.a(getContext(), this);
        bm2 bm2Var = new bm2(this, (byte) 1);
        this.a = bm2Var;
        bm2Var.V(attributeSet, 2130968908);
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
