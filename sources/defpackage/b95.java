package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;
public final class b95 extends TextView {
    public final RectF a;
    public final lb5 b;

    public b95(lb5 lb5Var, Context context) {
        super(context);
        this.b = lb5Var;
        this.a = new RectF();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF = this.a;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, hl.M(12.0f), hl.M(12.0f), this.b.Z2);
        super.onDraw(canvas);
    }
}
