package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import org.telegram.ui.Components.r;
public final class gw5 extends lf0 {
    public final qf1 H;
    public final Paint I;
    public final r J;

    public gw5(r rVar, Context context, Paint paint) {
        super(context);
        this.J = rVar;
        this.I = paint;
        this.H = new qf1();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.J.o0) {
            return;
        }
        float min = Math.min(getWidth(), getHeight()) * 0.5f;
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, min, min, this.I);
        rectF.inset(bm.M(1.0f), bm.M(1.0f));
        int width = getWidth();
        qf1 qf1Var = this.H;
        qf1Var.f = width;
        qf1Var.a(min, canvas, rectF, null);
        invalidate();
    }
}
