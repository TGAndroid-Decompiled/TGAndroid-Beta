package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class ae0 extends FrameLayout {
    private Path a;
    public final Paint b;
    public final ie0 c;

    public ae0(ie0 ie0Var, Activity activity) {
        super(activity);
        this.c = ie0Var;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Paint paint = this.b;
        d7c.m(paint);
        paint.setColor(d7c.u0(d7c.A8, this.c.getResourceProvider()));
        paint.setAlpha((int) (getAlpha() * 255.0f));
        RectF rectF = cn.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        this.a.rewind();
        this.a.addRoundRect(rectF, cn.M(12.0f), cn.M(12.0f), Path.Direction.CW);
        canvas.drawPath(this.a, paint);
        super.dispatchDraw(canvas);
    }
}
