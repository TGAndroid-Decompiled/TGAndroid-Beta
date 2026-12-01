package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class c12 extends FrameLayout {
    private final Path a;
    public final un3 b;

    public c12(Context context) {
        super(context);
        this.a = new Path();
        this.b = new un3((byte) 8);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M = gl.M(20.0f);
        RectF rectF = gl.P;
        rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        this.a.rewind();
        this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.save();
        canvas.clipRect(0.0f, 0.0f, getWidth(), getAlpha() * getHeight());
        canvas.clipPath(this.a);
        canvas.saveLayerAlpha(rectF, 255, 31);
        super.dispatchDraw(canvas);
        rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), gl.M(6.0f) + getPaddingTop());
        un3 un3Var = this.b;
        un3Var.s(canvas, rectF, 1, 1.0f);
        rectF.set(getPaddingLeft(), (getHeight() - getPaddingBottom()) - gl.M(6.0f), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        un3Var.s(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }
}
