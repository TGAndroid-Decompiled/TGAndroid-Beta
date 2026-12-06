package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class kp7 extends FrameLayout {
    public final zm a;
    public final Paint b;
    private final Path c;
    public float d;
    public final mp7 e;

    public kp7(mp7 mp7Var, Context context) {
        super(context);
        this.e = mp7Var;
        this.a = new zm(250L, this, n63.h);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Path();
        setWillNotDraw(false);
        paint.setColor(svb.w0(svb.h5, mp7Var.H0));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int w0;
        float f;
        mp7 mp7Var = this.e;
        Integer num = mp7Var.l1;
        if (num != null) {
            w0 = num.intValue();
        } else {
            w0 = svb.w0(svb.h5, mp7Var.H0);
        }
        Paint paint = this.b;
        paint.setColor(w0);
        View[] viewPages = mp7Var.h1.getViewPages();
        float f2 = 0.0f;
        this.d = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                float i = Utilities.i(1.0f - Math.abs(view.getTranslationX() / Math.max(1, view.getMeasuredWidth())), 1.0f, 0.0f);
                float f3 = this.d;
                if (view instanceof lp7) {
                    lp7 lp7Var = (lp7) view;
                    f = Math.max(0.0f, lp7Var.getHeight() - lp7Var.a.getMeasuredHeight());
                } else {
                    f = 0.0f;
                }
                this.d = (f * i) + f3;
                view.getVisibility();
            }
        }
        if (this.d <= ul.m) {
            f2 = 1.0f;
        }
        float e = this.a.e(false, f2);
        float max = Math.max(ul.m, this.d) - (ul.m * e);
        this.d = max;
        RectF rectF = ul.P;
        rectF.set(mp7Var.s0, max, getWidth() - mp7Var.s0, ul.M(8.0f) + getHeight());
        float W1 = ul.W1(e, ul.M(14.0f), 0);
        canvas.drawRoundRect(rectF, W1, W1, paint);
        if (mp7Var.E != null) {
            mp7Var.E.setTranslationY(Math.max((mp7Var.b.getY() + this.d) + mp7Var.r0, mp7Var.E.getHeight() + (ul.M(56.0f) + ul.m)) - mp7Var.E.getBottom());
        }
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, W1, W1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() < this.d) {
            this.e.dismiss();
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        mp7 mp7Var = this.e;
        FrameLayout frameLayout = mp7Var.k1;
        if (frameLayout != null) {
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0);
            i3 = mp7Var.k1.getMeasuredHeight();
        } else {
            i3 = 0;
        }
        mp7Var.h1.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(0, size2 - i3), 1073741824));
        setMeasuredDimension(size, size2);
    }
}
