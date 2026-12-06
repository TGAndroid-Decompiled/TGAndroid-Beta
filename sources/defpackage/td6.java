package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.LinearLayout;
public final class td6 extends LinearLayout {
    public n7b a;
    Path b;
    public final yd6 c;

    public td6(yd6 yd6Var, Context context) {
        super(context);
        this.c = yd6Var;
        this.b = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        if (this.c.a) {
            this.b.rewind();
            RectF rectF = ul.P;
            rectF.set(0.0f, 0.0f, getWidth(), getHeight());
            this.b.addRoundRect(rectF, ul.M(13.0f), ul.M(13.0f), Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            n7b n7bVar = this.a;
            if (n7bVar == null) {
                n7bVar = new n7b(1, 250);
                this.a = n7bVar;
            }
            n7bVar.f(0, 0, getWidth(), getHeight());
            n7b n7bVar2 = this.a;
            n7bVar2.h = 30.0f;
            n7bVar2.d();
            this.a.b(canvas, -1, 0.85f);
            invalidate();
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
