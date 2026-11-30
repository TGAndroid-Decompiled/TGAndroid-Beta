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
public final class h98 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public final Activity c;
    public final p98 d;

    public h98(p98 p98Var, Activity activity, Activity activity2) {
        super(activity);
        this.d = p98Var;
        this.c = activity2;
        this.a = new RectF();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        p98 p98Var = this.d;
        Paint paint = p98Var.u1;
        int i = p98Var.v1 - p98Var.t0;
        int M = gl.M(30.0f) + getMeasuredHeight() + p98Var.t0;
        float M2 = gl.M(12.0f);
        int i2 = p98Var.t0;
        if (i + i2 < M2) {
            f = 1.0f - Math.min(1.0f, ((M2 - i) - i2) / M2);
        } else {
            f = 1.0f;
        }
        int i3 = gl.m;
        int i4 = i + i3;
        p98Var.s0.setBounds(0, i4, getMeasuredWidth(), M - i3);
        p98Var.s0.draw(canvas);
        if (f != 1.0f) {
            paint.setColor(pqb.v0(pqb.h5, p98Var.J0));
            int i5 = p98Var.t0 + i4;
            RectF rectF = this.a;
            rectF.set(p98Var.u0, p98Var.t0 + i4, getMeasuredWidth() - p98Var.u0, gl.M(24.0f) + i5);
            float f2 = M2 * f;
            canvas.drawRoundRect(rectF, f2, f2, paint);
        }
        int v0 = pqb.v0(pqb.h5, p98Var.J0);
        paint.setColor(Color.argb((int) (p98Var.o1.getAlpha() * 255.0f), (int) (Color.red(v0) * 0.8f), (int) (Color.green(v0) * 0.8f), (int) (Color.blue(v0) * 0.8f)));
        canvas.drawRect(p98Var.u0, 0.0f, getMeasuredWidth() - p98Var.u0, gl.m, paint);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            p98 p98Var = this.d;
            if (p98Var.v1 != 0 && motionEvent.getY() < p98Var.v1 && p98Var.o1.getAlpha() == 0.0f) {
                p98Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        p98 p98Var = this.d;
        p98Var.t1 = true;
        super.onLayout(z, i, i2, i3, i4);
        p98Var.t1 = false;
        p98Var.F0(false);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2);
        this.b = true;
        p98 p98Var = this.d;
        i98 i98Var = p98Var.m1;
        int i4 = p98Var.u0;
        setPadding(i4, gl.m, i4, 0);
        this.b = false;
        int paddingTop = size - getPaddingTop();
        View.MeasureSpec.getSize(i);
        ((FrameLayout.LayoutParams) p98Var.p1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        this.b = true;
        int M = gl.M(80.0f);
        ui4 ui4Var = p98Var.l1;
        int i5 = ((p98) ui4Var.b).y1;
        for (int i6 = 0; i6 < i5; i6++) {
            ViewGroup y = ui4Var.y(this.c, i6);
            y.measure(i, 0);
            M += y.getMeasuredHeight();
        }
        if (M < paddingTop) {
            i3 = paddingTop - M;
        } else {
            i3 = paddingTop / 5;
        }
        if (i98Var.getPaddingTop() != i3) {
            i98Var.getPaddingTop();
            i98Var.setPadding(0, i3, 0, 0);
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
