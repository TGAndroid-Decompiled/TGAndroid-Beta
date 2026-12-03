package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class aw5 extends FrameLayout {
    public final gm0 a;
    private final Path b;
    public final RectF c;
    public float d;
    public final cw5 e;

    public aw5(cw5 cw5Var, Context context) {
        super(context);
        this.e = cw5Var;
        this.b = new Path();
        this.c = new RectF();
        this.d = -1.0f;
        gm0 c = cw5Var.getBaseSimpleGlass().c.c(this, null, false);
        c.q(h0e.l(cw5Var.getResourceProvider()));
        c.r(ol.M(6.0f));
        this.a = c;
        setWillNotDraw(false);
        addView(cw5Var.e, sye.c(-1.0f, -1));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f = this.e.a.f;
        if (f < 1.0f) {
            return;
        }
        float min = Math.min(1.0f, f / ol.M(44.0f));
        float M = (1.0f - min) * ol.M(24.0f);
        RectF rectF = this.c;
        rectF.set(M, 0.0f, getWidth() - M, f);
        float min2 = Math.min(f / 2.0f, ol.M(22.0f));
        int i = (Math.abs(min2 - this.d) > 0.5f ? 1 : (Math.abs(min2 - this.d) == 0.5f ? 0 : -1));
        gm0 gm0Var = this.a;
        if (i > 0) {
            this.d = min2;
            gm0Var.s(min2);
        }
        int M2 = ol.M(6.0f);
        gm0Var.setBounds(((int) rectF.left) - M2, ((int) rectF.top) - M2, ((int) rectF.right) + M2, ((int) rectF.bottom) + M2);
        gm0Var.setAlpha((int) (min * 255.0f));
        gm0Var.draw(canvas);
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
