package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
public final class pp extends RatingBar {
    public final th2 a;

    public pp(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968908);
        rtb.a(getContext(), this);
        th2 th2Var = new th2(this, (byte) 1);
        this.a = th2Var;
        th2Var.z(attributeSet, 2130968908);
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
