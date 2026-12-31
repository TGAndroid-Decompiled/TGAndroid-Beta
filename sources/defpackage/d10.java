package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class d10 extends x15 {
    public final RectF B0;
    public final RectF C0;
    Path D0;
    public final g10 E0;

    public d10(g10 g10Var, Context context, int i, wue wueVar) {
        super(i, wueVar, context);
        this.E0 = g10Var;
        this.B0 = new RectF();
        this.C0 = new RectF();
        this.D0 = new Path();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        g10 g10Var = this.E0;
        c10 c10Var = g10Var.U1;
        boolean drawChild = super.drawChild(canvas, view, j);
        FrameLayout frameLayout = this.d;
        if (view == frameLayout) {
            FrameLayout frameLayout2 = c10Var.b;
            b10 b10Var = g10Var.S1;
            RectF rectF = this.B0;
            if (xrf.c(frameLayout2, b10Var, rectF)) {
                RectF rectF2 = this.C0;
                if (!xrf.c(frameLayout, this, rectF2)) {
                    return true;
                }
                float centerX = rectF2.centerX() - pm.M(40.0f);
                float centerY = rectF2.centerY() - pm.M(40.0f);
                if (!rectF.isEmpty()) {
                    canvas.save();
                    canvas.clipPath(this.D0);
                    canvas.scale(0.6f, 0.6f, rectF2.centerX(), rectF2.centerY());
                    float centerX2 = rectF2.centerX() - (c10Var.getWidth() / 2.0f);
                    loa.r(c10Var.getHeight(), 2.0f, rectF2.centerY(), centerX2, canvas);
                    c10Var.b(c10Var.getWidth() / 2.0f, pm.M(104.0f), c10Var.getWidth(), c10Var.getHeight(), canvas);
                    c10Var.c(c10Var.getWidth() / 2.0f, pm.M(104.0f), c10Var.getWidth(), c10Var.getHeight(), canvas);
                    canvas.restore();
                    canvas.save();
                    canvas.translate(centerX, centerY);
                    canvas.scale(pm.M(80.0f) / rectF.width(), pm.M(80.0f) / rectF.height());
                    c10Var.b.draw(canvas);
                    canvas.restore();
                }
            } else {
                return true;
            }
        }
        return drawChild;
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.D0.rewind();
        RectF rectF = this.B0;
        rectF.set(0.0f, 0.0f, i, i2);
        rectF.inset(pm.M(3.33f), pm.M(4.0f));
        this.D0.addRoundRect(rectF, pm.M(11.0f), pm.M(11.0f), Path.Direction.CW);
    }
}
