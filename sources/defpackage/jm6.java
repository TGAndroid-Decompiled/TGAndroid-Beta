package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;
public final class jm6 extends LinearLayout {
    public pib a;
    Path b;
    public final nm6 c;

    public jm6(nm6 nm6Var, Context context) {
        super(context);
        this.c = nm6Var;
        this.b = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.c.a) {
            this.b.rewind();
            RectF rectF = cn.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.b.addRoundRect(rectF, cn.M(13.0f), cn.M(13.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            pib pibVar = this.a;
            if (pibVar == null) {
                pibVar = new pib(1, 250);
                this.a = pibVar;
            }
            pibVar.f(0, 0, getWidth(), getHeight());
            pib pibVar2 = this.a;
            pibVar2.h = 30.0f;
            pibVar2.d();
            this.a.b(canvas, -1, 0.85f);
            invalidate();
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
