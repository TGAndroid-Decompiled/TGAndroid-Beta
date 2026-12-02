package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class f00 extends FrameLayout {
    public final RectF a;
    public final RectF b;
    public final l00 c;

    public f00(l00 l00Var, Context context) {
        super(context);
        this.c = l00Var;
        this.a = new RectF();
        this.b = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        l00 l00Var = this.c;
        g00 g00Var = l00Var.R1;
        FrameLayout frameLayout = g00Var.b;
        RectF rectF = this.a;
        if (zoc.c(frameLayout, this, rectF)) {
            TextView textView = l00Var.S1;
            RectF rectF2 = this.b;
            if (zoc.c(textView, this, rectF2)) {
                float M = rectF2.right - ol.M(32.0f);
                float centerY = rectF2.centerY() - ol.M(16.0f);
                if (!rectF.isEmpty()) {
                    canvas.save();
                    canvas.translate(M, centerY);
                    canvas.scale(ol.M(32.0f) / rectF.width(), ol.M(32.0f) / rectF.height());
                    g00Var.b.draw(canvas);
                    canvas.restore();
                }
            }
        }
    }
}
