package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class r32 extends FrameLayout {
    private final Path a;
    public final z63 b;

    public r32(Context context) {
        super(context);
        this.a = new Path();
        this.b = new z63((byte) 13);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M = cn.M(20.0f);
        RectF rectF = cn.P;
        rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        this.a.rewind();
        this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.save();
        canvas.clipRect(0.0f, 0.0f, getWidth(), getAlpha() * getHeight());
        canvas.clipPath(this.a);
        canvas.saveLayerAlpha(rectF, 255, 31);
        super.dispatchDraw(canvas);
        rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), cn.M(6.0f) + getPaddingTop());
        z63 z63Var = this.b;
        z63Var.l(canvas, rectF, 1, 1.0f);
        rectF.set(getPaddingLeft(), (getHeight() - getPaddingBottom()) - cn.M(6.0f), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        z63Var.l(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }
}
