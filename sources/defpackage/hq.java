package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
public final class hq extends RatingBar {
    public final fj2 a;

    public hq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968908);
        wyb.a(getContext(), this);
        fj2 fj2Var = new fj2(this, (byte) 1);
        this.a = fj2Var;
        fj2Var.B(attributeSet, 2130968908);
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
