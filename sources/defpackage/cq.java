package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
public final class cq extends RatingBar {
    public final bj2 a;

    public cq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968908);
        ywb.a(getContext(), this);
        bj2 bj2Var = new bj2(this, (byte) 1);
        this.a = bj2Var;
        bj2Var.D(attributeSet, 2130968908);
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
