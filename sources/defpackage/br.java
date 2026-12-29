package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RatingBar;
public final class br extends RatingBar {
    public final gj2 a;

    public br(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 2130968908);
        bpe.a(getContext(), this);
        gj2 gj2Var = new gj2(this, (byte) 1);
        this.a = gj2Var;
        gj2Var.S(attributeSet, 2130968908);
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
