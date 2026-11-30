package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;
public final class oa8 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public final Activity c;
    public final wa8 d;

    public oa8(wa8 wa8Var, Activity activity, Activity activity2) {
        super(activity);
        this.d = wa8Var;
        this.c = activity2;
        this.a = new RectF();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        wa8 wa8Var = this.d;
        Paint paint = wa8Var.u1;
        int i = wa8Var.v1 - wa8Var.t0;
        int M = hl.M(30.0f) + getMeasuredHeight() + wa8Var.t0;
        float M2 = hl.M(12.0f);
        int i2 = wa8Var.t0;
        if (i + i2 < M2) {
            f = 1.0f - Math.min(1.0f, ((M2 - i) - i2) / M2);
        } else {
            f = 1.0f;
        }
        int i3 = hl.m;
        int i4 = i + i3;
        wa8Var.s0.setBounds(0, i4, getMeasuredWidth(), M - i3);
        wa8Var.s0.draw(canvas);
        if (f != 1.0f) {
            paint.setColor(xrb.v0(xrb.h5, wa8Var.J0));
            int i5 = wa8Var.t0 + i4;
            RectF rectF = this.a;
            rectF.set(wa8Var.u0, wa8Var.t0 + i4, getMeasuredWidth() - wa8Var.u0, hl.M(24.0f) + i5);
            float f2 = M2 * f;
            canvas.drawRoundRect(rectF, f2, f2, paint);
        }
        int v0 = xrb.v0(xrb.h5, wa8Var.J0);
        paint.setColor(Color.argb((int) (wa8Var.o1.getAlpha() * 255.0f), (int) (Color.red(v0) * 0.8f), (int) (Color.green(v0) * 0.8f), (int) (Color.blue(v0) * 0.8f)));
        canvas.drawRect(wa8Var.u0, 0.0f, getMeasuredWidth() - wa8Var.u0, hl.m, paint);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            wa8 wa8Var = this.d;
            if (wa8Var.v1 != 0 && motionEvent.getY() < wa8Var.v1 && wa8Var.o1.getAlpha() == 0.0f) {
                wa8Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        wa8 wa8Var = this.d;
        wa8Var.t1 = true;
        super.onLayout(z, i, i2, i3, i4);
        wa8Var.t1 = false;
        wa8Var.F0(false);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2);
        this.b = true;
        wa8 wa8Var = this.d;
        pa8 pa8Var = wa8Var.m1;
        int i4 = wa8Var.u0;
        setPadding(i4, hl.m, i4, 0);
        this.b = false;
        int paddingTop = size - getPaddingTop();
        View.MeasureSpec.getSize(i);
        ((FrameLayout.LayoutParams) wa8Var.p1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        this.b = true;
        int M = hl.M(80.0f);
        yj3 yj3Var = wa8Var.l1;
        int i5 = ((wa8) yj3Var.b).y1;
        for (int i6 = 0; i6 < i5; i6++) {
            ViewGroup y = yj3Var.y(this.c, i6);
            y.measure(i, 0);
            M += y.getMeasuredHeight();
        }
        if (M < paddingTop) {
            i3 = paddingTop - M;
        } else {
            i3 = paddingTop / 5;
        }
        if (pa8Var.getPaddingTop() != i3) {
            pa8Var.getPaddingTop();
            pa8Var.setPadding(0, i3, 0, 0);
        }
        this.b = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.d.J && super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void requestLayout() {
        if (this.b) {
            return;
        }
        super.requestLayout();
    }
}
