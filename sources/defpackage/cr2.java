package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class cr2 extends FrameLayout {
    public final gn a;
    public float b;
    private final Path c;
    public final gr2 d;

    public cr2(gr2 gr2Var, Context context) {
        super(context);
        this.d = gr2Var;
        this.a = new gn(250L, this, a73.h);
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        gr2 gr2Var = this.d;
        View[] viewPages = gr2Var.j1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                er2 er2Var = (er2) view;
                this.b = (er2Var.b() * Utilities.i(1.0f - Math.abs(er2Var.getTranslationX() / er2Var.getMeasuredWidth()), 1.0f, 0.0f)) + this.b;
                if (er2Var.getVisibility() == 0) {
                    er2Var.c();
                }
            }
        }
        if (this.b <= bm.m) {
            f = 1.0f;
        }
        float f2 = this.a.f(false, f);
        float max = (Math.max(bm.m, this.b) - (bm.m * f2)) - (bm.M(10.0f) * Math.max(gr2Var.h1.e, gr2Var.i1.e));
        this.b = max;
        RectF rectF = bm.P;
        rectF.set(gr2Var.s0, max, getWidth() - gr2Var.s0, bm.M(8.0f) + getHeight());
        float Y1 = bm.Y1(f2, bm.M(14.0f), 0);
        canvas.drawRoundRect(rectF, Y1, Y1, gr2Var.F1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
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
