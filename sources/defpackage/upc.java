package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class upc extends View {
    public final Paint a;
    public final sc0 b;
    public upb c;

    public upc(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(-14538189);
        sc0 sc0Var = new sc0(this, false);
        this.b = sc0Var;
        sc0Var.p = gl.M(100.0f);
        sc0Var.o = gl.M(30.0f);
        sc0Var.x = false;
        sc0Var.s = gl.M(24.0f);
        sc0Var.h(gl.M(18.0f));
        sc0Var.t = 0.58f;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.c == null) {
            return;
        }
        sc0 sc0Var = this.b;
        float c = sc0Var.c() + gl.M(4.0f) + gl.M(7.0f) + this.c.c + gl.M(13.0f);
        RectF rectF = gl.P;
        rectF.set((getWidth() - c) / 2.0f, 0.0f, (getWidth() + c) / 2.0f, getHeight());
        float M = gl.M(30.0f) / 2.0f;
        canvas.drawRoundRect(rectF, M, M, this.a);
        canvas.save();
        canvas.translate(rectF.left + gl.M(4.0f), 0.0f);
        sc0Var.g(canvas);
        canvas.translate(sc0Var.A + gl.M(7.0f), 0.0f);
        this.c.c(0.0f, M, 1.0f, -1, canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), gl.M(30.0f));
    }
}
