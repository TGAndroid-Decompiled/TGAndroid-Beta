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
public final class to7 extends FrameLayout {
    public final tm a;
    public final Paint b;
    private final Path c;
    public float d;
    public final vo7 e;

    public to7(vo7 vo7Var, Context context) {
        super(context);
        this.e = vo7Var;
        this.a = new tm(250L, this, j63.h);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Path();
        setWillNotDraw(false);
        paint.setColor(xtb.v0(xtb.h5, vo7Var.H0));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int v0;
        float f;
        vo7 vo7Var = this.e;
        Integer num = vo7Var.l1;
        if (num != null) {
            v0 = num.intValue();
        } else {
            v0 = xtb.v0(xtb.h5, vo7Var.H0);
        }
        Paint paint = this.b;
        paint.setColor(v0);
        View[] viewPages = vo7Var.h1.getViewPages();
        float f2 = 0.0f;
        this.d = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                float i = Utilities.i(1.0f - Math.abs(view.getTranslationX() / Math.max(1, view.getMeasuredWidth())), 1.0f, 0.0f);
                float f3 = this.d;
                if (view instanceof uo7) {
                    uo7 uo7Var = (uo7) view;
                    f = Math.max(0.0f, uo7Var.getHeight() - uo7Var.a.getMeasuredHeight());
                } else {
                    f = 0.0f;
                }
                this.d = (f * i) + f3;
                view.getVisibility();
            }
        }
        if (this.d <= ol.m) {
            f2 = 1.0f;
        }
        float e = this.a.e(false, f2);
        float max = Math.max(ol.m, this.d) - (ol.m * e);
        this.d = max;
        RectF rectF = ol.P;
        rectF.set(vo7Var.s0, max, getWidth() - vo7Var.s0, ol.M(8.0f) + getHeight());
        float V1 = ol.V1(e, ol.M(14.0f), 0);
        canvas.drawRoundRect(rectF, V1, V1, paint);
        if (vo7Var.E != null) {
            vo7Var.E.setTranslationY(Math.max((vo7Var.b.getY() + this.d) + vo7Var.r0, vo7Var.E.getHeight() + (ol.M(56.0f) + ol.m)) - vo7Var.E.getBottom());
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
        vo7 vo7Var = this.e;
        FrameLayout frameLayout = vo7Var.k1;
        if (frameLayout != null) {
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0);
            i3 = vo7Var.k1.getMeasuredHeight();
        } else {
            i3 = 0;
        }
        vo7Var.h1.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(0, size2 - i3), 1073741824));
        setMeasuredDimension(size, size2);
    }
}
