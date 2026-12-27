package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
public final class or extends RatingBar {
    public final sl2 a;

    public or(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968908);
        yud.a(getContext(), this);
        sl2 sl2Var = new sl2(this, (byte) 1);
        this.a = sl2Var;
        sl2Var.W(attributeSet, 2130968908);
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
