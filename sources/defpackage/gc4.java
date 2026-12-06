package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class gc4 extends gf0 {
    public boolean H;
    public float I;
    public final Paint J;
    public final oq6 K;

    public gc4(Context context) {
        super(context);
        this.I = 1.0f;
        Paint paint = new Paint(1);
        this.J = paint;
        oq6 oq6Var = new oq6();
        this.K = oq6Var;
        paint.setColor(1711276032);
        oq6Var.d(0, false);
        oq6Var.c(-1);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.H && this.I > 0.0f) {
            int width = getWidth() / 2;
            int height = getHeight() / 2;
            int M = ul.M(22.0f);
            float T1 = ul.T1(0.5f, 1.0f, this.I);
            canvas.save();
            float f = width;
            float f2 = height;
            canvas.scale(T1, T1, f, f2);
            int i = (int) (this.I * 102.0f);
            Paint paint = this.J;
            paint.setAlpha(i);
            canvas.drawCircle(f, f2, M, paint);
            float f3 = this.I;
            oq6 oq6Var = this.K;
            oq6Var.o = f3;
            oq6Var.setBounds(width - M, height - M, width + M, height + M);
            oq6Var.draw(canvas);
            canvas.restore();
        }
    }
}
