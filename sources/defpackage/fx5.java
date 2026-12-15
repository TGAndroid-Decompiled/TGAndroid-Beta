package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import org.telegram.ui.Components.r;
public final class fx5 extends mf0 {
    public final tf1 H;
    public final Paint I;
    public final r J;

    public fx5(r rVar, Context context, Paint paint) {
        super(context);
        this.J = rVar;
        this.I = paint;
        this.H = new tf1();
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
        tf1 tf1Var = this.H;
        tf1Var.f = width;
        tf1Var.a(min, canvas, rectF, null);
        invalidate();
    }
}
