package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;
public final class v81 extends View implements c6c {
    public Paint a;
    public Paint b;
    public float c;
    public hn d;

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = cm.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, cm.M(3.0f), cm.M(3.0f), this.b);
        rectF.set(0.0f, 0.0f, this.d.e(false, this.c) * getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, cm.M(3.0f), cm.M(3.0f), this.a);
    }

    @Override
    public final void updateColors() {
        try {
            Paint paint = this.a;
            int i = j6c.H6;
            paint.setColor(j6c.v0(null, i, false));
            this.b.setColor(j6c.p1(0.2f, j6c.v0(null, i, false)));
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
