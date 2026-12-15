package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
public final class pq extends RatingBar {
    public final vj2 a;

    public pq(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968908);
        j1c.a(getContext(), this);
        vj2 vj2Var = new vj2(this, (byte) 1);
        this.a = vj2Var;
        vj2Var.z(attributeSet, 2130968908);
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
