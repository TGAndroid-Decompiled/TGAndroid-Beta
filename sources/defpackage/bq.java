package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
public final class bq extends RatingBar {
    public final aj2 a;

    public bq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968908);
        zwb.a(getContext(), this);
        aj2 aj2Var = new aj2(this, (byte) 1);
        this.a = aj2Var;
        aj2Var.D(attributeSet, 2130968908);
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
