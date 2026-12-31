package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class o02 extends FrameLayout {
    private final Path a;
    public final oh2 b;

    public o02(Context context) {
        super(context);
        this.a = new Path();
        this.b = new oh2((byte) 20);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M = pm.M(20.0f);
        RectF rectF = pm.P;
        rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        this.a.rewind();
        this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.save();
        canvas.clipRect(0.0f, 0.0f, getWidth(), getAlpha() * getHeight());
        canvas.clipPath(this.a);
        canvas.saveLayerAlpha(rectF, 255, 31);
        super.dispatchDraw(canvas);
        rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), pm.M(6.0f) + getPaddingTop());
        oh2 oh2Var = this.b;
        oh2Var.l(canvas, rectF, 1, 1.0f);
        rectF.set(getPaddingLeft(), (getHeight() - getPaddingBottom()) - pm.M(6.0f), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        oh2Var.l(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }
}
