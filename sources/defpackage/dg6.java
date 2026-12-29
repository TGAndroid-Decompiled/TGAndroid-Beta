package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;
public final class dg6 extends LinearLayout {
    public w9b a;
    Path b;
    public final hg6 c;

    public dg6(hg6 hg6Var, Context context) {
        super(context);
        this.c = hg6Var;
        this.b = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.c.a) {
            this.b.rewind();
            RectF rectF = nm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.b.addRoundRect(rectF, nm.M(13.0f), nm.M(13.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            w9b w9bVar = this.a;
            if (w9bVar == null) {
                w9bVar = new w9b(1, 250);
                this.a = w9bVar;
            }
            w9bVar.f(0, 0, getWidth(), getHeight());
            w9b w9bVar2 = this.a;
            w9bVar2.h = 30.0f;
            w9bVar2.d();
            this.a.b(canvas, -1, 0.85f);
            invalidate();
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
