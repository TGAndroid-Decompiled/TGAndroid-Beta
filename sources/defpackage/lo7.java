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
public final class lo7 extends FrameLayout {
    public final un a;
    public final Paint b;
    private final Path c;
    public float d;
    public final no7 e;

    public lo7(no7 no7Var, Context context) {
        super(context);
        this.e = no7Var;
        this.a = new un(250L, this, t43.h);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Path();
        setWillNotDraw(false);
        paint.setColor(ave.u0(ave.b5, no7Var.K0));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int u0;
        float f;
        no7 no7Var = this.e;
        Integer num = no7Var.o1;
        if (num != null) {
            u0 = num.intValue();
        } else {
            u0 = ave.u0(ave.b5, no7Var.K0);
        }
        Paint paint = this.b;
        paint.setColor(u0);
        View[] viewPages = no7Var.k1.getViewPages();
        float f2 = 0.0f;
        this.d = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                float i = Utilities.i(1.0f - Math.abs(view.getTranslationX() / Math.max(1, view.getMeasuredWidth())), 1.0f, 0.0f);
                float f3 = this.d;
                if (view instanceof mo7) {
                    mo7 mo7Var = (mo7) view;
                    f = Math.max(0.0f, mo7Var.getHeight() - mo7Var.a.getMeasuredHeight());
                } else {
                    f = 0.0f;
                }
                this.d = (f * i) + f3;
                view.getVisibility();
            }
        }
        if (this.d <= pm.m) {
            f2 = 1.0f;
        }
        float f4 = this.a.f(false, f2);
        float max = Math.max(pm.m, this.d) - (pm.m * f4);
        this.d = max;
        RectF rectF = pm.P;
        rectF.set(no7Var.v0, max, getWidth() - no7Var.v0, pm.M(8.0f) + getHeight());
        float Y1 = pm.Y1(f4, pm.M(14.0f), 0);
        canvas.drawRoundRect(rectF, Y1, Y1, paint);
        if (no7Var.H != null) {
            no7Var.H.setTranslationY(Math.max((no7Var.b.getY() + this.d) + no7Var.u0, no7Var.H.getHeight() + (pm.M(56.0f) + pm.m)) - no7Var.H.getBottom());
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
        no7 no7Var = this.e;
        FrameLayout frameLayout = no7Var.n1;
        if (frameLayout != null) {
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0);
            i3 = no7Var.n1.getMeasuredHeight();
        } else {
            i3 = 0;
        }
        no7Var.k1.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(0, size2 - i3), 1073741824));
        setMeasuredDimension(size, size2);
    }
}
