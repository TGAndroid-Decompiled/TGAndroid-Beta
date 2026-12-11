package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class s00 extends u25 {
    Path A0;
    public final v00 B0;
    public final RectF y0;
    public final RectF z0;

    public s00(v00 v00Var, Context context, int i, ewb ewbVar) {
        super(i, ewbVar, context);
        this.B0 = v00Var;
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
        v00 v00Var = this.B0;
        q00 q00Var = v00Var.R1;
        boolean drawChild = super.drawChild(canvas, view, j);
        FrameLayout frameLayout = this.d;
        if (view == frameLayout) {
            FrameLayout frameLayout2 = q00Var.b;
            p00 p00Var = v00Var.P1;
            RectF rectF = this.y0;
            if (frc.c(frameLayout2, p00Var, rectF)) {
                RectF rectF2 = this.z0;
                if (!frc.c(frameLayout, this, rectF2)) {
                    return true;
                }
                float centerX = rectF2.centerX() - am.M(40.0f);
                float centerY = rectF2.centerY() - am.M(40.0f);
                if (!rectF.isEmpty()) {
                    canvas.save();
                    canvas.clipPath(this.A0);
                    canvas.scale(0.6f, 0.6f, rectF2.centerX(), rectF2.centerY());
                    float centerX2 = rectF2.centerX() - (q00Var.getWidth() / 2.0f);
                    gp9.n(q00Var.getHeight(), 2.0f, rectF2.centerY(), centerX2, canvas);
                    q00Var.b(q00Var.getWidth() / 2.0f, am.M(104.0f), q00Var.getWidth(), q00Var.getHeight(), canvas);
                    q00Var.c(q00Var.getWidth() / 2.0f, am.M(104.0f), q00Var.getWidth(), q00Var.getHeight(), canvas);
                    canvas.restore();
                    canvas.save();
                    canvas.translate(centerX, centerY);
                    canvas.scale(am.M(80.0f) / rectF.width(), am.M(80.0f) / rectF.height());
                    q00Var.b.draw(canvas);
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
        rectF.inset(am.M(3.33f), am.M(4.0f));
        this.A0.addRoundRect(rectF, am.M(11.0f), am.M(11.0f), Path.Direction.CW);
    }
}
