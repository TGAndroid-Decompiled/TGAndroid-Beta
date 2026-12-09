package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
public final class oq extends RatingBar {
    public final jj2 a;

    public oq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968908);
        qzb.a(getContext(), this);
        jj2 jj2Var = new jj2(this, (byte) 1);
        this.a = jj2Var;
        jj2Var.v(attributeSet, 2130968908);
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
