package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class er2 extends FrameLayout {
    public final gn a;
    public float b;
    private final Path c;
    public final ir2 d;

    public er2(ir2 ir2Var, Context context) {
        super(context);
        this.d = ir2Var;
        this.a = new gn(250L, this, f73.h);
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ir2 ir2Var = this.d;
        View[] viewPages = ir2Var.j1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                gr2 gr2Var = (gr2) view;
                this.b = (gr2Var.b() * Utilities.i(1.0f - Math.abs(gr2Var.getTranslationX() / gr2Var.getMeasuredWidth()), 1.0f, 0.0f)) + this.b;
                if (gr2Var.getVisibility() == 0) {
                    gr2Var.c();
                }
            }
        }
        if (this.b <= bm.m) {
            f = 1.0f;
        }
        float e = this.a.e(false, f);
        float max = (Math.max(bm.m, this.b) - (bm.m * e)) - (bm.M(10.0f) * Math.max(ir2Var.h1.e, ir2Var.i1.e));
        this.b = max;
        RectF rectF = bm.P;
        rectF.set(ir2Var.s0, max, getWidth() - ir2Var.s0, bm.M(8.0f) + getHeight());
        float X1 = bm.X1(e, bm.M(14.0f), 0);
        canvas.drawRoundRect(rectF, X1, X1, ir2Var.F1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, X1, X1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < this.b) {
            this.d.dismiss();
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), 1073741824));
    }
}
