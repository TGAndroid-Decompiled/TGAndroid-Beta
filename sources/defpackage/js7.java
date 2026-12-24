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
public final class js7 extends FrameLayout {
    public final gn a;
    public final Paint b;
    private final Path c;
    public float d;
    public final ls7 e;

    public js7(ls7 ls7Var, Context context) {
        super(context);
        this.e = ls7Var;
        this.a = new gn(250L, this, a73.h);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Path();
        setWillNotDraw(false);
        paint.setColor(p0c.u0(p0c.b5, ls7Var.H0));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int u0;
        float f;
        ls7 ls7Var = this.e;
        Integer num = ls7Var.l1;
        if (num != null) {
            u0 = num.intValue();
        } else {
            u0 = p0c.u0(p0c.b5, ls7Var.H0);
        }
        Paint paint = this.b;
        paint.setColor(u0);
        View[] viewPages = ls7Var.h1.getViewPages();
        float f2 = 0.0f;
        this.d = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                float i = Utilities.i(1.0f - Math.abs(view.getTranslationX() / Math.max(1, view.getMeasuredWidth())), 1.0f, 0.0f);
                float f3 = this.d;
                if (view instanceof ks7) {
                    ks7 ks7Var = (ks7) view;
                    f = Math.max(0.0f, ks7Var.getHeight() - ks7Var.a.getMeasuredHeight());
                } else {
                    f = 0.0f;
                }
                this.d = (f * i) + f3;
                view.getVisibility();
            }
        }
        if (this.d <= bm.m) {
            f2 = 1.0f;
        }
        float f4 = this.a.f(false, f2);
        float max = Math.max(bm.m, this.d) - (bm.m * f4);
        this.d = max;
        RectF rectF = bm.P;
        rectF.set(ls7Var.s0, max, getWidth() - ls7Var.s0, bm.M(8.0f) + getHeight());
        float Y1 = bm.Y1(f4, bm.M(14.0f), 0);
        canvas.drawRoundRect(rectF, Y1, Y1, paint);
        if (ls7Var.E != null) {
            ls7Var.E.setTranslationY(Math.max((ls7Var.b.getY() + this.d) + ls7Var.r0, ls7Var.E.getHeight() + (bm.M(56.0f) + bm.m)) - ls7Var.E.getBottom());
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
        ls7 ls7Var = this.e;
        FrameLayout frameLayout = ls7Var.k1;
        if (frameLayout != null) {
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0);
            i3 = ls7Var.k1.getMeasuredHeight();
        } else {
            i3 = 0;
        }
        ls7Var.h1.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(0, size2 - i3), 1073741824));
        setMeasuredDimension(size, size2);
    }
}
