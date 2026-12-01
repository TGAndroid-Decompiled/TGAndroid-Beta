package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;
public final class jc6 extends LinearLayout {
    public t4b a;
    Path b;
    public final nc6 c;

    public jc6(nc6 nc6Var, Context context) {
        super(context);
        this.c = nc6Var;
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
            t4b t4bVar = this.a;
            if (t4bVar == null) {
                t4bVar = new t4b(1, 250);
                this.a = t4bVar;
            }
            t4bVar.f(0, 0, getWidth(), getHeight());
            t4b t4bVar2 = this.a;
            t4bVar2.h = 30.0f;
            t4bVar2.d();
            this.a.b(canvas, -1, 0.85f);
            invalidate();
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
