package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
public final class dc4 extends af0 {
    public boolean H;
    public final Paint I;
    public final xp6 J;

    public dc4(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.I = paint;
        xp6 xp6Var = new xp6();
        this.J = xp6Var;
        paint.setColor(1711276032);
        xp6Var.d(0, false);
        xp6Var.c(-1);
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
        xp6 xp6Var = this.J;
        xp6Var.setBounds(width - M, height - M, width + M, height + M);
        xp6Var.draw(canvas);
    }
}
