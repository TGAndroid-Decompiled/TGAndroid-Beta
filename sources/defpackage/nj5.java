package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;
public final class nj5 extends TextView {
    public final RectF a;
    public final yl5 b;

    public nj5(yl5 yl5Var, Context context) {
        super(context);
        this.b = yl5Var;
        this.a = new RectF();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF = this.a;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, cn.M(12.0f), cn.M(12.0f), this.b.Y2);
        super.onDraw(canvas);
    }
}
