package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
public final class g6d extends View {
    public final Paint a;
    public final cf0 b;
    public t3c c;

    public g6d(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(-14538189);
        cf0 cf0Var = new cf0(this, false);
        this.b = cf0Var;
        cf0Var.p = cn.M(100.0f);
        cf0Var.o = cn.M(30.0f);
        cf0Var.x = false;
        cf0Var.s = cn.M(24.0f);
        cf0Var.h(cn.M(18.0f));
        cf0Var.t = 0.58f;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.c == null) {
            return;
        }
        cf0 cf0Var = this.b;
        float c = cf0Var.c() + cn.M(4.0f) + cn.M(7.0f) + this.c.c + cn.M(13.0f);
        RectF rectF = cn.P;
        rectF.set((getWidth() - c) / 2.0f, 0.0f, (getWidth() + c) / 2.0f, getHeight());
        float M = cn.M(30.0f) / 2.0f;
        canvas.drawRoundRect(rectF, M, M, this.a);
        canvas.save();
        canvas.translate(rectF.left + cn.M(4.0f), 0.0f);
        cf0Var.g(canvas);
        canvas.translate(cf0Var.A + cn.M(7.0f), 0.0f);
        this.c.c(0.0f, M, 1.0f, -1, canvas);
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), cn.M(30.0f));
    }
}
