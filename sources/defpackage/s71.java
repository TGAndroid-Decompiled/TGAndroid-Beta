package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
public final class s71 extends View implements tqb {
    public Paint a;
    public Paint b;
    public float c;
    public mn d;

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = hm.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, hm.L(3.0f), hm.L(3.0f), this.b);
        rectF.set(0.0f, 0.0f, this.d.e(false, this.c) * getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, hm.L(3.0f), hm.L(3.0f), this.a);
    }

    @Override
    public final void updateColors() {
        try {
            Paint paint = this.a;
            int i = brb.N6;
            paint.setColor(brb.w0(null, i, false));
            this.b.setColor(brb.p1(0.2f, brb.w0(null, i, false)));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
