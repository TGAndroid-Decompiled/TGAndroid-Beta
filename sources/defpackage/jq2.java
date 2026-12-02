package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class jq2 extends FrameLayout {
    public final tm a;
    public float b;
    private final Path c;
    public final nq2 d;

    public jq2(nq2 nq2Var, Context context) {
        super(context);
        this.d = nq2Var;
        this.a = new tm(250L, this, j63.h);
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        nq2 nq2Var = this.d;
        View[] viewPages = nq2Var.j1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                lq2 lq2Var = (lq2) view;
                this.b = (lq2Var.b() * Utilities.i(1.0f - Math.abs(lq2Var.getTranslationX() / lq2Var.getMeasuredWidth()), 1.0f, 0.0f)) + this.b;
                if (lq2Var.getVisibility() == 0) {
                    lq2Var.c();
                }
            }
        }
        if (this.b <= ol.m) {
            f = 1.0f;
        }
        float e = this.a.e(false, f);
        float max = (Math.max(ol.m, this.b) - (ol.m * e)) - (ol.M(10.0f) * Math.max(nq2Var.h1.e, nq2Var.i1.e));
        this.b = max;
        RectF rectF = ol.P;
        rectF.set(nq2Var.s0, max, getWidth() - nq2Var.s0, ol.M(8.0f) + getHeight());
        float V1 = ol.V1(e, ol.M(14.0f), 0);
        canvas.drawRoundRect(rectF, V1, V1, nq2Var.F1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, V1, V1, Path.Direction.CW);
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
