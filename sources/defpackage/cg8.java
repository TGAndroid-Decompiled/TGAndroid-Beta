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
public final class cg8 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public final Activity c;
    public final kg8 d;

    public cg8(kg8 kg8Var, Activity activity, Activity activity2) {
        super(activity);
        this.d = kg8Var;
        this.c = activity2;
        this.a = new RectF();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        kg8 kg8Var = this.d;
        Paint paint = kg8Var.q1;
        int i = kg8Var.r1 - kg8Var.r0;
        int M = bm.M(30.0f) + getMeasuredHeight() + kg8Var.r0;
        float M2 = bm.M(12.0f);
        int i2 = kg8Var.r0;
        if (i + i2 < M2) {
            f = 1.0f - Math.min(1.0f, ((M2 - i) - i2) / M2);
        } else {
            f = 1.0f;
        }
        int i3 = bm.m;
        int i4 = i + i3;
        kg8Var.q0.setBounds(0, i4, getMeasuredWidth(), M - i3);
        kg8Var.q0.draw(canvas);
        if (f != 1.0f) {
            paint.setColor(gyb.u0(gyb.b5, kg8Var.H0));
            int i5 = kg8Var.r0 + i4;
            RectF rectF = this.a;
            rectF.set(kg8Var.s0, kg8Var.r0 + i4, getMeasuredWidth() - kg8Var.s0, bm.M(24.0f) + i5);
            float f2 = M2 * f;
            canvas.drawRoundRect(rectF, f2, f2, paint);
        }
        int u0 = gyb.u0(gyb.b5, kg8Var.H0);
        paint.setColor(Color.argb((int) (kg8Var.k1.getAlpha() * 255.0f), (int) (Color.red(u0) * 0.8f), (int) (Color.green(u0) * 0.8f), (int) (Color.blue(u0) * 0.8f)));
        canvas.drawRect(kg8Var.s0, 0.0f, getMeasuredWidth() - kg8Var.s0, bm.m, paint);
    }

    @Override
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            kg8 kg8Var = this.d;
            if (kg8Var.r1 != 0 && motionEvent.getY() < kg8Var.r1 && kg8Var.k1.getAlpha() == 0.0f) {
                kg8Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        kg8 kg8Var = this.d;
        kg8Var.p1 = true;
        super.onLayout(z, i, i2, i3, i4);
        kg8Var.p1 = false;
        kg8Var.z0(false);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i2);
        this.b = true;
        kg8 kg8Var = this.d;
        dg8 dg8Var = kg8Var.i1;
        int i4 = kg8Var.s0;
        setPadding(i4, bm.m, i4, 0);
        this.b = false;
        int paddingTop = size - getPaddingTop();
        View.MeasureSpec.getSize(i);
        ((FrameLayout.LayoutParams) kg8Var.l1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        this.b = true;
        int M = bm.M(80.0f);
        w64 w64Var = kg8Var.h1;
        int i5 = ((kg8) w64Var.a).u1;
        for (int i6 = 0; i6 < i5; i6++) {
            ViewGroup l0 = w64Var.l0(this.c, i6);
            l0.measure(i, 0);
            M += l0.getMeasuredHeight();
        }
        if (M < paddingTop) {
            i3 = paddingTop - M;
        } else {
            i3 = paddingTop / 5;
        }
        if (dg8Var.getPaddingTop() != i3) {
            dg8Var.getPaddingTop();
            dg8Var.setPadding(0, i3, 0, 0);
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
