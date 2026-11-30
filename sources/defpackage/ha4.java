package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class ha4 extends de0 {
    public boolean H;
    public final Paint I;
    public final dn6 J;

    public ha4(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.I = paint;
        dn6 dn6Var = new dn6();
        this.J = dn6Var;
        paint.setColor(1711276032);
        dn6Var.d(0, false);
        dn6Var.c(-1);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.H) {
            return;
        }
        int width = getWidth() / 2;
        int height = getHeight() / 2;
        int M = gl.M(22.0f);
        canvas.drawCircle(width, height, M, this.I);
        dn6 dn6Var = this.J;
        dn6Var.setBounds(width - M, height - M, width + M, height + M);
        dn6Var.draw(canvas);
    }
}
