package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;
public final class lg6 extends LinearLayout {
    public qbb a;
    Path b;
    public final pg6 c;

    public lg6(pg6 pg6Var, Context context) {
        super(context);
        this.c = pg6Var;
        this.b = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.c.a) {
            this.b.rewind();
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.b.addRoundRect(rectF, bm.M(13.0f), bm.M(13.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            qbb qbbVar = this.a;
            if (qbbVar == null) {
                qbbVar = new qbb(1, 250);
                this.a = qbbVar;
            }
            qbbVar.f(0, 0, getWidth(), getHeight());
            qbb qbbVar2 = this.a;
            qbbVar2.h = 30.0f;
            qbbVar2.d();
            this.a.b(canvas, -1, 0.85f);
            invalidate();
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
