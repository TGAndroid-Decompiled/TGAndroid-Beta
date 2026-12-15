package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;
public final class nd5 extends TextView {
    public final RectF a;
    public final xf5 b;

    public nd5(xf5 xf5Var, Context context) {
        super(context);
        this.b = xf5Var;
        this.a = new RectF();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF = this.a;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), this.b.V2);
        super.onDraw(canvas);
    }
}
