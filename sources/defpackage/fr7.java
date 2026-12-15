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
public final class fr7 extends FrameLayout {
    public final gn a;
    public final Paint b;
    private final Path c;
    public float d;
    public final hr7 e;

    public fr7(hr7 hr7Var, Context context) {
        super(context);
        this.e = hr7Var;
        this.a = new gn(250L, this, f73.h);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Path();
        setWillNotDraw(false);
        paint.setColor(eyb.u0(eyb.b5, hr7Var.H0));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int u0;
        float f;
        hr7 hr7Var = this.e;
        Integer num = hr7Var.l1;
        if (num != null) {
            u0 = num.intValue();
        } else {
            u0 = eyb.u0(eyb.b5, hr7Var.H0);
        }
        Paint paint = this.b;
        paint.setColor(u0);
        View[] viewPages = hr7Var.h1.getViewPages();
        float f2 = 0.0f;
        this.d = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                float i = Utilities.i(1.0f - Math.abs(view.getTranslationX() / Math.max(1, view.getMeasuredWidth())), 1.0f, 0.0f);
                float f3 = this.d;
                if (view instanceof gr7) {
                    gr7 gr7Var = (gr7) view;
                    f = Math.max(0.0f, gr7Var.getHeight() - gr7Var.a.getMeasuredHeight());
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
        rectF.set(hr7Var.s0, max, getWidth() - hr7Var.s0, bm.M(8.0f) + getHeight());
        float X1 = bm.X1(e, bm.M(14.0f), 0);
        canvas.drawRoundRect(rectF, X1, X1, paint);
        if (hr7Var.E != null) {
            hr7Var.E.setTranslationY(Math.max((hr7Var.b.getY() + this.d) + hr7Var.r0, hr7Var.E.getHeight() + (bm.M(56.0f) + bm.m)) - hr7Var.E.getBottom());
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
        hr7 hr7Var = this.e;
        FrameLayout frameLayout = hr7Var.k1;
        if (frameLayout != null) {
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0);
            i3 = hr7Var.k1.getMeasuredHeight();
        } else {
            i3 = 0;
        }
        hr7Var.h1.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(0, size2 - i3), 1073741824));
        setMeasuredDimension(size, size2);
    }
}
