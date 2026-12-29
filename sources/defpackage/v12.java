package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class v12 extends FrameLayout {
    private final Path a;
    public final cl2 b;
    public int c;
    public final w22 d;

    public v12(w22 w22Var, Context context) {
        super(context);
        this.d = w22Var;
        this.a = new Path();
        this.b = new cl2((byte) 17);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        w22 w22Var = this.d;
        in0 in0Var = w22Var.N1;
        if (in0Var != null) {
            in0Var.setBounds(0, (int) w22Var.c3, getMeasuredWidth(), getMeasuredHeight());
            in0Var.draw(canvas);
        }
        float M = nm.M(20.0f);
        int M2 = nm.M(7.0f);
        int M3 = nm.M(7.0f);
        RectF rectF = nm.P;
        float f = M2;
        rectF.set(getPaddingLeft(), f, getWidth() - getPaddingRight(), getHeight() - M3);
        this.a.rewind();
        this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.a);
        canvas.saveLayerAlpha(rectF, 255, 31);
        super.dispatchDraw(canvas);
        rectF.set(getPaddingLeft(), f, getWidth() - getPaddingRight(), nm.M(6.0f) + M2);
        cl2 cl2Var = this.b;
        cl2Var.l(canvas, rectF, 1, 1.0f);
        rectF.set(getPaddingLeft(), (getHeight() - M3) - nm.M(6.0f), getWidth() - getPaddingRight(), getHeight() - M3);
        cl2Var.l(canvas, rectF, 3, 1.0f);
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
            imageView.animate().translationY(0.0f).setDuration(320L).setInterpolator(i63.h).start();
        }
    }
}
