package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class r02 extends FrameLayout {
    private final Path a;
    public final oh2 b;
    public int c;
    public final s12 d;

    public r02(s12 s12Var, Context context) {
        super(context);
        this.d = s12Var;
        this.a = new Path();
        this.b = new oh2((byte) 20);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        s12 s12Var = this.d;
        cn0 cn0Var = s12Var.N1;
        if (cn0Var != null) {
            cn0Var.setBounds(0, (int) s12Var.c3, getMeasuredWidth(), getMeasuredHeight());
            cn0Var.draw(canvas);
        }
        float M = pm.M(20.0f);
        int M2 = pm.M(7.0f);
        int M3 = pm.M(7.0f);
        RectF rectF = pm.P;
        float f = M2;
        rectF.set(getPaddingLeft(), f, getWidth() - getPaddingRight(), getHeight() - M3);
        this.a.rewind();
        this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.a);
        canvas.saveLayerAlpha(rectF, 255, 31);
        super.dispatchDraw(canvas);
        rectF.set(getPaddingLeft(), f, getWidth() - getPaddingRight(), pm.M(6.0f) + M2);
        oh2 oh2Var = this.b;
        oh2Var.l(canvas, rectF, 1, 1.0f);
        rectF.set(getPaddingLeft(), (getHeight() - M3) - pm.M(6.0f), getWidth() - getPaddingRight(), getHeight() - M3);
        oh2Var.l(canvas, rectF, 3, 1.0f);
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
            imageView.animate().translationY(0.0f).setDuration(320L).setInterpolator(t43.h).start();
        }
    }
}
