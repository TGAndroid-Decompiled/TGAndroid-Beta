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
public final class eo8 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public final Activity c;
    public final mo8 d;

    public eo8(mo8 mo8Var, Activity activity, Activity activity2) {
        super(activity);
        this.d = mo8Var;
        this.c = activity2;
        this.a = new RectF();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        mo8 mo8Var = this.d;
        Paint paint = mo8Var.t1;
        int i = mo8Var.u1 - mo8Var.u0;
        int M = cn.M(30.0f) + getMeasuredHeight() + mo8Var.u0;
        float M2 = cn.M(12.0f);
        int i2 = mo8Var.u0;
        if (i + i2 < M2) {
            f = 1.0f - Math.min(1.0f, ((M2 - i) - i2) / M2);
        } else {
            f = 1.0f;
        }
        int i3 = cn.m;
        int i4 = i + i3;
        mo8Var.t0.setBounds(0, i4, getMeasuredWidth(), M - i3);
        mo8Var.t0.draw(canvas);
        if (f != 1.0f) {
            paint.setColor(l8c.u0(l8c.b5, mo8Var.K0));
            int i5 = mo8Var.u0 + i4;
            RectF rectF = this.a;
            rectF.set(mo8Var.v0, mo8Var.u0 + i4, getMeasuredWidth() - mo8Var.v0, cn.M(24.0f) + i5);
            float f2 = M2 * f;
            canvas.drawRoundRect(rectF, f2, f2, paint);
        }
        int u0 = l8c.u0(l8c.b5, mo8Var.K0);
        paint.setColor(Color.argb((int) (mo8Var.n1.getAlpha() * 255.0f), (int) (Color.red(u0) * 0.8f), (int) (Color.green(u0) * 0.8f), (int) (Color.blue(u0) * 0.8f)));
        canvas.drawRect(mo8Var.v0, 0.0f, getMeasuredWidth() - mo8Var.v0, cn.m, paint);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            mo8 mo8Var = this.d;
            if (mo8Var.u1 != 0 && motionEvent.getY() < mo8Var.u1 && mo8Var.n1.getAlpha() == 0.0f) {
                mo8Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        mo8 mo8Var = this.d;
        mo8Var.s1 = true;
        super.onLayout(z, i, i2, i3, i4);
        mo8Var.s1 = false;
        mo8Var.A0(false);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2);
        this.b = true;
        mo8 mo8Var = this.d;
        fo8 fo8Var = mo8Var.l1;
        int i4 = mo8Var.v0;
        setPadding(i4, cn.m, i4, 0);
        this.b = false;
        int paddingTop = size - getPaddingTop();
        View.MeasureSpec.getSize(i);
        ((FrameLayout.LayoutParams) mo8Var.o1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        this.b = true;
        int M = cn.M(80.0f);
        up4 up4Var = mo8Var.k1;
        int i5 = ((mo8) up4Var.b).x1;
        for (int i6 = 0; i6 < i5; i6++) {
            ViewGroup z = up4Var.z(this.c, i6);
            z.measure(i, 0);
            M += z.getMeasuredHeight();
        }
        if (M < paddingTop) {
            i3 = paddingTop - M;
        } else {
            i3 = paddingTop / 5;
        }
        if (fo8Var.getPaddingTop() != i3) {
            fo8Var.getPaddingTop();
            fo8Var.setPadding(0, i3, 0, 0);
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
