package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class ic4 extends lf0 {
    public boolean H;
    public float I;
    public final Paint J;
    public final ur6 K;

    public ic4(Context context) {
        super(context);
        this.I = 1.0f;
        Paint paint = new Paint(1);
        this.J = paint;
        ur6 ur6Var = new ur6();
        this.K = ur6Var;
        paint.setColor(1711276032);
        ur6Var.d(0, false);
        ur6Var.c(-1);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.H && this.I > 0.0f) {
            int width = getWidth() / 2;
            int height = getHeight() / 2;
            int M = am.M(22.0f);
            float U1 = am.U1(0.5f, 1.0f, this.I);
            canvas.save();
            float f = width;
            float f2 = height;
            canvas.scale(U1, U1, f, f2);
            int i = (int) (this.I * 102.0f);
            Paint paint = this.J;
            paint.setAlpha(i);
            canvas.drawCircle(f, f2, M, paint);
            float f3 = this.I;
            ur6 ur6Var = this.K;
            ur6Var.o = f3;
            ur6Var.setBounds(width - M, height - M, width + M, height + M);
            ur6Var.draw(canvas);
            canvas.restore();
        }
    }
}
