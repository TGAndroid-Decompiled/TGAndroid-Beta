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
public final class lvb extends FrameLayout {
    public float a;
    public float b;
    public final Paint c;
    public LinearGradient d;
    public final svb e;

    public lvb(svb svbVar, Activity activity) {
        super(activity);
        this.e = svbVar;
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
            setBackground(l8c.Z(cn.M(12.0f), -16777216));
        } else {
            setBackground(null);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        boolean drawChild = super.drawChild(canvas, view, j);
        svb svbVar = this.e;
        if (view == svbVar.l0) {
            if (svbVar.Z) {
                f = cn.m;
            } else {
                f = 0.0f;
            }
            LinearGradient linearGradient = this.d;
            Paint paint = this.c;
            if (linearGradient == null) {
                LinearGradient linearGradient2 = new LinearGradient(0.0f, f, 0.0f, f + cn.M(72.0f), new int[]{1073741824, 0}, new float[]{f / (cn.M(72.0f) + f), 1.0f}, Shader.TileMode.CLAMP);
                this.d = linearGradient2;
                paint.setShader(linearGradient2);
            }
            paint.setAlpha(255);
            RectF rectF = cn.P;
            rectF.set(0.0f, 0.0f, getWidth(), cn.M(84.0f) + f);
            canvas.drawRoundRect(rectF, cn.M(12.0f), cn.M(12.0f), paint);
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
        svb svbVar = this.e;
        if (svbVar.Z) {
            i5 = svbVar.d0;
        } else {
            i5 = 0;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        svbVar.l0.layout(0, 0, svbVar.W, svbVar.X);
        svbVar.l0.setPivotX(svbVar.W * 0.5f);
        FrameLayout frameLayout = svbVar.m0;
        frameLayout.layout(0, i5, svbVar.W, frameLayout.getMeasuredHeight() + i5);
        FrameLayout frameLayout2 = svbVar.o0;
        frameLayout2.layout(0, svbVar.X - frameLayout2.getMeasuredHeight(), svbVar.W, svbVar.X);
        FrameLayout frameLayout3 = svbVar.q0;
        int i6 = svbVar.X;
        frameLayout3.layout(0, i6, svbVar.W, frameLayout3.getMeasuredHeight() + i6);
        svbVar.p0.layout(0, 0, svbVar.W, svbVar.X);
        x79 x79Var = svbVar.x0;
        if (x79Var != null) {
            x79Var.layout(0, 0, measuredWidth, measuredHeight);
        }
        svbVar.s.c.layout(0, 0, measuredWidth, measuredHeight);
        pe1 pe1Var = svbVar.g1.Q;
        if (pe1Var != null) {
            pe1Var.layout(0, 0, svbVar.W, svbVar.X);
            svbVar.g1.y();
        }
        wp8 wp8Var = svbVar.F1;
        if (wp8Var != null) {
            wp8Var.layout(0, 0, wp8Var.getMeasuredWidth(), svbVar.F1.getMeasuredHeight());
        }
        xub xubVar = svbVar.z1;
        if (xubVar != null) {
            xubVar.layout(0, 0, xubVar.getMeasuredWidth(), svbVar.z1.getMeasuredHeight());
        }
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt instanceof c76) {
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
        svb svbVar = this.e;
        a(svbVar.l0, svbVar.W, svbVar.X);
        svbVar.h();
        a(svbVar.m0, svbVar.W, cn.M(150.0f));
        a(svbVar.o0, svbVar.W, cn.M(220.0f));
        a(svbVar.q0, svbVar.W, svbVar.Y);
        a(svbVar.p0, svbVar.W, svbVar.X);
        a(svbVar.s.c, size, size2);
        x79 x79Var = svbVar.x0;
        if (x79Var != null) {
            a(x79Var, size, size2);
        }
        pe1 pe1Var = svbVar.g1.Q;
        if (pe1Var != null) {
            a(pe1Var, svbVar.W, svbVar.X);
        }
        wp8 wp8Var = svbVar.F1;
        if (wp8Var != null) {
            a(wp8Var, size, size2);
        }
        xub xubVar = svbVar.z1;
        if (xubVar != null) {
            a(xubVar, size, size2);
        }
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof c76) {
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
        svb svbVar = this.e;
        svbVar.O = i;
        svbVar.m();
        svbVar.n.invalidate();
        float i2 = 1.0f - (Utilities.i(getTranslationY() / cn.M(320.0f), 1.0f, 0.0f) * 0.1f);
        setScaleX(i2);
        setScaleY(i2);
    }
}
