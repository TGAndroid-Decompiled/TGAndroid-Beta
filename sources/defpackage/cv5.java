package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import org.telegram.ui.Components.r;
public final class cv5 extends gf0 {
    public final mf1 H;
    public final Paint I;
    public final r J;

    public cv5(r rVar, Context context, Paint paint) {
        super(context);
        this.J = rVar;
        this.I = paint;
        this.H = new mf1();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.J.o0) {
            return;
        }
        float min = Math.min(getWidth(), getHeight()) * 0.5f;
        RectF rectF = ul.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, min, min, this.I);
        rectF.inset(ul.M(1.0f), ul.M(1.0f));
        int width = getWidth();
        mf1 mf1Var = this.H;
        mf1Var.f = width;
        mf1Var.a(min, canvas, rectF, null);
        invalidate();
    }
}
