package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class j00 extends k15 {
    public final m00 A0;
    public final RectF x0;
    public final RectF y0;
    Path z0;

    public j00(m00 m00Var, Context context, int i, hvb hvbVar) {
        super(i, hvbVar, context);
        this.A0 = m00Var;
        this.x0 = new RectF();
        this.y0 = new RectF();
        this.z0 = new Path();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        m00 m00Var = this.A0;
        h00 h00Var = m00Var.R1;
        boolean drawChild = super.drawChild(canvas, view, j);
        FrameLayout frameLayout = this.d;
        if (view == frameLayout) {
            FrameLayout frameLayout2 = h00Var.b;
            g00 g00Var = m00Var.P1;
            RectF rectF = this.x0;
            if (pqc.c(frameLayout2, g00Var, rectF)) {
                RectF rectF2 = this.y0;
                if (!pqc.c(frameLayout, this, rectF2)) {
                    return true;
                }
                float centerX = rectF2.centerX() - pl.M(40.0f);
                float centerY = rectF2.centerY() - pl.M(40.0f);
                if (!rectF.isEmpty()) {
                    canvas.save();
                    canvas.clipPath(this.z0);
                    canvas.scale(0.6f, 0.6f, rectF2.centerX(), rectF2.centerY());
                    float centerX2 = rectF2.centerX() - (h00Var.getWidth() / 2.0f);
                    io9.m(h00Var.getHeight(), 2.0f, rectF2.centerY(), centerX2, canvas);
                    h00Var.b(h00Var.getWidth() / 2.0f, pl.M(104.0f), h00Var.getWidth(), h00Var.getHeight(), canvas);
                    h00Var.c(h00Var.getWidth() / 2.0f, pl.M(104.0f), h00Var.getWidth(), h00Var.getHeight(), canvas);
                    canvas.restore();
                    canvas.save();
                    canvas.translate(centerX, centerY);
                    canvas.scale(pl.M(80.0f) / rectF.width(), pl.M(80.0f) / rectF.height());
                    h00Var.b.draw(canvas);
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
        this.z0.rewind();
        RectF rectF = this.x0;
        rectF.set(0.0f, 0.0f, i, i2);
        rectF.inset(pl.M(3.33f), pl.M(4.0f));
        this.z0.addRoundRect(rectF, pl.M(11.0f), pl.M(11.0f), Path.Direction.CW);
    }
}
