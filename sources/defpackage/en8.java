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
public final class en8 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public final Activity c;
    public final mn8 d;

    public en8(mn8 mn8Var, Activity activity, Activity activity2) {
        super(activity);
        this.d = mn8Var;
        this.c = activity2;
        this.a = new RectF();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        mn8 mn8Var = this.d;
        Paint paint = mn8Var.t1;
        int i = mn8Var.u1 - mn8Var.u0;
        int M = cn.M(30.0f) + getMeasuredHeight() + mn8Var.u0;
        float M2 = cn.M(12.0f);
        int i2 = mn8Var.u0;
        if (i + i2 < M2) {
            f = 1.0f - Math.min(1.0f, ((M2 - i) - i2) / M2);
        } else {
            f = 1.0f;
        }
        int i3 = cn.m;
        int i4 = i + i3;
        mn8Var.t0.setBounds(0, i4, getMeasuredWidth(), M - i3);
        mn8Var.t0.draw(canvas);
        if (f != 1.0f) {
            paint.setColor(d7c.u0(d7c.b5, mn8Var.K0));
            int i5 = mn8Var.u0 + i4;
            RectF rectF = this.a;
            rectF.set(mn8Var.v0, mn8Var.u0 + i4, getMeasuredWidth() - mn8Var.v0, cn.M(24.0f) + i5);
            float f2 = M2 * f;
            canvas.drawRoundRect(rectF, f2, f2, paint);
        }
        int u0 = d7c.u0(d7c.b5, mn8Var.K0);
        paint.setColor(Color.argb((int) (mn8Var.n1.getAlpha() * 255.0f), (int) (Color.red(u0) * 0.8f), (int) (Color.green(u0) * 0.8f), (int) (Color.blue(u0) * 0.8f)));
        canvas.drawRect(mn8Var.v0, 0.0f, getMeasuredWidth() - mn8Var.v0, cn.m, paint);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            mn8 mn8Var = this.d;
            if (mn8Var.u1 != 0 && motionEvent.getY() < mn8Var.u1 && mn8Var.n1.getAlpha() == 0.0f) {
                mn8Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        mn8 mn8Var = this.d;
        mn8Var.s1 = true;
        super.onLayout(z, i, i2, i3, i4);
        mn8Var.s1 = false;
        mn8Var.A0(false);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2);
        this.b = true;
        mn8 mn8Var = this.d;
        fn8 fn8Var = mn8Var.l1;
        int i4 = mn8Var.v0;
        setPadding(i4, cn.m, i4, 0);
        this.b = false;
        int paddingTop = size - getPaddingTop();
        View.MeasureSpec.getSize(i);
        ((FrameLayout.LayoutParams) mn8Var.o1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        this.b = true;
        int M = cn.M(80.0f);
        sp4 sp4Var = mn8Var.k1;
        int i5 = ((mn8) sp4Var.b).x1;
        for (int i6 = 0; i6 < i5; i6++) {
            ViewGroup z = sp4Var.z(this.c, i6);
            z.measure(i, 0);
            M += z.getMeasuredHeight();
        }
        if (M < paddingTop) {
            i3 = paddingTop - M;
        } else {
            i3 = paddingTop / 5;
        }
        if (fn8Var.getPaddingTop() != i3) {
            fn8Var.getPaddingTop();
            fn8Var.setPadding(0, i3, 0, 0);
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
