package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
public final class ifb extends FrameLayout {
    public float a;
    public float b;
    public final Paint c;
    public LinearGradient d;
    public final qfb e;

    public ifb(qfb qfbVar, Activity activity) {
        super(activity);
        this.e = qfbVar;
        this.c = new Paint(1);
    }

    public static void a(View view, int i, int i2) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(i2, 1073741824));
    }

    public final void b(float f) {
        float f2 = this.a;
        this.b = f;
        super.setTranslationY(f2 + f);
    }

    public final void c() {
        if (!this.e.K) {
            setBackground(xrb.b0(hl.M(12.0f), -16777216));
        } else {
            setBackground(null);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        boolean drawChild = super.drawChild(canvas, view, j);
        qfb qfbVar = this.e;
        if (view == qfbVar.i0) {
            if (qfbVar.W) {
                f = hl.m;
            } else {
                f = 0.0f;
            }
            LinearGradient linearGradient = this.d;
            Paint paint = this.c;
            if (linearGradient == null) {
                LinearGradient linearGradient2 = new LinearGradient(0.0f, f, 0.0f, f + hl.M(72.0f), new int[]{1073741824, 0}, new float[]{f / (hl.M(72.0f) + f), 1.0f}, Shader.TileMode.CLAMP);
                this.d = linearGradient2;
                paint.setShader(linearGradient2);
            }
            paint.setAlpha(255);
            RectF rectF = hl.P;
            rectF.set(0.0f, 0.0f, getWidth(), hl.M(84.0f) + f);
            canvas.drawRoundRect(rectF, hl.M(12.0f), hl.M(12.0f), paint);
        }
        return drawChild;
    }

    @Override
    public final void invalidate() {
        ValueAnimator valueAnimator = this.e.F;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return;
        }
        super.invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        qfb qfbVar = this.e;
        if (qfbVar.W) {
            i5 = qfbVar.a0;
        } else {
            i5 = 0;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        qfbVar.i0.layout(0, 0, qfbVar.T, qfbVar.U);
        qfbVar.i0.setPivotX(qfbVar.T * 0.5f);
        FrameLayout frameLayout = qfbVar.j0;
        frameLayout.layout(0, i5, qfbVar.T, frameLayout.getMeasuredHeight() + i5);
        FrameLayout frameLayout2 = qfbVar.l0;
        frameLayout2.layout(0, qfbVar.U - frameLayout2.getMeasuredHeight(), qfbVar.T, qfbVar.U);
        FrameLayout frameLayout3 = qfbVar.n0;
        int i6 = qfbVar.U;
        frameLayout3.layout(0, i6, qfbVar.T, frameLayout3.getMeasuredHeight() + i6);
        qfbVar.m0.layout(0, 0, qfbVar.T, qfbVar.U);
        eu8 eu8Var = qfbVar.u0;
        if (eu8Var != null) {
            eu8Var.layout(0, 0, measuredWidth, measuredHeight);
        }
        qfbVar.s.c.layout(0, 0, measuredWidth, measuredHeight);
        ob1 ob1Var = qfbVar.d1.N;
        if (ob1Var != null) {
            ob1Var.layout(0, 0, qfbVar.T, qfbVar.U);
            qfbVar.d1.y();
        }
        hc8 hc8Var = qfbVar.C1;
        if (hc8Var != null) {
            hc8Var.layout(0, 0, hc8Var.getMeasuredWidth(), qfbVar.C1.getMeasuredHeight());
        }
        ueb uebVar = qfbVar.w1;
        if (uebVar != null) {
            uebVar.layout(0, 0, uebVar.getMeasuredWidth(), qfbVar.w1.getMeasuredHeight());
        }
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt instanceof fw5) {
                childAt.layout(0, 0, measuredWidth, measuredHeight);
            }
        }
        setPivotX(measuredWidth / 2.0f);
        setPivotY((-measuredHeight) * 0.2f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        qfb qfbVar = this.e;
        a(qfbVar.i0, qfbVar.T, qfbVar.U);
        qfbVar.h();
        a(qfbVar.j0, qfbVar.T, hl.M(150.0f));
        a(qfbVar.l0, qfbVar.T, hl.M(220.0f));
        a(qfbVar.n0, qfbVar.T, qfbVar.V);
        a(qfbVar.m0, qfbVar.T, qfbVar.U);
        a(qfbVar.s.c, size, size2);
        eu8 eu8Var = qfbVar.u0;
        if (eu8Var != null) {
            a(eu8Var, size, size2);
        }
        ob1 ob1Var = qfbVar.d1.N;
        if (ob1Var != null) {
            a(ob1Var, qfbVar.T, qfbVar.U);
        }
        hc8 hc8Var = qfbVar.C1;
        if (hc8Var != null) {
            a(hc8Var, size, size2);
        }
        ueb uebVar = qfbVar.w1;
        if (uebVar != null) {
            a(uebVar, size, size2);
        }
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof fw5) {
                a(childAt, size, size2);
            }
        }
        setMeasuredDimension(size, size2);
    }

    @Override
    public final void setTranslationY(float f) {
        this.a = f;
        super.setTranslationY(this.b + f);
        float i = Utilities.i((f / getMeasuredHeight()) * 4.0f, 1.0f, 0.0f);
        qfb qfbVar = this.e;
        qfbVar.L = i;
        qfbVar.m();
        qfbVar.n.invalidate();
        float i2 = 1.0f - (Utilities.i(getTranslationY() / hl.M(320.0f), 1.0f, 0.0f) * 0.1f);
        setScaleX(i2);
        setScaleY(i2);
    }
}
