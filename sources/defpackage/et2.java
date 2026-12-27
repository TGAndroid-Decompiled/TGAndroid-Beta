package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class et2 extends FrameLayout {
    public final go a;
    public float b;
    private final Path c;
    public final it2 d;

    public et2(it2 it2Var, Context context) {
        super(context);
        this.d = it2Var;
        this.a = new go(250L, this, d93.h);
        this.c = new Path();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        it2 it2Var = this.d;
        View[] viewPages = it2Var.m1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                gt2 gt2Var = (gt2) view;
                this.b = (gt2Var.b() * Utilities.i(1.0f - Math.abs(gt2Var.getTranslationX() / gt2Var.getMeasuredWidth()), 1.0f, 0.0f)) + this.b;
                if (gt2Var.getVisibility() == 0) {
                    gt2Var.c();
                }
            }
        }
        if (this.b <= an.m) {
            f = 1.0f;
        }
        float f2 = this.a.f(false, f);
        float max = (Math.max(an.m, this.b) - (an.m * f2)) - (an.M(10.0f) * Math.max(it2Var.k1.e, it2Var.l1.e));
        this.b = max;
        RectF rectF = an.P;
        rectF.set(it2Var.v0, max, getWidth() - it2Var.v0, an.M(8.0f) + getHeight());
        float Y1 = an.Y1(f2, an.M(14.0f), 0);
        canvas.drawRoundRect(rectF, Y1, Y1, it2Var.I1);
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
