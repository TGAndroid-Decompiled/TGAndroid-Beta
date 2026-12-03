package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class dc4 extends bf0 {
    public boolean H;
    public final Paint I;
    public final yp6 J;

    public dc4(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.I = paint;
        yp6 yp6Var = new yp6();
        this.J = yp6Var;
        paint.setColor(1711276032);
        yp6Var.d(0, false);
        yp6Var.c(-1);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.H) {
            return;
        }
        int width = getWidth() / 2;
        int height = getHeight() / 2;
        int M = pl.M(22.0f);
        canvas.drawCircle(width, height, M, this.I);
        yp6 yp6Var = this.J;
        yp6Var.setBounds(width - M, height - M, width + M, height + M);
        yp6Var.draw(canvas);
    }
}
