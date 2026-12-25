package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;
public final class jj5 extends TextView {
    public final RectF a;
    public final ul5 b;

    public jj5(ul5 ul5Var, Context context) {
        super(context);
        this.b = ul5Var;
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
