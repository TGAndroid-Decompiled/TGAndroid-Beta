package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;
public final class id5 extends TextView {
    public final RectF a;
    public final sf5 b;

    public id5(sf5 sf5Var, Context context) {
        super(context);
        this.b = sf5Var;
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
