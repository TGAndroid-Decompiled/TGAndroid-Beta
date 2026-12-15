package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class t00 extends m35 {
    Path A0;
    public final w00 B0;
    public final RectF y0;
    public final RectF z0;

    public t00(w00 w00Var, Context context, int i, cyb cybVar) {
        super(i, cybVar, context);
        this.B0 = w00Var;
        this.y0 = new RectF();
        this.z0 = new RectF();
        this.A0 = new Path();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        w00 w00Var = this.B0;
        r00 r00Var = w00Var.R1;
        boolean drawChild = super.drawChild(canvas, view, j);
        FrameLayout frameLayout = this.d;
        if (view == frameLayout) {
            FrameLayout frameLayout2 = r00Var.b;
            q00 q00Var = w00Var.P1;
            RectF rectF = this.y0;
            if (ktc.c(frameLayout2, q00Var, rectF)) {
                RectF rectF2 = this.z0;
                if (!ktc.c(frameLayout, this, rectF2)) {
                    return true;
                }
                float centerX = rectF2.centerX() - bm.M(40.0f);
                float centerY = rectF2.centerY() - bm.M(40.0f);
                if (!rectF.isEmpty()) {
                    canvas.save();
                    canvas.clipPath(this.A0);
                    canvas.scale(0.6f, 0.6f, rectF2.centerX(), rectF2.centerY());
                    float centerX2 = rectF2.centerX() - (r00Var.getWidth() / 2.0f);
                    ss9.m(r00Var.getHeight(), 2.0f, rectF2.centerY(), centerX2, canvas);
                    r00Var.b(r00Var.getWidth() / 2.0f, bm.M(104.0f), r00Var.getWidth(), r00Var.getHeight(), canvas);
                    r00Var.c(r00Var.getWidth() / 2.0f, bm.M(104.0f), r00Var.getWidth(), r00Var.getHeight(), canvas);
                    canvas.restore();
                    canvas.save();
                    canvas.translate(centerX, centerY);
                    canvas.scale(bm.M(80.0f) / rectF.width(), bm.M(80.0f) / rectF.height());
                    r00Var.b.draw(canvas);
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
        this.A0.rewind();
        RectF rectF = this.y0;
        rectF.set(0.0f, 0.0f, i, i2);
        rectF.inset(bm.M(3.33f), bm.M(4.0f));
        this.A0.addRoundRect(rectF, bm.M(11.0f), bm.M(11.0f), Path.Direction.CW);
    }
}
