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
public final class s98 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public final Activity c;
    public final aa8 d;

    public s98(aa8 aa8Var, Activity activity, Activity activity2) {
        super(activity);
        this.d = aa8Var;
        this.c = activity2;
        this.a = new RectF();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        aa8 aa8Var = this.d;
        Paint paint = aa8Var.u1;
        int i = aa8Var.v1 - aa8Var.t0;
        int L = hm.L(30.0f) + getMeasuredHeight() + aa8Var.t0;
        float L2 = hm.L(12.0f);
        int i2 = aa8Var.t0;
        if (i + i2 < L2) {
            f = 1.0f - Math.min(1.0f, ((L2 - i) - i2) / L2);
        } else {
            f = 1.0f;
        }
        int i3 = hm.m;
        int i4 = i + i3;
        aa8Var.s0.setBounds(0, i4, getMeasuredWidth(), L - i3);
        aa8Var.s0.draw(canvas);
        if (f != 1.0f) {
            paint.setColor(brb.v0(brb.h5, aa8Var.J0));
            int i5 = aa8Var.t0 + i4;
            RectF rectF = this.a;
            rectF.set(aa8Var.u0, aa8Var.t0 + i4, getMeasuredWidth() - aa8Var.u0, hm.L(24.0f) + i5);
            float f2 = L2 * f;
            canvas.drawRoundRect(rectF, f2, f2, paint);
        }
        int v0 = brb.v0(brb.h5, aa8Var.J0);
        paint.setColor(Color.argb((int) (aa8Var.o1.getAlpha() * 255.0f), (int) (Color.red(v0) * 0.8f), (int) (Color.green(v0) * 0.8f), (int) (Color.blue(v0) * 0.8f)));
        canvas.drawRect(aa8Var.u0, 0.0f, getMeasuredWidth() - aa8Var.u0, hm.m, paint);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            aa8 aa8Var = this.d;
            if (aa8Var.v1 != 0 && motionEvent.getY() < aa8Var.v1 && aa8Var.o1.getAlpha() == 0.0f) {
                aa8Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        aa8 aa8Var = this.d;
        aa8Var.t1 = true;
        super.onLayout(z, i, i2, i3, i4);
        aa8Var.t1 = false;
        aa8Var.F0(false);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2);
        this.b = true;
        aa8 aa8Var = this.d;
        t98 t98Var = aa8Var.m1;
        int i4 = aa8Var.u0;
        setPadding(i4, hm.m, i4, 0);
        this.b = false;
        int paddingTop = size - getPaddingTop();
        View.MeasureSpec.getSize(i);
        ((FrameLayout.LayoutParams) aa8Var.p1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        this.b = true;
        int L = hm.L(80.0f);
        tk3 tk3Var = aa8Var.l1;
        int i5 = ((aa8) tk3Var.b).y1;
        for (int i6 = 0; i6 < i5; i6++) {
            ViewGroup y = tk3Var.y(this.c, i6);
            y.measure(i, 0);
            L += y.getMeasuredHeight();
        }
        if (L < paddingTop) {
            i3 = paddingTop - L;
        } else {
            i3 = paddingTop / 5;
        }
        if (t98Var.getPaddingTop() != i3) {
            t98Var.getPaddingTop();
            t98Var.setPadding(0, i3, 0, 0);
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
