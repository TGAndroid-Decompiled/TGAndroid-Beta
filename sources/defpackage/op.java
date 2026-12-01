package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
public final class op extends RatingBar {
    public final ni2 a;

    public op(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968908);
        bwb.a(getContext(), this);
        ni2 ni2Var = new ni2(this, (byte) 1);
        this.a = ni2Var;
        ni2Var.z(attributeSet, 2130968908);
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
