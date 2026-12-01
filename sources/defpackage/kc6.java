package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;
public final class kc6 extends LinearLayout {
    public w4b a;
    Path b;
    public final oc6 c;

    public kc6(oc6 oc6Var, Context context) {
        super(context);
        this.c = oc6Var;
        this.b = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.c.a) {
            this.b.rewind();
            RectF rectF = gl.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.b.addRoundRect(rectF, gl.M(13.0f), gl.M(13.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            w4b w4bVar = this.a;
            if (w4bVar == null) {
                w4bVar = new w4b(1, 250);
                this.a = w4bVar;
            }
            w4bVar.f(0, 0, getWidth(), getHeight());
            w4b w4bVar2 = this.a;
            w4bVar2.h = 30.0f;
            w4bVar2.d();
            this.a.b(canvas, -1, 0.85f);
            invalidate();
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
