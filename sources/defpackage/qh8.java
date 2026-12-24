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
public final class qh8 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public final Activity c;
    public final zh8 d;

    public qh8(zh8 zh8Var, Activity activity, Activity activity2) {
        super(activity);
        this.d = zh8Var;
        this.c = activity2;
        this.a = new RectF();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        zh8 zh8Var = this.d;
        Paint paint = zh8Var.q1;
        int i = zh8Var.r1 - zh8Var.r0;
        int M = bm.M(30.0f) + getMeasuredHeight() + zh8Var.r0;
        float M2 = bm.M(12.0f);
        int i2 = zh8Var.r0;
        if (i + i2 < M2) {
            f = 1.0f - Math.min(1.0f, ((M2 - i) - i2) / M2);
        } else {
            f = 1.0f;
        }
        int i3 = bm.m;
        int i4 = i + i3;
        zh8Var.q0.setBounds(0, i4, getMeasuredWidth(), M - i3);
        zh8Var.q0.draw(canvas);
        if (f != 1.0f) {
            paint.setColor(p0c.u0(p0c.b5, zh8Var.H0));
            int i5 = zh8Var.r0 + i4;
            RectF rectF = this.a;
            rectF.set(zh8Var.s0, zh8Var.r0 + i4, getMeasuredWidth() - zh8Var.s0, bm.M(24.0f) + i5);
            float f2 = M2 * f;
            canvas.drawRoundRect(rectF, f2, f2, paint);
        }
        int u0 = p0c.u0(p0c.b5, zh8Var.H0);
        paint.setColor(Color.argb((int) (zh8Var.k1.getAlpha() * 255.0f), (int) (Color.red(u0) * 0.8f), (int) (Color.green(u0) * 0.8f), (int) (Color.blue(u0) * 0.8f)));
        canvas.drawRect(zh8Var.s0, 0.0f, getMeasuredWidth() - zh8Var.s0, bm.m, paint);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            zh8 zh8Var = this.d;
            if (zh8Var.r1 != 0 && motionEvent.getY() < zh8Var.r1 && zh8Var.k1.getAlpha() == 0.0f) {
                zh8Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        zh8 zh8Var = this.d;
        zh8Var.p1 = true;
        super.onLayout(z, i, i2, i3, i4);
        zh8Var.p1 = false;
        zh8Var.A0(false);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2);
        this.b = true;
        zh8 zh8Var = this.d;
        rh8 rh8Var = zh8Var.i1;
        int i4 = zh8Var.s0;
        setPadding(i4, bm.m, i4, 0);
        this.b = false;
        int paddingTop = size - getPaddingTop();
        View.MeasureSpec.getSize(i);
        ((FrameLayout.LayoutParams) zh8Var.l1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        this.b = true;
        int M = bm.M(80.0f);
        wh8 wh8Var = zh8Var.h1;
        int i5 = ((zh8) wh8Var.b).u1;
        for (int i6 = 0; i6 < i5; i6++) {
            ViewGroup l0 = wh8Var.l0(this.c, i6);
            l0.measure(i, 0);
            M += l0.getMeasuredHeight();
        }
        if (M < paddingTop) {
            i3 = paddingTop - M;
        } else {
            i3 = paddingTop / 5;
        }
        if (rh8Var.getPaddingTop() != i3) {
            rh8Var.getPaddingTop();
            rh8Var.setPadding(0, i3, 0, 0);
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
