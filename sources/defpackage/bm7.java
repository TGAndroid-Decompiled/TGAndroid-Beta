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
public final class bm7 extends FrameLayout {
    public final lm a;
    public final Paint b;
    private final Path c;
    public float d;
    public final dm7 e;

    public bm7(dm7 dm7Var, Context context) {
        super(context);
        this.e = dm7Var;
        this.a = new lm(250L, this, t43.h);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Path();
        setWillNotDraw(false);
        paint.setColor(pqb.v0(pqb.h5, dm7Var.J0));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int v0;
        float f;
        dm7 dm7Var = this.e;
        Integer num = dm7Var.p1;
        if (num != null) {
            v0 = num.intValue();
        } else {
            v0 = pqb.v0(pqb.h5, dm7Var.J0);
        }
        Paint paint = this.b;
        paint.setColor(v0);
        View[] viewPages = dm7Var.l1.getViewPages();
        float f2 = 0.0f;
        this.d = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                float i = Utilities.i(1.0f - Math.abs(view.getTranslationX() / Math.max(1, view.getMeasuredWidth())), 1.0f, 0.0f);
                float f3 = this.d;
                if (view instanceof cm7) {
                    cm7 cm7Var = (cm7) view;
                    f = Math.max(0.0f, cm7Var.getHeight() - cm7Var.a.getMeasuredHeight());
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
        rectF.set(dm7Var.u0, max, getWidth() - dm7Var.u0, gl.M(8.0f) + getHeight());
        float V1 = gl.V1(e, gl.M(14.0f), 0);
        canvas.drawRoundRect(rectF, V1, V1, paint);
        if (dm7Var.F != null) {
            dm7Var.F.setTranslationY(Math.max((dm7Var.b.getY() + this.d) + dm7Var.t0, dm7Var.F.getHeight() + (gl.M(56.0f) + gl.m)) - dm7Var.F.getBottom());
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
        dm7 dm7Var = this.e;
        FrameLayout frameLayout = dm7Var.o1;
        if (frameLayout != null) {
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0);
            i3 = dm7Var.o1.getMeasuredHeight();
        } else {
            i3 = 0;
        }
        dm7Var.l1.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(0, size2 - i3), 1073741824));
        setMeasuredDimension(size, size2);
    }
}
