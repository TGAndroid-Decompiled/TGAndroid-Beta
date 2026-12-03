package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;
public final class ua5 extends TextView {
    public final RectF a;
    public final fd5 b;

    public ua5(fd5 fd5Var, Context context) {
        super(context);
        this.b = fd5Var;
        this.a = new RectF();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF = this.a;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, pl.M(12.0f), pl.M(12.0f), this.b.V2);
        super.onDraw(canvas);
    }
}
