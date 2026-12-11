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
public final class fq7 extends FrameLayout {
    public final fn a;
    public final Paint b;
    private final Path c;
    public float d;
    public final hq7 e;

    public fq7(hq7 hq7Var, Context context) {
        super(context);
        this.e = hq7Var;
        this.a = new fn(250L, this, r63.h);
        Paint paint = new Paint(1);
        this.b = paint;
        this.c = new Path();
        setWillNotDraw(false);
        paint.setColor(jwb.w0(jwb.h5, hq7Var.H0));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        int w0;
        float f;
        hq7 hq7Var = this.e;
        Integer num = hq7Var.l1;
        if (num != null) {
            w0 = num.intValue();
        } else {
            w0 = jwb.w0(jwb.h5, hq7Var.H0);
        }
        Paint paint = this.b;
        paint.setColor(w0);
        View[] viewPages = hq7Var.h1.getViewPages();
        float f2 = 0.0f;
        this.d = 0.0f;
        for (View view : viewPages) {
            if (view != null) {
                float i = Utilities.i(1.0f - Math.abs(view.getTranslationX() / Math.max(1, view.getMeasuredWidth())), 1.0f, 0.0f);
                float f3 = this.d;
                if (view instanceof gq7) {
                    gq7 gq7Var = (gq7) view;
                    f = Math.max(0.0f, gq7Var.getHeight() - gq7Var.a.getMeasuredHeight());
                } else {
                    f = 0.0f;
                }
                this.d = (f * i) + f3;
                view.getVisibility();
            }
        }
        if (this.d <= am.m) {
            f2 = 1.0f;
        }
        float e = this.a.e(false, f2);
        float max = Math.max(am.m, this.d) - (am.m * e);
        this.d = max;
        RectF rectF = am.P;
        rectF.set(hq7Var.s0, max, getWidth() - hq7Var.s0, am.M(8.0f) + getHeight());
        float X1 = am.X1(e, am.M(14.0f), 0);
        canvas.drawRoundRect(rectF, X1, X1, paint);
        if (hq7Var.E != null) {
            hq7Var.E.setTranslationY(Math.max((hq7Var.b.getY() + this.d) + hq7Var.r0, hq7Var.E.getHeight() + (am.M(56.0f) + am.m)) - hq7Var.E.getBottom());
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
        hq7 hq7Var = this.e;
        FrameLayout frameLayout = hq7Var.k1;
        if (frameLayout != null) {
            frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), 0);
            i3 = hq7Var.k1.getMeasuredHeight();
        } else {
            i3 = 0;
        }
        hq7Var.h1.measure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(0, size2 - i3), 1073741824));
        setMeasuredDimension(size, size2);
    }
}
