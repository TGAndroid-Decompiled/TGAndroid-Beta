package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class js2 extends FrameLayout {
    public final hn a;
    public float b;
    private final Path c;
    public final ns2 d;

    public js2(ns2 ns2Var, Context context) {
        super(context);
        this.d = ns2Var;
        this.a = new hn(250L, this, i83.h);
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        ns2 ns2Var = this.d;
        View[] viewPages = ns2Var.m1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                ls2 ls2Var = (ls2) view;
                this.b = (ls2Var.b() * Utilities.i(1.0f - Math.abs(ls2Var.getTranslationX() / ls2Var.getMeasuredWidth()), 1.0f, 0.0f)) + this.b;
                if (ls2Var.getVisibility() == 0) {
                    ls2Var.c();
                }
            }
        }
        if (this.b <= cm.m) {
            f = 1.0f;
        }
        float e = this.a.e(false, f);
        float max = (Math.max(cm.m, this.b) - (cm.m * e)) - (cm.M(10.0f) * Math.max(ns2Var.k1.e, ns2Var.l1.e));
        this.b = max;
        RectF rectF = cm.P;
        rectF.set(ns2Var.v0, max, getWidth() - ns2Var.v0, cm.M(8.0f) + getHeight());
        float X1 = cm.X1(e, cm.M(14.0f), 0);
        canvas.drawRoundRect(rectF, X1, X1, ns2Var.I1);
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
