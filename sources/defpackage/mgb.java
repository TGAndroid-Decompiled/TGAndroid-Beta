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
public final class mgb extends FrameLayout {
    public float a;
    public float b;
    public final Paint c;
    public LinearGradient d;
    public final ugb e;

    public mgb(ugb ugbVar, Activity activity) {
        super(activity);
        this.e = ugbVar;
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
            setBackground(ctb.b0(gl.M(12.0f), -16777216));
        } else {
            setBackground(null);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        boolean drawChild = super.drawChild(canvas, view, j);
        ugb ugbVar = this.e;
        if (view == ugbVar.i0) {
            if (ugbVar.W) {
                f = gl.m;
            } else {
                f = 0.0f;
            }
            LinearGradient linearGradient = this.d;
            Paint paint = this.c;
            if (linearGradient == null) {
                LinearGradient linearGradient2 = new LinearGradient(0.0f, f, 0.0f, f + gl.M(72.0f), new int[]{1073741824, 0}, new float[]{f / (gl.M(72.0f) + f), 1.0f}, Shader.TileMode.CLAMP);
                this.d = linearGradient2;
                paint.setShader(linearGradient2);
            }
            paint.setAlpha(255);
            RectF rectF = gl.P;
            rectF.set(0.0f, 0.0f, getWidth(), gl.M(84.0f) + f);
            canvas.drawRoundRect(rectF, gl.M(12.0f), gl.M(12.0f), paint);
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
        ugb ugbVar = this.e;
        if (ugbVar.W) {
            i5 = ugbVar.a0;
        } else {
            i5 = 0;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ugbVar.i0.layout(0, 0, ugbVar.T, ugbVar.U);
        ugbVar.i0.setPivotX(ugbVar.T * 0.5f);
        FrameLayout frameLayout = ugbVar.j0;
        frameLayout.layout(0, i5, ugbVar.T, frameLayout.getMeasuredHeight() + i5);
        FrameLayout frameLayout2 = ugbVar.l0;
        frameLayout2.layout(0, ugbVar.U - frameLayout2.getMeasuredHeight(), ugbVar.T, ugbVar.U);
        FrameLayout frameLayout3 = ugbVar.n0;
        int i6 = ugbVar.U;
        frameLayout3.layout(0, i6, ugbVar.T, frameLayout3.getMeasuredHeight() + i6);
        ugbVar.m0.layout(0, 0, ugbVar.T, ugbVar.U);
        hv8 hv8Var = ugbVar.u0;
        if (hv8Var != null) {
            hv8Var.layout(0, 0, measuredWidth, measuredHeight);
        }
        ugbVar.s.c.layout(0, 0, measuredWidth, measuredHeight);
        zb1 zb1Var = ugbVar.d1.N;
        if (zb1Var != null) {
            zb1Var.layout(0, 0, ugbVar.T, ugbVar.U);
            ugbVar.d1.y();
        }
        ld8 ld8Var = ugbVar.C1;
        if (ld8Var != null) {
            ld8Var.layout(0, 0, ld8Var.getMeasuredWidth(), ugbVar.C1.getMeasuredHeight());
        }
        yfb yfbVar = ugbVar.w1;
        if (yfbVar != null) {
            yfbVar.layout(0, 0, yfbVar.getMeasuredWidth(), ugbVar.w1.getMeasuredHeight());
        }
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt instanceof ex5) {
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
        ugb ugbVar = this.e;
        a(ugbVar.i0, ugbVar.T, ugbVar.U);
        ugbVar.h();
        a(ugbVar.j0, ugbVar.T, gl.M(150.0f));
        a(ugbVar.l0, ugbVar.T, gl.M(220.0f));
        a(ugbVar.n0, ugbVar.T, ugbVar.V);
        a(ugbVar.m0, ugbVar.T, ugbVar.U);
        a(ugbVar.s.c, size, size2);
        hv8 hv8Var = ugbVar.u0;
        if (hv8Var != null) {
            a(hv8Var, size, size2);
        }
        zb1 zb1Var = ugbVar.d1.N;
        if (zb1Var != null) {
            a(zb1Var, ugbVar.T, ugbVar.U);
        }
        ld8 ld8Var = ugbVar.C1;
        if (ld8Var != null) {
            a(ld8Var, size, size2);
        }
        yfb yfbVar = ugbVar.w1;
        if (yfbVar != null) {
            a(yfbVar, size, size2);
        }
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof ex5) {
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
        ugb ugbVar = this.e;
        ugbVar.L = i;
        ugbVar.m();
        ugbVar.n.invalidate();
        float i2 = 1.0f - (Utilities.i(getTranslationY() / gl.M(320.0f), 1.0f, 0.0f) * 0.1f);
        setScaleX(i2);
        setScaleY(i2);
    }
}
