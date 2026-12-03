package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;
public final class sa5 extends TextView {
    public final RectF a;
    public final dd5 b;

    public sa5(dd5 dd5Var, Context context) {
        super(context);
        this.b = dd5Var;
        this.a = new RectF();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF = this.a;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, ol.M(12.0f), ol.M(12.0f), this.b.V2);
        super.onDraw(canvas);
    }
}
