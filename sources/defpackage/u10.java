package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class u10 extends FrameLayout {
    public final RectF a;
    public final RectF b;
    public final a20 c;

    public u10(a20 a20Var, Context context) {
        super(context);
        this.c = a20Var;
        this.a = new RectF();
        this.b = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        a20 a20Var = this.c;
        v10 v10Var = a20Var.U1;
        FrameLayout frameLayout = v10Var.b;
        RectF rectF = this.a;
        if (ipe.c(frameLayout, this, rectF)) {
            TextView textView = a20Var.V1;
            RectF rectF2 = this.b;
            if (ipe.c(textView, this, rectF2)) {
                float M = rectF2.right - an.M(32.0f);
                float centerY = rectF2.centerY() - an.M(16.0f);
                if (!rectF.isEmpty()) {
                    canvas.save();
                    canvas.translate(M, centerY);
                    canvas.scale(an.M(32.0f) / rectF.width(), an.M(32.0f) / rectF.height());
                    v10Var.b.draw(canvas);
                    canvas.restore();
                }
            }
        }
    }
}
