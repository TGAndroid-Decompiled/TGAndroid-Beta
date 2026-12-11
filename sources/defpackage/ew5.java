package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import org.telegram.ui.Components.r;
public final class ew5 extends lf0 {
    public final pf1 H;
    public final Paint I;
    public final r J;

    public ew5(r rVar, Context context, Paint paint) {
        super(context);
        this.J = rVar;
        this.I = paint;
        this.H = new pf1();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.J.o0) {
            return;
        }
        float min = Math.min(getWidth(), getHeight()) * 0.5f;
        RectF rectF = am.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, min, min, this.I);
        rectF.inset(am.M(1.0f), am.M(1.0f));
        int width = getWidth();
        pf1 pf1Var = this.H;
        pf1Var.f = width;
        pf1Var.a(min, canvas, rectF, null);
        invalidate();
    }
}
