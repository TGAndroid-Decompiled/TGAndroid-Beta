package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
public final class pq extends RatingBar {
    public final si2 a;

    public pq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968908);
        eub.a(getContext(), this);
        si2 si2Var = new si2(this);
        this.a = si2Var;
        si2Var.I(attributeSet, 2130968908);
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
