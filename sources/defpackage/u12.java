package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class u12 extends FrameLayout {
    private final Path a;
    public final uo3 b;

    public u12(Context context) {
        super(context);
        this.a = new Path();
        this.b = new uo3((byte) 8);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M = ul.M(20.0f);
        RectF rectF = ul.P;
        rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        this.a.rewind();
        this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.save();
        canvas.clipRect(0.0f, 0.0f, getWidth(), getAlpha() * getHeight());
        canvas.clipPath(this.a);
        canvas.saveLayerAlpha(rectF, 255, 31);
        super.dispatchDraw(canvas);
        rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), ul.M(6.0f) + getPaddingTop());
        uo3 uo3Var = this.b;
        uo3Var.r(canvas, rectF, 1, 1.0f);
        rectF.set(getPaddingLeft(), (getHeight() - getPaddingBottom()) - ul.M(6.0f), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        uo3Var.r(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }
}
