package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class m32 extends FrameLayout {
    private final Path a;
    public final t63 b;

    public m32(Context context) {
        super(context);
        this.a = new Path();
        this.b = new t63((byte) 13);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float M = an.M(20.0f);
        RectF rectF = an.P;
        rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        this.a.rewind();
        this.a.addRoundRect(rectF, M, M, Path.Direction.CW);
        canvas.save();
        canvas.clipRect(0.0f, 0.0f, getWidth(), getAlpha() * getHeight());
        canvas.clipPath(this.a);
        canvas.saveLayerAlpha(rectF, 255, 31);
        super.dispatchDraw(canvas);
        rectF.set(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), an.M(6.0f) + getPaddingTop());
        t63 t63Var = this.b;
        t63Var.l(canvas, rectF, 1, 1.0f);
        rectF.set(getPaddingLeft(), (getHeight() - getPaddingBottom()) - an.M(6.0f), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        t63Var.l(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }
}
