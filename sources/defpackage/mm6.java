package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;
public final class mm6 extends LinearLayout {
    public ojb a;
    Path b;
    public final qm6 c;

    public mm6(qm6 qm6Var, Context context) {
        super(context);
        this.c = qm6Var;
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
            ojb ojbVar = this.a;
            if (ojbVar == null) {
                ojbVar = new ojb(1, 250);
                this.a = ojbVar;
            }
            ojbVar.f(0, 0, getWidth(), getHeight());
            ojb ojbVar2 = this.a;
            ojbVar2.h = 30.0f;
            ojbVar2.d();
            this.a.b(canvas, -1, 0.85f);
            invalidate();
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
