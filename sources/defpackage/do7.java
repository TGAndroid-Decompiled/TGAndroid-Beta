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
public final class do7 extends FrameLayout {
    public final lm a;
    public final Paint b;
    private final Path c;
    public float d;
    public final fo7 e;

    public do7(fo7 fo7Var, Context context) {
        super(context);
        this.e = fo7Var;
        this.a = new lm(250L, this, q53.h);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Path();
        setWillNotDraw(false);
        paint.setColor(ctb.v0(ctb.h5, fo7Var.H0));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int v0;
        float f;
        fo7 fo7Var = this.e;
        Integer num = fo7Var.l1;
        if (num != null) {
            v0 = num.intValue();
        } else {
            v0 = ctb.v0(ctb.h5, fo7Var.H0);
        }
        Paint paint = this.b;
        paint.setColor(v0);
        View[] viewPages = fo7Var.h1.getViewPages();
        float f2 = 0.0f;
        this.d = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                float i = Utilities.i(1.0f - Math.abs(view.getTranslationX() / Math.max(1, view.getMeasuredWidth())), 1.0f, 0.0f);
                float f3 = this.d;
                if (view instanceof eo7) {
                    eo7 eo7Var = (eo7) view;
                    f = Math.max(0.0f, eo7Var.getHeight() - eo7Var.a.getMeasuredHeight());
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
        rectF.set(fo7Var.s0, max, getWidth() - fo7Var.s0, gl.M(8.0f) + getHeight());
        float V1 = gl.V1(e, gl.M(14.0f), 0);
        canvas.drawRoundRect(rectF, V1, V1, paint);
        if (fo7Var.E != null) {
            fo7Var.E.setTranslationY(Math.max((fo7Var.b.getY() + this.d) + fo7Var.r0, fo7Var.E.getHeight() + (gl.M(56.0f) + gl.m)) - fo7Var.E.getBottom());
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
        fo7 fo7Var = this.e;
        FrameLayout frameLayout = fo7Var.k1;
        if (frameLayout != null) {
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0);
            i3 = fo7Var.k1.getMeasuredHeight();
        } else {
            i3 = 0;
        }
        fo7Var.h1.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(0, size2 - i3), 1073741824));
        setMeasuredDimension(size, size2);
    }
}
