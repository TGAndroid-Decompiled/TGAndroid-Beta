package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import org.telegram.ui.Components.r;
public final class tr5 extends de0 {
    public final he1 H;
    public final Paint I;
    public final r J;

    public tr5(r rVar, Context context, Paint paint) {
        super(context);
        this.J = rVar;
        this.I = paint;
        this.H = new he1();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.J.o0) {
            return;
        }
        float min = Math.min(getWidth(), getHeight()) * 0.5f;
        RectF rectF = gl.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, min, min, this.I);
        rectF.inset(gl.M(1.0f), gl.M(1.0f));
        int width = getWidth();
        he1 he1Var = this.H;
        he1Var.f = width;
        he1Var.a(min, canvas, rectF, null);
        invalidate();
    }
}
