package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class pqc extends View {
    public final Paint a;
    public final fd0 b;
    public nqb c;

    public pqc(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(-14538189);
        fd0 fd0Var = new fd0(this, false);
        this.b = fd0Var;
        fd0Var.p = ol.M(100.0f);
        fd0Var.o = ol.M(30.0f);
        fd0Var.x = false;
        fd0Var.s = ol.M(24.0f);
        fd0Var.h(ol.M(18.0f));
        fd0Var.t = 0.58f;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.c == null) {
            return;
        }
        fd0 fd0Var = this.b;
        float c = fd0Var.c() + ol.M(4.0f) + ol.M(7.0f) + this.c.c + ol.M(13.0f);
        RectF rectF = ol.P;
        rectF.set((getWidth() - c) / 2.0f, 0.0f, (getWidth() + c) / 2.0f, getHeight());
        float M = ol.M(30.0f) / 2.0f;
        canvas.drawRoundRect(rectF, M, M, this.a);
        canvas.save();
        canvas.translate(rectF.left + ol.M(4.0f), 0.0f);
        fd0Var.g(canvas);
        canvas.translate(fd0Var.A + ol.M(7.0f), 0.0f);
        this.c.c(0.0f, M, 1.0f, -1, canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), ol.M(30.0f));
    }
}
