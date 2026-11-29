package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;
public final class db6 extends LinearLayout {
    public s2b a;
    Path b;
    public final hb6 c;

    public db6(hb6 hb6Var, Context context) {
        super(context);
        this.c = hb6Var;
        this.b = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.c.a) {
            this.b.rewind();
            RectF rectF = hm.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.b.addRoundRect(rectF, hm.L(13.0f), hm.L(13.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            s2b s2bVar = this.a;
            if (s2bVar == null) {
                s2bVar = new s2b(1, 250);
                this.a = s2bVar;
            }
            s2bVar.f(0, 0, getWidth(), getHeight());
            s2b s2bVar2 = this.a;
            s2bVar2.h = 30.0f;
            s2bVar2.d();
            this.a.b(canvas, -1, 0.85f);
            invalidate();
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
