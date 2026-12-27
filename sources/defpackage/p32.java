package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class p32 extends FrameLayout {
    private final Path a;
    public final t63 b;
    public int c;
    public final t42 d;

    public p32(t42 t42Var, Context context) {
        super(context);
        this.d = t42Var;
        this.a = new Path();
        this.b = new t63((byte) 13);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        t42 t42Var = this.d;
        eo0 eo0Var = t42Var.N1;
        if (eo0Var != null) {
            eo0Var.setBounds(0, (int) t42Var.c3, getMeasuredWidth(), getMeasuredHeight());
            eo0Var.draw(canvas);
        }
        float M = an.M(20.0f);
        int M2 = an.M(7.0f);
        int M3 = an.M(7.0f);
        RectF rectF = an.P;
        float f = M2;
        rectF.set(getPaddingLeft(), f, getWidth() - getPaddingRight(), getHeight() - M3);
        this.a.rewind();
        this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.a);
        canvas.saveLayerAlpha(rectF, 255, 31);
        super.dispatchDraw(canvas);
        rectF.set(getPaddingLeft(), f, getWidth() - getPaddingRight(), an.M(6.0f) + M2);
        t63 t63Var = this.b;
        t63Var.l(canvas, rectF, 1, 1.0f);
        rectF.set(getPaddingLeft(), (getHeight() - M3) - an.M(6.0f), getWidth() - getPaddingRight(), getHeight() - M3);
        t63Var.l(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.c;
        ImageView imageView = this.d.F0;
        int top = i5 - imageView.getTop();
        super.onLayout(z, i, i2, i3, i4);
        this.c = getHeight();
        if (imageView.getVisibility() == 0 && getHeight() - imageView.getTop() != top) {
            imageView.setTranslationY(imageView.getTranslationY() + ((getHeight() - imageView.getTop()) - top));
            imageView.animate().translationY(0.0f).setDuration(320L).setInterpolator(d93.h).start();
        }
    }
}
