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
public final class co7 extends FrameLayout {
    public final lm a;
    public final Paint b;
    private final Path c;
    public float d;
    public final eo7 e;

    public co7(eo7 eo7Var, Context context) {
        super(context);
        this.e = eo7Var;
        this.a = new lm(250L, this, q53.h);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Path();
        setWillNotDraw(false);
        paint.setColor(zsb.v0(zsb.h5, eo7Var.H0));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int v0;
        float f;
        eo7 eo7Var = this.e;
        Integer num = eo7Var.l1;
        if (num != null) {
            v0 = num.intValue();
        } else {
            v0 = zsb.v0(zsb.h5, eo7Var.H0);
        }
        Paint paint = this.b;
        paint.setColor(v0);
        View[] viewPages = eo7Var.h1.getViewPages();
        float f2 = 0.0f;
        this.d = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                float i = Utilities.i(1.0f - Math.abs(view.getTranslationX() / Math.max(1, view.getMeasuredWidth())), 1.0f, 0.0f);
                float f3 = this.d;
                if (view instanceof do7) {
                    do7 do7Var = (do7) view;
                    f = Math.max(0.0f, do7Var.getHeight() - do7Var.a.getMeasuredHeight());
                } else {
                    f = 0.0f;
                }
                this.d = (f * i) + f3;
                view.getVisibility();
            }
        }
        if (this.d <= gl.m) {
            f2 = 1.0f;
        }
        float e = this.a.e(false, f2);
        float max = Math.max(gl.m, this.d) - (gl.m * e);
        this.d = max;
        RectF rectF = gl.P;
        rectF.set(eo7Var.s0, max, getWidth() - eo7Var.s0, gl.M(8.0f) + getHeight());
        float V1 = gl.V1(e, gl.M(14.0f), 0);
        canvas.drawRoundRect(rectF, V1, V1, paint);
        if (eo7Var.E != null) {
            eo7Var.E.setTranslationY(Math.max((eo7Var.b.getY() + this.d) + eo7Var.r0, eo7Var.E.getHeight() + (gl.M(56.0f) + gl.m)) - eo7Var.E.getBottom());
        }
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, V1, V1, Path.Direction.CW);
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
        eo7 eo7Var = this.e;
        FrameLayout frameLayout = eo7Var.k1;
        if (frameLayout != null) {
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0);
            i3 = eo7Var.k1.getMeasuredHeight();
        } else {
            i3 = 0;
        }
        eo7Var.h1.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(0, size2 - i3), 1073741824));
        setMeasuredDimension(size, size2);
    }
}
