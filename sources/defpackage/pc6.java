package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;
public final class pc6 extends LinearLayout {
    public y2b a;
    Path b;
    public final tc6 c;

    public pc6(tc6 tc6Var, Context context) {
        super(context);
        this.c = tc6Var;
        this.b = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.c.a) {
            this.b.rewind();
            RectF rectF = pm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.b.addRoundRect(rectF, pm.M(13.0f), pm.M(13.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            y2b y2bVar = this.a;
            if (y2bVar == null) {
                y2bVar = new y2b(1, 250);
                this.a = y2bVar;
            }
            y2bVar.f(0, 0, getWidth(), getHeight());
            y2b y2bVar2 = this.a;
            y2bVar2.h = 30.0f;
            y2bVar2.d();
            this.a.b(canvas, -1, 0.85f);
            invalidate();
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
