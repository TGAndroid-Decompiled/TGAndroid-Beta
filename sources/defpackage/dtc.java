package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class dtc extends View {
    public final Paint a;
    public final qd0 b;
    public dtb c;

    public dtc(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(-14538189);
        qd0 qd0Var = new qd0(this, false);
        this.b = qd0Var;
        qd0Var.p = bm.M(100.0f);
        qd0Var.o = bm.M(30.0f);
        qd0Var.x = false;
        qd0Var.s = bm.M(24.0f);
        qd0Var.h(bm.M(18.0f));
        qd0Var.t = 0.58f;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.c == null) {
            return;
        }
        qd0 qd0Var = this.b;
        float c = qd0Var.c() + bm.M(4.0f) + bm.M(7.0f) + this.c.c + bm.M(13.0f);
        RectF rectF = bm.P;
        rectF.set((getWidth() - c) / 2.0f, 0.0f, (getWidth() + c) / 2.0f, getHeight());
        float M = bm.M(30.0f) / 2.0f;
        canvas.drawRoundRect(rectF, M, M, this.a);
        canvas.save();
        canvas.translate(rectF.left + bm.M(4.0f), 0.0f);
        qd0Var.g(canvas);
        canvas.translate(qd0Var.A + bm.M(7.0f), 0.0f);
        this.c.c(0.0f, M, 1.0f, -1, canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(30.0f));
    }
}
