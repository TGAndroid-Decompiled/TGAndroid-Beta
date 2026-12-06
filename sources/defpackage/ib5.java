package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;
public final class ib5 extends TextView {
    public final RectF a;
    public final td5 b;

    public ib5(td5 td5Var, Context context) {
        super(context);
        this.b = td5Var;
        this.a = new RectF();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF = this.a;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, ul.M(12.0f), ul.M(12.0f), this.b.V2);
        super.onDraw(canvas);
    }
}
