package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class cc4 extends af0 {
    public boolean H;
    public final Paint I;
    public final wp6 J;

    public cc4(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.I = paint;
        wp6 wp6Var = new wp6();
        this.J = wp6Var;
        paint.setColor(1711276032);
        wp6Var.d(0, false);
        wp6Var.c(-1);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.H) {
            return;
        }
        int width = getWidth() / 2;
        int height = getHeight() / 2;
        int M = ol.M(22.0f);
        canvas.drawCircle(width, height, M, this.I);
        wp6 wp6Var = this.J;
        wp6Var.setBounds(width - M, height - M, width + M, height + M);
        wp6Var.draw(canvas);
    }
}
