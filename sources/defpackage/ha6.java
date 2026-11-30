package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;
public final class ha6 extends LinearLayout {
    public m2b a;
    Path b;
    public final la6 c;

    public ha6(la6 la6Var, Context context) {
        super(context);
        this.c = la6Var;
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
            m2b m2bVar = this.a;
            if (m2bVar == null) {
                m2bVar = new m2b(1, 250);
                this.a = m2bVar;
            }
            m2bVar.f(0, 0, getWidth(), getHeight());
            m2b m2bVar2 = this.a;
            m2bVar2.h = 30.0f;
            m2bVar2.d();
            this.a.b(canvas, -1, 0.85f);
            invalidate();
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
