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
public final class df8 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public final Activity c;
    public final lf8 d;

    public df8(lf8 lf8Var, Activity activity, Activity activity2) {
        super(activity);
        this.d = lf8Var;
        this.c = activity2;
        this.a = new RectF();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        lf8 lf8Var = this.d;
        Paint paint = lf8Var.q1;
        int i = lf8Var.r1 - lf8Var.r0;
        int M = bm.M(30.0f) + getMeasuredHeight() + lf8Var.r0;
        float M2 = bm.M(12.0f);
        int i2 = lf8Var.r0;
        if (i + i2 < M2) {
            f = 1.0f - Math.min(1.0f, ((M2 - i) - i2) / M2);
        } else {
            f = 1.0f;
        }
        int i3 = bm.m;
        int i4 = i + i3;
        lf8Var.q0.setBounds(0, i4, getMeasuredWidth(), M - i3);
        lf8Var.q0.draw(canvas);
        if (f != 1.0f) {
            paint.setColor(nwb.w0(nwb.h5, lf8Var.H0));
            int i5 = lf8Var.r0 + i4;
            RectF rectF = this.a;
            rectF.set(lf8Var.s0, lf8Var.r0 + i4, getMeasuredWidth() - lf8Var.s0, bm.M(24.0f) + i5);
            float f2 = M2 * f;
            canvas.drawRoundRect(rectF, f2, f2, paint);
        }
        int w0 = nwb.w0(nwb.h5, lf8Var.H0);
        paint.setColor(Color.argb((int) (lf8Var.k1.getAlpha() * 255.0f), (int) (Color.red(w0) * 0.8f), (int) (Color.green(w0) * 0.8f), (int) (Color.blue(w0) * 0.8f)));
        canvas.drawRect(lf8Var.s0, 0.0f, getMeasuredWidth() - lf8Var.s0, bm.m, paint);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            lf8 lf8Var = this.d;
            if (lf8Var.r1 != 0 && motionEvent.getY() < lf8Var.r1 && lf8Var.k1.getAlpha() == 0.0f) {
                lf8Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        lf8 lf8Var = this.d;
        lf8Var.p1 = true;
        super.onLayout(z, i, i2, i3, i4);
        lf8Var.p1 = false;
        lf8Var.z0(false);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2);
        this.b = true;
        lf8 lf8Var = this.d;
        ef8 ef8Var = lf8Var.i1;
        int i4 = lf8Var.s0;
        setPadding(i4, bm.m, i4, 0);
        this.b = false;
        int paddingTop = size - getPaddingTop();
        View.MeasureSpec.getSize(i);
        ((FrameLayout.LayoutParams) lf8Var.l1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        this.b = true;
        int M = bm.M(80.0f);
        cv4 cv4Var = lf8Var.h1;
        int i5 = ((lf8) cv4Var.a).u1;
        for (int i6 = 0; i6 < i5; i6++) {
            ViewGroup b0 = cv4Var.b0(this.c, i6);
            b0.measure(i, 0);
            M += b0.getMeasuredHeight();
        }
        if (M < paddingTop) {
            i3 = paddingTop - M;
        } else {
            i3 = paddingTop / 5;
        }
        if (ef8Var.getPaddingTop() != i3) {
            ef8Var.getPaddingTop();
            ef8Var.setPadding(0, i3, 0, 0);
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
