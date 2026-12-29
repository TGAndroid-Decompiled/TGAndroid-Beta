package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
public final class i10 extends q45 {
    public final RectF B0;
    public final RectF C0;
    Path D0;
    public final l10 E0;

    public i10(l10 l10Var, Context context, int i, ule uleVar) {
        super(i, uleVar, context);
        this.E0 = l10Var;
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
        l10 l10Var = this.E0;
        g10 g10Var = l10Var.U1;
        boolean drawChild = super.drawChild(canvas, view, j);
        FrameLayout frameLayout = this.d;
        if (view == frameLayout) {
            FrameLayout frameLayout2 = g10Var.b;
            f10 f10Var = l10Var.S1;
            RectF rectF = this.B0;
            if (tjf.c(frameLayout2, f10Var, rectF)) {
                RectF rectF2 = this.C0;
                if (!tjf.c(frameLayout, this, rectF2)) {
                    return true;
                }
                float centerX = rectF2.centerX() - nm.M(40.0f);
                float centerY = rectF2.centerY() - nm.M(40.0f);
                if (!rectF.isEmpty()) {
                    canvas.save();
                    canvas.clipPath(this.D0);
                    canvas.scale(0.6f, 0.6f, rectF2.centerX(), rectF2.centerY());
                    float centerX2 = rectF2.centerX() - (g10Var.getWidth() / 2.0f);
                    y69.m(g10Var.getHeight(), 2.0f, rectF2.centerY(), centerX2, canvas);
                    g10Var.b(g10Var.getWidth() / 2.0f, nm.M(104.0f), g10Var.getWidth(), g10Var.getHeight(), canvas);
                    g10Var.c(g10Var.getWidth() / 2.0f, nm.M(104.0f), g10Var.getWidth(), g10Var.getHeight(), canvas);
                    canvas.restore();
                    canvas.save();
                    canvas.translate(centerX, centerY);
                    canvas.scale(nm.M(80.0f) / rectF.width(), nm.M(80.0f) / rectF.height());
                    g10Var.b.draw(canvas);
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
        rectF.inset(nm.M(3.33f), nm.M(4.0f));
        this.D0.addRoundRect(rectF, nm.M(11.0f), nm.M(11.0f), Path.Direction.CW);
    }
}
