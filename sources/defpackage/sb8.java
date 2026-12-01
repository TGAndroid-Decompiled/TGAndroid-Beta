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
public final class sb8 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public final Activity c;
    public final ac8 d;

    public sb8(ac8 ac8Var, Activity activity, Activity activity2) {
        super(activity);
        this.d = ac8Var;
        this.c = activity2;
        this.a = new RectF();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        ac8 ac8Var = this.d;
        Paint paint = ac8Var.q1;
        int i = ac8Var.r1 - ac8Var.r0;
        int M = gl.M(30.0f) + getMeasuredHeight() + ac8Var.r0;
        float M2 = gl.M(12.0f);
        int i2 = ac8Var.r0;
        if (i + i2 < M2) {
            f = 1.0f - Math.min(1.0f, ((M2 - i) - i2) / M2);
        } else {
            f = 1.0f;
        }
        int i3 = gl.m;
        int i4 = i + i3;
        ac8Var.q0.setBounds(0, i4, getMeasuredWidth(), M - i3);
        ac8Var.q0.draw(canvas);
        if (f != 1.0f) {
            paint.setColor(ctb.v0(ctb.h5, ac8Var.H0));
            int i5 = ac8Var.r0 + i4;
            RectF rectF = this.a;
            rectF.set(ac8Var.s0, ac8Var.r0 + i4, getMeasuredWidth() - ac8Var.s0, gl.M(24.0f) + i5);
            float f2 = M2 * f;
            canvas.drawRoundRect(rectF, f2, f2, paint);
        }
        int v0 = ctb.v0(ctb.h5, ac8Var.H0);
        paint.setColor(Color.argb((int) (ac8Var.k1.getAlpha() * 255.0f), (int) (Color.red(v0) * 0.8f), (int) (Color.green(v0) * 0.8f), (int) (Color.blue(v0) * 0.8f)));
        canvas.drawRect(ac8Var.s0, 0.0f, getMeasuredWidth() - ac8Var.s0, gl.m, paint);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ac8 ac8Var = this.d;
            if (ac8Var.r1 != 0 && motionEvent.getY() < ac8Var.r1 && ac8Var.k1.getAlpha() == 0.0f) {
                ac8Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ac8 ac8Var = this.d;
        ac8Var.p1 = true;
        super.onLayout(z, i, i2, i3, i4);
        ac8Var.p1 = false;
        ac8Var.z0(false);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2);
        this.b = true;
        ac8 ac8Var = this.d;
        tb8 tb8Var = ac8Var.i1;
        int i4 = ac8Var.s0;
        setPadding(i4, gl.m, i4, 0);
        this.b = false;
        int paddingTop = size - getPaddingTop();
        View.MeasureSpec.getSize(i);
        ((FrameLayout.LayoutParams) ac8Var.l1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        this.b = true;
        int M = gl.M(80.0f);
        mi4 mi4Var = ac8Var.h1;
        int i5 = ((ac8) mi4Var.b).u1;
        for (int i6 = 0; i6 < i5; i6++) {
            ViewGroup H = mi4Var.H(this.c, i6);
            H.measure(i, 0);
            M += H.getMeasuredHeight();
        }
        if (M < paddingTop) {
            i3 = paddingTop - M;
        } else {
            i3 = paddingTop / 5;
        }
        if (tb8Var.getPaddingTop() != i3) {
            tb8Var.getPaddingTop();
            tb8Var.setPadding(0, i3, 0, 0);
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
