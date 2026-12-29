package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class s12 extends FrameLayout {
    private final Path a;
    public final cl2 b;

    public s12(Context context) {
        super(context);
        this.a = new Path();
        this.b = new cl2((byte) 17);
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
        cl2 cl2Var = this.b;
        cl2Var.l(canvas, rectF, 1, 1.0f);
        rectF.set(getPaddingLeft(), (getHeight() - getPaddingBottom()) - nm.M(6.0f), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
        cl2Var.l(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }
}
