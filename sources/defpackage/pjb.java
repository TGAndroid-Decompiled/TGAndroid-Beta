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
public final class pjb extends FrameLayout {
    public float a;
    public float b;
    public final Paint c;
    public LinearGradient d;
    public final xjb e;

    public pjb(xjb xjbVar, Activity activity) {
        super(activity);
        this.e = xjbVar;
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
        if (!this.e.N) {
            setBackground(aje.Z(nm.M(12.0f), -16777216));
        } else {
            setBackground(null);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        boolean drawChild = super.drawChild(canvas, view, j);
        xjb xjbVar = this.e;
        if (view == xjbVar.l0) {
            if (xjbVar.Z) {
                f = nm.m;
            } else {
                f = 0.0f;
            }
            LinearGradient linearGradient = this.d;
            Paint paint = this.c;
            if (linearGradient == null) {
                LinearGradient linearGradient2 = new LinearGradient(0.0f, f, 0.0f, f + nm.M(72.0f), new int[]{1073741824, 0}, new float[]{f / (nm.M(72.0f) + f), 1.0f}, Shader.TileMode.CLAMP);
                this.d = linearGradient2;
                paint.setShader(linearGradient2);
            }
            paint.setAlpha(255);
            RectF rectF = nm.P;
            rectF.set(0.0f, 0.0f, getWidth(), nm.M(84.0f) + f);
            canvas.drawRoundRect(rectF, nm.M(12.0f), nm.M(12.0f), paint);
        }
        return drawChild;
    }

    @Override
    public final void invalidate() {
        ValueAnimator valueAnimator = this.e.I;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return;
        }
        super.invalidate();
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        xjb xjbVar = this.e;
        if (xjbVar.Z) {
            i5 = xjbVar.d0;
        } else {
            i5 = 0;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        xjbVar.l0.layout(0, 0, xjbVar.W, xjbVar.X);
        xjbVar.l0.setPivotX(xjbVar.W * 0.5f);
        FrameLayout frameLayout = xjbVar.m0;
        frameLayout.layout(0, i5, xjbVar.W, frameLayout.getMeasuredHeight() + i5);
        FrameLayout frameLayout2 = xjbVar.o0;
        frameLayout2.layout(0, xjbVar.X - frameLayout2.getMeasuredHeight(), xjbVar.W, xjbVar.X);
        FrameLayout frameLayout3 = xjbVar.q0;
        int i6 = xjbVar.X;
        frameLayout3.layout(0, i6, xjbVar.W, frameLayout3.getMeasuredHeight() + i6);
        xjbVar.p0.layout(0, 0, xjbVar.W, xjbVar.X);
        cu8 cu8Var = xjbVar.x0;
        if (cu8Var != null) {
            cu8Var.layout(0, 0, measuredWidth, measuredHeight);
        }
        xjbVar.s.c.layout(0, 0, measuredWidth, measuredHeight);
        ad1 ad1Var = xjbVar.g1.Q;
        if (ad1Var != null) {
            ad1Var.layout(0, 0, xjbVar.W, xjbVar.X);
            xjbVar.g1.y();
        }
        kh8 kh8Var = xjbVar.F1;
        if (kh8Var != null) {
            kh8Var.layout(0, 0, kh8Var.getMeasuredWidth(), xjbVar.F1.getMeasuredHeight());
        }
        bjb bjbVar = xjbVar.z1;
        if (bjbVar != null) {
            bjbVar.layout(0, 0, bjbVar.getMeasuredWidth(), xjbVar.z1.getMeasuredHeight());
        }
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt instanceof c16) {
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
        xjb xjbVar = this.e;
        a(xjbVar.l0, xjbVar.W, xjbVar.X);
        xjbVar.h();
        a(xjbVar.m0, xjbVar.W, nm.M(150.0f));
        a(xjbVar.o0, xjbVar.W, nm.M(220.0f));
        a(xjbVar.q0, xjbVar.W, xjbVar.Y);
        a(xjbVar.p0, xjbVar.W, xjbVar.X);
        a(xjbVar.s.c, size, size2);
        cu8 cu8Var = xjbVar.x0;
        if (cu8Var != null) {
            a(cu8Var, size, size2);
        }
        ad1 ad1Var = xjbVar.g1.Q;
        if (ad1Var != null) {
            a(ad1Var, xjbVar.W, xjbVar.X);
        }
        kh8 kh8Var = xjbVar.F1;
        if (kh8Var != null) {
            a(kh8Var, size, size2);
        }
        bjb bjbVar = xjbVar.z1;
        if (bjbVar != null) {
            a(bjbVar, size, size2);
        }
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof c16) {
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
        xjb xjbVar = this.e;
        xjbVar.O = i;
        xjbVar.m();
        xjbVar.n.invalidate();
        float i2 = 1.0f - (Utilities.i(getTranslationY() / nm.M(320.0f), 1.0f, 0.0f) * 0.1f);
        setScaleX(i2);
        setScaleY(i2);
    }
}
