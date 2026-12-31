package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
public final class dr extends RatingBar {
    public final uh2 a;

    public dr(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968908);
        xxe.a(getContext(), this);
        uh2 uh2Var = new uh2(this, (byte) 1);
        this.a = uh2Var;
        uh2Var.e0(attributeSet, 2130968908);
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
