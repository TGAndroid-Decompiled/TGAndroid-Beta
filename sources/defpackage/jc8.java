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
public final class jc8 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public final Activity c;
    public final rc8 d;

    public jc8(rc8 rc8Var, Activity activity, Activity activity2) {
        super(activity);
        this.d = rc8Var;
        this.c = activity2;
        this.a = new RectF();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        rc8 rc8Var = this.d;
        Paint paint = rc8Var.q1;
        int i = rc8Var.r1 - rc8Var.r0;
        int M = pl.M(30.0f) + getMeasuredHeight() + rc8Var.r0;
        float M2 = pl.M(12.0f);
        int i2 = rc8Var.r0;
        if (i + i2 < M2) {
            f = 1.0f - Math.min(1.0f, ((M2 - i) - i2) / M2);
        } else {
            f = 1.0f;
        }
        int i3 = pl.m;
        int i4 = i + i3;
        rc8Var.q0.setBounds(0, i4, getMeasuredWidth(), M - i3);
        rc8Var.q0.draw(canvas);
        if (f != 1.0f) {
            paint.setColor(wtb.v0(wtb.h5, rc8Var.H0));
            int i5 = rc8Var.r0 + i4;
            RectF rectF = this.a;
            rectF.set(rc8Var.s0, rc8Var.r0 + i4, getMeasuredWidth() - rc8Var.s0, pl.M(24.0f) + i5);
            float f2 = M2 * f;
            canvas.drawRoundRect(rectF, f2, f2, paint);
        }
        int v0 = wtb.v0(wtb.h5, rc8Var.H0);
        paint.setColor(Color.argb((int) (rc8Var.k1.getAlpha() * 255.0f), (int) (Color.red(v0) * 0.8f), (int) (Color.green(v0) * 0.8f), (int) (Color.blue(v0) * 0.8f)));
        canvas.drawRect(rc8Var.s0, 0.0f, getMeasuredWidth() - rc8Var.s0, pl.m, paint);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            rc8 rc8Var = this.d;
            if (rc8Var.r1 != 0 && motionEvent.getY() < rc8Var.r1 && rc8Var.k1.getAlpha() == 0.0f) {
                rc8Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        rc8 rc8Var = this.d;
        rc8Var.p1 = true;
        super.onLayout(z, i, i2, i3, i4);
        rc8Var.p1 = false;
        rc8Var.z0(false);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2);
        this.b = true;
        rc8 rc8Var = this.d;
        kc8 kc8Var = rc8Var.i1;
        int i4 = rc8Var.s0;
        setPadding(i4, pl.m, i4, 0);
        this.b = false;
        int paddingTop = size - getPaddingTop();
        View.MeasureSpec.getSize(i);
        ((FrameLayout.LayoutParams) rc8Var.l1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        this.b = true;
        int M = pl.M(80.0f);
        gj4 gj4Var = rc8Var.h1;
        int i5 = ((rc8) gj4Var.b).u1;
        for (int i6 = 0; i6 < i5; i6++) {
            ViewGroup O = gj4Var.O(this.c, i6);
            O.measure(i, 0);
            M += O.getMeasuredHeight();
        }
        if (M < paddingTop) {
            i3 = paddingTop - M;
        } else {
            i3 = paddingTop / 5;
        }
        if (kc8Var.getPaddingTop() != i3) {
            kc8Var.getPaddingTop();
            kc8Var.setPadding(0, i3, 0, 0);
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
