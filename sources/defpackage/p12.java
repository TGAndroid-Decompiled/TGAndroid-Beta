package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class p12 extends FrameLayout {
    private final Path a;
    public final wn3 b;
    public int c;
    public final o22 d;

    public p12(o22 o22Var, Context context) {
        super(context);
        this.d = o22Var;
        this.a = new Path();
        this.b = new wn3((byte) 8);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        o22 o22Var = this.d;
        jm0 jm0Var = o22Var.y2;
        if (jm0Var != null) {
            jm0Var.setBounds(0, (int) o22Var.S3, getMeasuredWidth(), getMeasuredHeight());
            jm0Var.draw(canvas);
        }
        float L = hm.L(20.0f);
        int L2 = hm.L(7.0f);
        int L3 = hm.L(7.0f);
        RectF rectF = hm.P;
        float f = L2;
        rectF.set(getPaddingLeft(), f, getWidth() - getPaddingRight(), getHeight() - L3);
        this.a.rewind();
        this.a.addRoundRect(rectF, L, L, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.a);
        canvas.saveLayerAlpha(rectF, 255, 31);
        super.dispatchDraw(canvas);
        rectF.set(getPaddingLeft(), f, getWidth() - getPaddingRight(), hm.L(6.0f) + L2);
        wn3 wn3Var = this.b;
        wn3Var.r(canvas, rectF, 1, 1.0f);
        rectF.set(getPaddingLeft(), (getHeight() - L3) - hm.L(6.0f), getWidth() - getPaddingRight(), getHeight() - L3);
        wn3Var.r(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.c;
        ImageView imageView = this.d.v1;
        int top = i5 - imageView.getTop();
        super.onLayout(z, i, i2, i3, i4);
        this.c = getHeight();
        if (imageView.getVisibility() == 0 && getHeight() - imageView.getTop() != top) {
            imageView.setTranslationY(imageView.getTranslationY() + ((getHeight() - imageView.getTop()) - top));
            imageView.animate().translationY(0.0f).setDuration(320L).setInterpolator(r53.h).start();
        }
    }
}
