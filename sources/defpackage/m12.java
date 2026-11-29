package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class m12 extends FrameLayout {
    private final Path a;
    public final wn3 b;

    public m12(Context context) {
        super(context);
        this.a = new Path();
        this.b = new wn3((byte) 8);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float L = hm.L(20.0f);
        RectF rectF = hm.P;
        rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        this.a.rewind();
        this.a.addRoundRect(rectF, L, L, Path.Direction.CW);
        canvas.save();
        canvas.clipRect(0.0f, 0.0f, getWidth(), getAlpha() * getHeight());
        canvas.clipPath(this.a);
        canvas.saveLayerAlpha(rectF, 255, 31);
        super.dispatchDraw(canvas);
        rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), hm.L(6.0f) + getPaddingTop());
        wn3 wn3Var = this.b;
        wn3Var.r(canvas, rectF, 1, 1.0f);
        rectF.set(getPaddingLeft(), (getHeight() - getPaddingBottom()) - hm.L(6.0f), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        wn3Var.r(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }
}
