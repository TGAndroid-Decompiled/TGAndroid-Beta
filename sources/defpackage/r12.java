package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class r12 extends FrameLayout {
    private final Path a;
    public final bl2 b;

    public r12(Context context) {
        super(context);
        this.a = new Path();
        this.b = new bl2((byte) 17);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M = nm.M(20.0f);
        RectF rectF = nm.P;
        rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        this.a.rewind();
        this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.save();
        canvas.clipRect(0.0f, 0.0f, getWidth(), getAlpha() * getHeight());
        canvas.clipPath(this.a);
        canvas.saveLayerAlpha(rectF, 255, 31);
        super.dispatchDraw(canvas);
        rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), nm.M(6.0f) + getPaddingTop());
        bl2 bl2Var = this.b;
        bl2Var.l(canvas, rectF, 1, 1.0f);
        rectF.set(getPaddingLeft(), (getHeight() - getPaddingBottom()) - nm.M(6.0f), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        bl2Var.l(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }
}
