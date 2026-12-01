package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class sz extends FrameLayout {
    public final RectF a;
    public final RectF b;
    public final yz c;

    public sz(yz yzVar, Context context) {
        super(context);
        this.c = yzVar;
        this.a = new RectF();
        this.b = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        yz yzVar = this.c;
        tz tzVar = yzVar.R1;
        FrameLayout frameLayout = tzVar.b;
        RectF rectF = this.a;
        if (eoc.c(frameLayout, this, rectF)) {
            TextView textView = yzVar.S1;
            RectF rectF2 = this.b;
            if (eoc.c(textView, this, rectF2)) {
                float M = rectF2.right - gl.M(32.0f);
                float centerY = rectF2.centerY() - gl.M(16.0f);
                if (!rectF.isEmpty()) {
                    canvas.save();
                    canvas.translate(M, centerY);
                    canvas.scale(gl.M(32.0f) / rectF.width(), gl.M(32.0f) / rectF.height());
                    tzVar.b.draw(canvas);
                    canvas.restore();
                }
            }
        }
    }
}
