package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class u32 extends FrameLayout {
    private final Path a;
    public final z63 b;
    public int c;
    public final y42 d;

    public u32(y42 y42Var, Context context) {
        super(context);
        this.d = y42Var;
        this.a = new Path();
        this.b = new z63((byte) 13);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        y42 y42Var = this.d;
        ho0 ho0Var = y42Var.N1;
        if (ho0Var != null) {
            ho0Var.setBounds(0, (int) y42Var.c3, getMeasuredWidth(), getMeasuredHeight());
            ho0Var.draw(canvas);
        }
        float M = cn.M(20.0f);
        int M2 = cn.M(7.0f);
        int M3 = cn.M(7.0f);
        RectF rectF = cn.P;
        float f = M2;
        rectF.set(getPaddingLeft(), f, getWidth() - getPaddingRight(), getHeight() - M3);
        this.a.rewind();
        this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.a);
        canvas.saveLayerAlpha(rectF, 255, 31);
        super.dispatchDraw(canvas);
        rectF.set(getPaddingLeft(), f, getWidth() - getPaddingRight(), cn.M(6.0f) + M2);
        z63 z63Var = this.b;
        z63Var.l(canvas, rectF, 1, 1.0f);
        rectF.set(getPaddingLeft(), (getHeight() - M3) - cn.M(6.0f), getWidth() - getPaddingRight(), getHeight() - M3);
        z63Var.l(canvas, rectF, 3, 1.0f);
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
            imageView.animate().translationY(0.0f).setDuration(320L).setInterpolator(k93.h).start();
        }
    }
}
