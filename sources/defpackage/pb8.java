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
public final class pb8 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public final Activity c;
    public final xb8 d;

    public pb8(xb8 xb8Var, Activity activity, Activity activity2) {
        super(activity);
        this.d = xb8Var;
        this.c = activity2;
        this.a = new RectF();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        xb8 xb8Var = this.d;
        Paint paint = xb8Var.q1;
        int i = xb8Var.r1 - xb8Var.r0;
        int M = gl.M(30.0f) + getMeasuredHeight() + xb8Var.r0;
        float M2 = gl.M(12.0f);
        int i2 = xb8Var.r0;
        if (i + i2 < M2) {
            f = 1.0f - Math.min(1.0f, ((M2 - i) - i2) / M2);
        } else {
            f = 1.0f;
        }
        int i3 = gl.m;
        int i4 = i + i3;
        xb8Var.q0.setBounds(0, i4, getMeasuredWidth(), M - i3);
        xb8Var.q0.draw(canvas);
        if (f != 1.0f) {
            paint.setColor(zsb.v0(zsb.h5, xb8Var.H0));
            int i5 = xb8Var.r0 + i4;
            RectF rectF = this.a;
            rectF.set(xb8Var.s0, xb8Var.r0 + i4, getMeasuredWidth() - xb8Var.s0, gl.M(24.0f) + i5);
            float f2 = M2 * f;
            canvas.drawRoundRect(rectF, f2, f2, paint);
        }
        int v0 = zsb.v0(zsb.h5, xb8Var.H0);
        paint.setColor(Color.argb((int) (xb8Var.k1.getAlpha() * 255.0f), (int) (Color.red(v0) * 0.8f), (int) (Color.green(v0) * 0.8f), (int) (Color.blue(v0) * 0.8f)));
        canvas.drawRect(xb8Var.s0, 0.0f, getMeasuredWidth() - xb8Var.s0, gl.m, paint);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            xb8 xb8Var = this.d;
            if (xb8Var.r1 != 0 && motionEvent.getY() < xb8Var.r1 && xb8Var.k1.getAlpha() == 0.0f) {
                xb8Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        xb8 xb8Var = this.d;
        xb8Var.p1 = true;
        super.onLayout(z, i, i2, i3, i4);
        xb8Var.p1 = false;
        xb8Var.z0(false);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2);
        this.b = true;
        xb8 xb8Var = this.d;
        qb8 qb8Var = xb8Var.i1;
        int i4 = xb8Var.s0;
        setPadding(i4, gl.m, i4, 0);
        this.b = false;
        int paddingTop = size - getPaddingTop();
        View.MeasureSpec.getSize(i);
        ((FrameLayout.LayoutParams) xb8Var.l1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        this.b = true;
        int M = gl.M(80.0f);
        li4 li4Var = xb8Var.h1;
        int i5 = ((xb8) li4Var.b).u1;
        for (int i6 = 0; i6 < i5; i6++) {
            ViewGroup H = li4Var.H(this.c, i6);
            H.measure(i, 0);
            M += H.getMeasuredHeight();
        }
        if (M < paddingTop) {
            i3 = paddingTop - M;
        } else {
            i3 = paddingTop / 5;
        }
        if (qb8Var.getPaddingTop() != i3) {
            qb8Var.getPaddingTop();
            qb8Var.setPadding(0, i3, 0, 0);
        }
        this.b = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, 1073741824));
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.d.I && super.onTouchEvent(motionEvent)) {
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
