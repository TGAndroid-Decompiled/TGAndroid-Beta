package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class h5d extends View {
    public final Paint a;
    public final ce0 b;
    public y2c c;

    public h5d(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(-14538189);
        ce0 ce0Var = new ce0(this, false);
        this.b = ce0Var;
        ce0Var.p = cm.M(100.0f);
        ce0Var.o = cm.M(30.0f);
        ce0Var.x = false;
        ce0Var.s = cm.M(24.0f);
        ce0Var.h(cm.M(18.0f));
        ce0Var.t = 0.58f;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.c == null) {
            return;
        }
        ce0 ce0Var = this.b;
        float c = ce0Var.c() + cm.M(4.0f) + cm.M(7.0f) + this.c.c + cm.M(13.0f);
        RectF rectF = cm.P;
        rectF.set((getWidth() - c) / 2.0f, 0.0f, (getWidth() + c) / 2.0f, getHeight());
        float M = cm.M(30.0f) / 2.0f;
        canvas.drawRoundRect(rectF, M, M, this.a);
        canvas.save();
        canvas.translate(rectF.left + cm.M(4.0f), 0.0f);
        ce0Var.g(canvas);
        canvas.translate(ce0Var.A + cm.M(7.0f), 0.0f);
        this.c.c(0.0f, M, 1.0f, -1, canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), cm.M(30.0f));
    }
}
