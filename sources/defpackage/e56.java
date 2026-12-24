package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class e56 extends FrameLayout {
    public final io0 a;
    private final Path b;
    public final RectF c;
    public float d;
    public final g56 e;

    public e56(g56 g56Var, Context context) {
        super(context);
        this.e = g56Var;
        this.b = new Path();
        this.c = new RectF();
        this.d = -1.0f;
        io0 c = g56Var.getBaseSimpleGlass().c.c(this, null, false);
        c.q(fie.m(g56Var.getResourceProvider()));
        c.r(cn.M(6.0f));
        this.a = c;
        setWillNotDraw(false);
        addView(g56Var.e, mgf.c(-1.0f, -1));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f = this.e.a.f;
        if (f < 1.0f) {
            return;
        }
        float min = Math.min(1.0f, f / cn.M(44.0f));
        float M = (1.0f - min) * cn.M(24.0f);
        RectF rectF = this.c;
        rectF.set(M, 0.0f, getWidth() - M, f);
        float min2 = Math.min(f / 2.0f, cn.M(22.0f));
        int i = (Math.abs(min2 - this.d) > 0.5f ? 1 : (Math.abs(min2 - this.d) == 0.5f ? 0 : -1));
        io0 io0Var = this.a;
        if (i > 0) {
            this.d = min2;
            io0Var.s(min2);
        }
        int M2 = cn.M(6.0f);
        io0Var.setBounds(((int) rectF.left) - M2, ((int) rectF.top) - M2, ((int) rectF.right) + M2, ((int) rectF.bottom) + M2);
        io0Var.setAlpha((int) (min * 255.0f));
        io0Var.draw(canvas);
        canvas.save();
        this.b.rewind();
        this.b.addRoundRect(rectF, min2, min2, Path.Direction.CW);
        canvas.clipPath(this.b);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() > this.e.a.f) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.e.x, 1073741824));
    }
}
