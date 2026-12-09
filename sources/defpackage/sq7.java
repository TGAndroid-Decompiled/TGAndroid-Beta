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
public final class sq7 extends FrameLayout {
    public final gn a;
    public final Paint b;
    private final Path c;
    public float d;
    public final uq7 e;

    public sq7(uq7 uq7Var, Context context) {
        super(context);
        this.e = uq7Var;
        this.a = new gn(250L, this, t63.h);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Path();
        setWillNotDraw(false);
        paint.setColor(nwb.w0(nwb.h5, uq7Var.H0));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int w0;
        float f;
        uq7 uq7Var = this.e;
        Integer num = uq7Var.l1;
        if (num != null) {
            w0 = num.intValue();
        } else {
            w0 = nwb.w0(nwb.h5, uq7Var.H0);
        }
        Paint paint = this.b;
        paint.setColor(w0);
        View[] viewPages = uq7Var.h1.getViewPages();
        float f2 = 0.0f;
        this.d = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                float i = Utilities.i(1.0f - Math.abs(view.getTranslationX() / Math.max(1, view.getMeasuredWidth())), 1.0f, 0.0f);
                float f3 = this.d;
                if (view instanceof tq7) {
                    tq7 tq7Var = (tq7) view;
                    f = Math.max(0.0f, tq7Var.getHeight() - tq7Var.a.getMeasuredHeight());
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
        float e = this.a.e(false, f2);
        float max = Math.max(bm.m, this.d) - (bm.m * e);
        this.d = max;
        RectF rectF = bm.P;
        rectF.set(uq7Var.s0, max, getWidth() - uq7Var.s0, bm.M(8.0f) + getHeight());
        float X1 = bm.X1(e, bm.M(14.0f), 0);
        canvas.drawRoundRect(rectF, X1, X1, paint);
        if (uq7Var.E != null) {
            uq7Var.E.setTranslationY(Math.max((uq7Var.b.getY() + this.d) + uq7Var.r0, uq7Var.E.getHeight() + (bm.M(56.0f) + bm.m)) - uq7Var.E.getBottom());
        }
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, X1, X1, Path.Direction.CW);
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
        uq7 uq7Var = this.e;
        FrameLayout frameLayout = uq7Var.k1;
        if (frameLayout != null) {
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0);
            i3 = uq7Var.k1.getMeasuredHeight();
        } else {
            i3 = 0;
        }
        uq7Var.h1.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(0, size2 - i3), 1073741824));
        setMeasuredDimension(size, size2);
    }
}
