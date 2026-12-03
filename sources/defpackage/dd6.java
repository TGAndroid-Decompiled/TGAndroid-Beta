package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;
public final class dd6 extends LinearLayout {
    public p5b a;
    Path b;
    public final hd6 c;

    public dd6(hd6 hd6Var, Context context) {
        super(context);
        this.c = hd6Var;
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
            p5b p5bVar = this.a;
            if (p5bVar == null) {
                p5bVar = new p5b(1, 250);
                this.a = p5bVar;
            }
            p5bVar.f(0, 0, getWidth(), getHeight());
            p5b p5bVar2 = this.a;
            p5bVar2.h = 30.0f;
            p5bVar2.d();
            this.a.b(canvas, -1, 0.85f);
            invalidate();
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
