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
public final class sm8 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public final Activity c;
    public final an8 d;

    public sm8(an8 an8Var, Activity activity, Activity activity2) {
        super(activity);
        this.d = an8Var;
        this.c = activity2;
        this.a = new RectF();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        an8 an8Var = this.d;
        Paint paint = an8Var.t1;
        int i = an8Var.u1 - an8Var.u0;
        int M = cm.M(30.0f) + getMeasuredHeight() + an8Var.u0;
        float M2 = cm.M(12.0f);
        int i2 = an8Var.u0;
        if (i + i2 < M2) {
            f = 1.0f - Math.min(1.0f, ((M2 - i) - i2) / M2);
        } else {
            f = 1.0f;
        }
        int i3 = cm.m;
        int i4 = i + i3;
        an8Var.t0.setBounds(0, i4, getMeasuredWidth(), M - i3);
        an8Var.t0.draw(canvas);
        if (f != 1.0f) {
            paint.setColor(j6c.u0(j6c.b5, an8Var.K0));
            int i5 = an8Var.u0 + i4;
            RectF rectF = this.a;
            rectF.set(an8Var.v0, an8Var.u0 + i4, getMeasuredWidth() - an8Var.v0, cm.M(24.0f) + i5);
            float f2 = M2 * f;
            canvas.drawRoundRect(rectF, f2, f2, paint);
        }
        int u0 = j6c.u0(j6c.b5, an8Var.K0);
        paint.setColor(Color.argb((int) (an8Var.n1.getAlpha() * 255.0f), (int) (Color.red(u0) * 0.8f), (int) (Color.green(u0) * 0.8f), (int) (Color.blue(u0) * 0.8f)));
        canvas.drawRect(an8Var.v0, 0.0f, getMeasuredWidth() - an8Var.v0, cm.m, paint);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            an8 an8Var = this.d;
            if (an8Var.u1 != 0 && motionEvent.getY() < an8Var.u1 && an8Var.n1.getAlpha() == 0.0f) {
                an8Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        an8 an8Var = this.d;
        an8Var.s1 = true;
        super.onLayout(z, i, i2, i3, i4);
        an8Var.s1 = false;
        an8Var.y0(false);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2);
        this.b = true;
        an8 an8Var = this.d;
        tm8 tm8Var = an8Var.l1;
        int i4 = an8Var.v0;
        setPadding(i4, cm.m, i4, 0);
        this.b = false;
        int paddingTop = size - getPaddingTop();
        View.MeasureSpec.getSize(i);
        ((FrameLayout.LayoutParams) an8Var.o1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        this.b = true;
        int M = cm.M(80.0f);
        br4 br4Var = an8Var.k1;
        int i5 = ((an8) br4Var.b).x1;
        for (int i6 = 0; i6 < i5; i6++) {
            ViewGroup z = br4Var.z(this.c, i6);
            z.measure(i, 0);
            M += z.getMeasuredHeight();
        }
        if (M < paddingTop) {
            i3 = paddingTop - M;
        } else {
            i3 = paddingTop / 5;
        }
        if (tm8Var.getPaddingTop() != i3) {
            tm8Var.getPaddingTop();
            tm8Var.setPadding(0, i3, 0, 0);
        }
        this.b = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.d.L && super.onTouchEvent(motionEvent)) {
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
