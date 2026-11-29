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
public final class keb extends FrameLayout {
    public float a;
    public float b;
    public final Paint c;
    public LinearGradient d;
    public final seb e;

    public keb(seb sebVar, Activity activity) {
        super(activity);
        this.e = sebVar;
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
            setBackground(brb.b0(hm.L(12.0f), -16777216));
        } else {
            setBackground(null);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        boolean drawChild = super.drawChild(canvas, view, j);
        seb sebVar = this.e;
        if (view == sebVar.i0) {
            if (sebVar.W) {
                f = hm.m;
            } else {
                f = 0.0f;
            }
            LinearGradient linearGradient = this.d;
            Paint paint = this.c;
            if (linearGradient == null) {
                LinearGradient linearGradient2 = new LinearGradient(0.0f, f, 0.0f, f + hm.L(72.0f), new int[]{1073741824, 0}, new float[]{f / (hm.L(72.0f) + f), 1.0f}, Shader.TileMode.CLAMP);
                this.d = linearGradient2;
                paint.setShader(linearGradient2);
            }
            paint.setAlpha(255);
            RectF rectF = hm.P;
            rectF.set(0.0f, 0.0f, getWidth(), hm.L(84.0f) + f);
            canvas.drawRoundRect(rectF, hm.L(12.0f), hm.L(12.0f), paint);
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
        seb sebVar = this.e;
        if (sebVar.W) {
            i5 = sebVar.a0;
        } else {
            i5 = 0;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        sebVar.i0.layout(0, 0, sebVar.T, sebVar.U);
        sebVar.i0.setPivotX(sebVar.T * 0.5f);
        FrameLayout frameLayout = sebVar.j0;
        frameLayout.layout(0, i5, sebVar.T, frameLayout.getMeasuredHeight() + i5);
        FrameLayout frameLayout2 = sebVar.l0;
        frameLayout2.layout(0, sebVar.U - frameLayout2.getMeasuredHeight(), sebVar.T, sebVar.U);
        FrameLayout frameLayout3 = sebVar.n0;
        int i6 = sebVar.U;
        frameLayout3.layout(0, i6, sebVar.T, frameLayout3.getMeasuredHeight() + i6);
        sebVar.m0.layout(0, 0, sebVar.T, sebVar.U);
        fi9 fi9Var = sebVar.u0;
        if (fi9Var != null) {
            fi9Var.layout(0, 0, measuredWidth, measuredHeight);
        }
        sebVar.s.c.layout(0, 0, measuredWidth, measuredHeight);
        nc1 nc1Var = sebVar.d1.N;
        if (nc1Var != null) {
            nc1Var.layout(0, 0, sebVar.T, sebVar.U);
            sebVar.d1.y();
        }
        kb8 kb8Var = sebVar.C1;
        if (kb8Var != null) {
            kb8Var.layout(0, 0, kb8Var.getMeasuredWidth(), sebVar.C1.getMeasuredHeight());
        }
        wdb wdbVar = sebVar.w1;
        if (wdbVar != null) {
            wdbVar.layout(0, 0, wdbVar.getMeasuredWidth(), sebVar.w1.getMeasuredHeight());
        }
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt instanceof xv5) {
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
        seb sebVar = this.e;
        a(sebVar.i0, sebVar.T, sebVar.U);
        sebVar.h();
        a(sebVar.j0, sebVar.T, hm.L(150.0f));
        a(sebVar.l0, sebVar.T, hm.L(220.0f));
        a(sebVar.n0, sebVar.T, sebVar.V);
        a(sebVar.m0, sebVar.T, sebVar.U);
        a(sebVar.s.c, size, size2);
        fi9 fi9Var = sebVar.u0;
        if (fi9Var != null) {
            a(fi9Var, size, size2);
        }
        nc1 nc1Var = sebVar.d1.N;
        if (nc1Var != null) {
            a(nc1Var, sebVar.T, sebVar.U);
        }
        kb8 kb8Var = sebVar.C1;
        if (kb8Var != null) {
            a(kb8Var, size, size2);
        }
        wdb wdbVar = sebVar.w1;
        if (wdbVar != null) {
            a(wdbVar, size, size2);
        }
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof xv5) {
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
        seb sebVar = this.e;
        sebVar.L = i;
        sebVar.m();
        sebVar.n.invalidate();
        float i2 = 1.0f - (Utilities.i(getTranslationY() / hm.L(320.0f), 1.0f, 0.0f) * 0.1f);
        setScaleX(i2);
        setScaleY(i2);
    }
}
