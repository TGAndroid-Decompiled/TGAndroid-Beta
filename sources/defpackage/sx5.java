package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class sx5 extends FrameLayout {
    public final rm0 a;
    private final Path b;
    public final RectF c;
    public float d;
    public final ux5 e;

    public sx5(ux5 ux5Var, Context context) {
        super(context);
        this.e = ux5Var;
        this.b = new Path();
        this.c = new RectF();
        this.d = -1.0f;
        rm0 c = ux5Var.getBaseSimpleGlass().c.c(this, null, false);
        c.q(o2e.l(ux5Var.getResourceProvider()));
        c.r(am.M(6.0f));
        this.a = c;
        setWillNotDraw(false);
        addView(ux5Var.e, b1f.c(-1.0f, -1));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f = this.e.a.f;
        if (f < 1.0f) {
            return;
        }
        float min = Math.min(1.0f, f / am.M(44.0f));
        float M = (1.0f - min) * am.M(24.0f);
        RectF rectF = this.c;
        rectF.set(M, 0.0f, getWidth() - M, f);
        float min2 = Math.min(f / 2.0f, am.M(22.0f));
        int i = (Math.abs(min2 - this.d) > 0.5f ? 1 : (Math.abs(min2 - this.d) == 0.5f ? 0 : -1));
        rm0 rm0Var = this.a;
        if (i > 0) {
            this.d = min2;
            rm0Var.s(min2);
        }
        int M2 = am.M(6.0f);
        rm0Var.setBounds(((int) rectF.left) - M2, ((int) rectF.top) - M2, ((int) rectF.right) + M2, ((int) rectF.bottom) + M2);
        rm0Var.setAlpha((int) (min * 255.0f));
        rm0Var.draw(canvas);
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
