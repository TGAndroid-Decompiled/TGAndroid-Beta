package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.TextView;
public final class s85 extends TextView {
    public final RectF a;
    public final db5 b;

    public s85(db5 db5Var, Context context) {
        super(context);
        this.b = db5Var;
        this.a = new RectF();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        RectF rectF = this.a;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, hm.L(12.0f), hm.L(12.0f), this.b.Z2);
        super.onDraw(canvas);
    }
}
