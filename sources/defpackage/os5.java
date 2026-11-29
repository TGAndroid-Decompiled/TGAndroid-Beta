package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import org.telegram.ui.Components.r;
public final class os5 extends df0 {
    public final ff1 H;
    public final Paint I;
    public final r J;

    public os5(r rVar, Context context, Paint paint) {
        super(context);
        this.J = rVar;
        this.I = paint;
        this.H = new ff1();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.J.o0) {
            return;
        }
        float min = Math.min(getWidth(), getHeight()) * 0.5f;
        RectF rectF = hm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, min, min, this.I);
        rectF.inset(hm.L(1.0f), hm.L(1.0f));
        int width = getWidth();
        ff1 ff1Var = this.H;
        ff1Var.f = width;
        ff1Var.a(min, canvas, rectF, null);
        invalidate();
    }
}
