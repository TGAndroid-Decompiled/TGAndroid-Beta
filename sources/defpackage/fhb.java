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
public final class fhb extends FrameLayout {
    public float a;
    public float b;
    public final Paint c;
    public LinearGradient d;
    public final nhb e;

    public fhb(nhb nhbVar, Activity activity) {
        super(activity);
        this.e = nhbVar;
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
            setBackground(wtb.b0(ol.M(12.0f), -16777216));
        } else {
            setBackground(null);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        boolean drawChild = super.drawChild(canvas, view, j);
        nhb nhbVar = this.e;
        if (view == nhbVar.i0) {
            if (nhbVar.W) {
                f = ol.m;
            } else {
                f = 0.0f;
            }
            LinearGradient linearGradient = this.d;
            Paint paint = this.c;
            if (linearGradient == null) {
                LinearGradient linearGradient2 = new LinearGradient(0.0f, f, 0.0f, f + ol.M(72.0f), new int[]{1073741824, 0}, new float[]{f / (ol.M(72.0f) + f), 1.0f}, Shader.TileMode.CLAMP);
                this.d = linearGradient2;
                paint.setShader(linearGradient2);
            }
            paint.setAlpha(255);
            RectF rectF = ol.P;
            rectF.set(0.0f, 0.0f, getWidth(), ol.M(84.0f) + f);
            canvas.drawRoundRect(rectF, ol.M(12.0f), ol.M(12.0f), paint);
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
        nhb nhbVar = this.e;
        if (nhbVar.W) {
            i5 = nhbVar.a0;
        } else {
            i5 = 0;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        nhbVar.i0.layout(0, 0, nhbVar.T, nhbVar.U);
        nhbVar.i0.setPivotX(nhbVar.T * 0.5f);
        FrameLayout frameLayout = nhbVar.j0;
        frameLayout.layout(0, i5, nhbVar.T, frameLayout.getMeasuredHeight() + i5);
        FrameLayout frameLayout2 = nhbVar.l0;
        frameLayout2.layout(0, nhbVar.U - frameLayout2.getMeasuredHeight(), nhbVar.T, nhbVar.U);
        FrameLayout frameLayout3 = nhbVar.n0;
        int i6 = nhbVar.U;
        frameLayout3.layout(0, i6, nhbVar.T, frameLayout3.getMeasuredHeight() + i6);
        nhbVar.m0.layout(0, 0, nhbVar.T, nhbVar.U);
        xv8 xv8Var = nhbVar.u0;
        if (xv8Var != null) {
            xv8Var.layout(0, 0, measuredWidth, measuredHeight);
        }
        nhbVar.s.c.layout(0, 0, measuredWidth, measuredHeight);
        lc1 lc1Var = nhbVar.d1.N;
        if (lc1Var != null) {
            lc1Var.layout(0, 0, nhbVar.T, nhbVar.U);
            nhbVar.d1.y();
        }
        be8 be8Var = nhbVar.C1;
        if (be8Var != null) {
            be8Var.layout(0, 0, be8Var.getMeasuredWidth(), nhbVar.C1.getMeasuredHeight());
        }
        rgb rgbVar = nhbVar.w1;
        if (rgbVar != null) {
            rgbVar.layout(0, 0, rgbVar.getMeasuredWidth(), nhbVar.w1.getMeasuredHeight());
        }
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt instanceof xx5) {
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
        nhb nhbVar = this.e;
        a(nhbVar.i0, nhbVar.T, nhbVar.U);
        nhbVar.h();
        a(nhbVar.j0, nhbVar.T, ol.M(150.0f));
        a(nhbVar.l0, nhbVar.T, ol.M(220.0f));
        a(nhbVar.n0, nhbVar.T, nhbVar.V);
        a(nhbVar.m0, nhbVar.T, nhbVar.U);
        a(nhbVar.s.c, size, size2);
        xv8 xv8Var = nhbVar.u0;
        if (xv8Var != null) {
            a(xv8Var, size, size2);
        }
        lc1 lc1Var = nhbVar.d1.N;
        if (lc1Var != null) {
            a(lc1Var, nhbVar.T, nhbVar.U);
        }
        be8 be8Var = nhbVar.C1;
        if (be8Var != null) {
            a(be8Var, size, size2);
        }
        rgb rgbVar = nhbVar.w1;
        if (rgbVar != null) {
            a(rgbVar, size, size2);
        }
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof xx5) {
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
        nhb nhbVar = this.e;
        nhbVar.L = i;
        nhbVar.m();
        nhbVar.n.invalidate();
        float i2 = 1.0f - (Utilities.i(getTranslationY() / ol.M(320.0f), 1.0f, 0.0f) * 0.1f);
        setScaleX(i2);
        setScaleY(i2);
    }
}
