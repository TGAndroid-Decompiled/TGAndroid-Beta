package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class ng4 extends xf0 {
    public boolean K;
    public float L;
    public final Paint M;
    public final py6 N;

    public ng4(Context context) {
        super(context);
        this.L = 1.0f;
        Paint paint = new Paint(1);
        this.M = paint;
        py6 py6Var = new py6();
        this.N = py6Var;
        paint.setColor(1711276032);
        py6Var.d(0, false);
        py6Var.c(-1);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.K && this.L > 0.0f) {
            int width = getWidth() / 2;
            int height = getHeight() / 2;
            int M = cm.M(22.0f);
            float U1 = cm.U1(0.5f, 1.0f, this.L);
            canvas.save();
            float f = width;
            float f2 = height;
            canvas.scale(U1, U1, f, f2);
            int i = (int) (this.L * 102.0f);
            Paint paint = this.M;
            paint.setAlpha(i);
            canvas.drawCircle(f, f2, M, paint);
            float f3 = this.L;
            py6 py6Var = this.N;
            py6Var.o = f3;
            py6Var.setBounds(width - M, height - M, width + M, height + M);
            py6Var.draw(canvas);
            canvas.restore();
        }
    }
}
