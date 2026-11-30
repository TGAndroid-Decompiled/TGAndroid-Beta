package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.ImageView;
public final class t02 extends FrameLayout {
    private final Path a;
    public final cn3 b;
    public int c;
    public final s12 d;

    public t02(s12 s12Var, Context context) {
        super(context);
        this.d = s12Var;
        this.a = new Path();
        this.b = new cn3((byte) 8);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        s12 s12Var = this.d;
        jl0 jl0Var = s12Var.y2;
        if (jl0Var != null) {
            jl0Var.setBounds(0, (int) s12Var.S3, getMeasuredWidth(), getMeasuredHeight());
            jl0Var.draw(canvas);
        }
        float M = hl.M(20.0f);
        int M2 = hl.M(7.0f);
        int M3 = hl.M(7.0f);
        RectF rectF = hl.P;
        float f = M2;
        rectF.set(getPaddingLeft(), f, getWidth() - getPaddingRight(), getHeight() - M3);
        this.a.rewind();
        this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.a);
        canvas.saveLayerAlpha(rectF, 255, 31);
        super.dispatchDraw(canvas);
        rectF.set(getPaddingLeft(), f, getWidth() - getPaddingRight(), hl.M(6.0f) + M2);
        cn3 cn3Var = this.b;
        cn3Var.r(canvas, rectF, 1, 1.0f);
        rectF.set(getPaddingLeft(), (getHeight() - M3) - hl.M(6.0f), getWidth() - getPaddingRight(), getHeight() - M3);
        cn3Var.r(canvas, rectF, 3, 1.0f);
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
            imageView.animate().translationY(0.0f).setDuration(320L).setInterpolator(v43.h).start();
        }
    }
}
