package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.FrameLayout;
public final class jc0 extends FrameLayout {
    private Path a;
    public final Paint b;
    public final rc0 c;

    public jc0(rc0 rc0Var, Activity activity) {
        super(activity);
        this.c = rc0Var;
        this.a = new Path();
        this.b = new Paint(1);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Paint paint = this.b;
        svb.m(paint);
        paint.setColor(svb.w0(svb.G8, this.c.getResourceProvider()));
        paint.setAlpha((int) (getAlpha() * 255.0f));
        RectF rectF = ul.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        this.a.rewind();
        this.a.addRoundRect(rectF, ul.M(12.0f), ul.M(12.0f), Path.Direction.CW);
        canvas.drawPath(this.a, paint);
        super.dispatchDraw(canvas);
    }
}
