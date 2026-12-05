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
public final class rd8 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public final Activity c;
    public final zd8 d;

    public rd8(zd8 zd8Var, Activity activity, Activity activity2) {
        super(activity);
        this.d = zd8Var;
        this.c = activity2;
        this.a = new RectF();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        zd8 zd8Var = this.d;
        Paint paint = zd8Var.q1;
        int i = zd8Var.r1 - zd8Var.r0;
        int M = pl.M(30.0f) + getMeasuredHeight() + zd8Var.r0;
        float M2 = pl.M(12.0f);
        int i2 = zd8Var.r0;
        if (i + i2 < M2) {
            f = 1.0f - Math.min(1.0f, ((M2 - i) - i2) / M2);
        } else {
            f = 1.0f;
        }
        int i3 = pl.m;
        int i4 = i + i3;
        zd8Var.q0.setBounds(0, i4, getMeasuredWidth(), M - i3);
        zd8Var.q0.draw(canvas);
        if (f != 1.0f) {
            paint.setColor(lvb.v0(lvb.h5, zd8Var.H0));
            int i5 = zd8Var.r0 + i4;
            RectF rectF = this.a;
            rectF.set(zd8Var.s0, zd8Var.r0 + i4, getMeasuredWidth() - zd8Var.s0, pl.M(24.0f) + i5);
            float f2 = M2 * f;
            canvas.drawRoundRect(rectF, f2, f2, paint);
        }
        int v0 = lvb.v0(lvb.h5, zd8Var.H0);
        paint.setColor(Color.argb((int) (zd8Var.k1.getAlpha() * 255.0f), (int) (Color.red(v0) * 0.8f), (int) (Color.green(v0) * 0.8f), (int) (Color.blue(v0) * 0.8f)));
        canvas.drawRect(zd8Var.s0, 0.0f, getMeasuredWidth() - zd8Var.s0, pl.m, paint);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            zd8 zd8Var = this.d;
            if (zd8Var.r1 != 0 && motionEvent.getY() < zd8Var.r1 && zd8Var.k1.getAlpha() == 0.0f) {
                zd8Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        zd8 zd8Var = this.d;
        zd8Var.p1 = true;
        super.onLayout(z, i, i2, i3, i4);
        zd8Var.p1 = false;
        zd8Var.z0(false);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2);
        this.b = true;
        zd8 zd8Var = this.d;
        sd8 sd8Var = zd8Var.i1;
        int i4 = zd8Var.s0;
        setPadding(i4, pl.m, i4, 0);
        this.b = false;
        int paddingTop = size - getPaddingTop();
        View.MeasureSpec.getSize(i);
        ((FrameLayout.LayoutParams) zd8Var.l1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        this.b = true;
        int M = pl.M(80.0f);
        ap3 ap3Var = zd8Var.h1;
        int i5 = ((zd8) ap3Var.a).u1;
        for (int i6 = 0; i6 < i5; i6++) {
            ViewGroup y = ap3Var.y(this.c, i6);
            y.measure(i, 0);
            M += y.getMeasuredHeight();
        }
        if (M < paddingTop) {
            i3 = paddingTop - M;
        } else {
            i3 = paddingTop / 5;
        }
        if (sd8Var.getPaddingTop() != i3) {
            sd8Var.getPaddingTop();
            sd8Var.setPadding(0, i3, 0, 0);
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
