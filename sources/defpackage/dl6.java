package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;
public final class dl6 extends LinearLayout {
    public qhb a;
    Path b;
    public final hl6 c;

    public dl6(hl6 hl6Var, Context context) {
        super(context);
        this.c = hl6Var;
        this.b = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.c.a) {
            this.b.rewind();
            RectF rectF = cm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.b.addRoundRect(rectF, cm.M(13.0f), cm.M(13.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            qhb qhbVar = this.a;
            if (qhbVar == null) {
                qhbVar = new qhb(1, 250);
                this.a = qhbVar;
            }
            qhbVar.f(0, 0, getWidth(), getHeight());
            qhb qhbVar2 = this.a;
            qhbVar2.h = 30.0f;
            qhbVar2.d();
            this.a.b(canvas, -1, 0.85f);
            invalidate();
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
