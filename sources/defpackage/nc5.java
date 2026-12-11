package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;
public final class nc5 extends TextView {
    public final RectF a;
    public final xe5 b;

    public nc5(xe5 xe5Var, Context context) {
        super(context);
        this.b = xe5Var;
        this.a = new RectF();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF = this.a;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, am.M(12.0f), am.M(12.0f), this.b.V2);
        super.onDraw(canvas);
    }
}
