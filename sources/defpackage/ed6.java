package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;
public final class ed6 extends LinearLayout {
    public q5b a;
    Path b;
    public final id6 c;

    public ed6(id6 id6Var, Context context) {
        super(context);
        this.c = id6Var;
        this.b = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.c.a) {
            this.b.rewind();
            RectF rectF = ol.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.b.addRoundRect(rectF, ol.M(13.0f), ol.M(13.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            q5b q5bVar = this.a;
            if (q5bVar == null) {
                q5bVar = new q5b(1, 250);
                this.a = q5bVar;
            }
            q5bVar.f(0, 0, getWidth(), getHeight());
            q5b q5bVar2 = this.a;
            q5bVar2.h = 30.0f;
            q5bVar2.d();
            this.a.b(canvas, -1, 0.85f);
            invalidate();
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
