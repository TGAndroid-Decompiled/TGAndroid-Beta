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
public final class hy7 extends FrameLayout {
    public final io a;
    public final Paint b;
    private final Path c;
    public float d;
    public final jy7 e;

    public hy7(jy7 jy7Var, Context context) {
        super(context);
        this.e = jy7Var;
        this.a = new io(250L, this, k93.h);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Path();
        setWillNotDraw(false);
        paint.setColor(d7c.u0(d7c.b5, jy7Var.K0));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int u0;
        float f;
        jy7 jy7Var = this.e;
        Integer num = jy7Var.o1;
        if (num != null) {
            u0 = num.intValue();
        } else {
            u0 = d7c.u0(d7c.b5, jy7Var.K0);
        }
        Paint paint = this.b;
        paint.setColor(u0);
        View[] viewPages = jy7Var.k1.getViewPages();
        float f2 = 0.0f;
        this.d = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                float i = Utilities.i(1.0f - Math.abs(view.getTranslationX() / Math.max(1, view.getMeasuredWidth())), 1.0f, 0.0f);
                float f3 = this.d;
                if (view instanceof iy7) {
                    iy7 iy7Var = (iy7) view;
                    f = Math.max(0.0f, iy7Var.getHeight() - iy7Var.a.getMeasuredHeight());
                } else {
                    f = 0.0f;
                }
                this.d = (f * i) + f3;
                view.getVisibility();
            }
        }
        if (this.d <= cn.m) {
            f2 = 1.0f;
        }
        float f4 = this.a.f(false, f2);
        float max = Math.max(cn.m, this.d) - (cn.m * f4);
        this.d = max;
        RectF rectF = cn.P;
        rectF.set(jy7Var.v0, max, getWidth() - jy7Var.v0, cn.M(8.0f) + getHeight());
        float Y1 = cn.Y1(f4, cn.M(14.0f), 0);
        canvas.drawRoundRect(rectF, Y1, Y1, paint);
        if (jy7Var.H != null) {
            jy7Var.H.setTranslationY(Math.max((jy7Var.b.getY() + this.d) + jy7Var.u0, jy7Var.H.getHeight() + (cn.M(56.0f) + cn.m)) - jy7Var.H.getBottom());
        }
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, Y1, Y1, Path.Direction.CW);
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
        jy7 jy7Var = this.e;
        FrameLayout frameLayout = jy7Var.n1;
        if (frameLayout != null) {
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0);
            i3 = jy7Var.n1.getMeasuredHeight();
        } else {
            i3 = 0;
        }
        jy7Var.k1.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(0, size2 - i3), 1073741824));
        setMeasuredDimension(size, size2);
    }
}
