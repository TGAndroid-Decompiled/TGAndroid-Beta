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
public final class mub extends FrameLayout {
    public float a;
    public float b;
    public final Paint c;
    public LinearGradient d;
    public final uub e;

    public mub(uub uubVar, Activity activity) {
        super(activity);
        this.e = uubVar;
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
            setBackground(d7c.Z(cn.M(12.0f), -16777216));
        } else {
            setBackground(null);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        boolean drawChild = super.drawChild(canvas, view, j);
        uub uubVar = this.e;
        if (view == uubVar.l0) {
            if (uubVar.Z) {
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
        uub uubVar = this.e;
        if (uubVar.Z) {
            i5 = uubVar.d0;
        } else {
            i5 = 0;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        uubVar.l0.layout(0, 0, uubVar.W, uubVar.X);
        uubVar.l0.setPivotX(uubVar.W * 0.5f);
        FrameLayout frameLayout = uubVar.m0;
        frameLayout.layout(0, i5, uubVar.W, frameLayout.getMeasuredHeight() + i5);
        FrameLayout frameLayout2 = uubVar.o0;
        frameLayout2.layout(0, uubVar.X - frameLayout2.getMeasuredHeight(), uubVar.W, uubVar.X);
        FrameLayout frameLayout3 = uubVar.q0;
        int i6 = uubVar.X;
        frameLayout3.layout(0, i6, uubVar.W, frameLayout3.getMeasuredHeight() + i6);
        uubVar.p0.layout(0, 0, uubVar.W, uubVar.X);
        a79 a79Var = uubVar.x0;
        if (a79Var != null) {
            a79Var.layout(0, 0, measuredWidth, measuredHeight);
        }
        uubVar.s.c.layout(0, 0, measuredWidth, measuredHeight);
        ne1 ne1Var = uubVar.g1.Q;
        if (ne1Var != null) {
            ne1Var.layout(0, 0, uubVar.W, uubVar.X);
            uubVar.g1.y();
        }
        xo8 xo8Var = uubVar.F1;
        if (xo8Var != null) {
            xo8Var.layout(0, 0, xo8Var.getMeasuredWidth(), uubVar.F1.getMeasuredHeight());
        }
        ytb ytbVar = uubVar.z1;
        if (ytbVar != null) {
            ytbVar.layout(0, 0, ytbVar.getMeasuredWidth(), uubVar.z1.getMeasuredHeight());
        }
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt instanceof z66) {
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
        uub uubVar = this.e;
        a(uubVar.l0, uubVar.W, uubVar.X);
        uubVar.h();
        a(uubVar.m0, uubVar.W, cn.M(150.0f));
        a(uubVar.o0, uubVar.W, cn.M(220.0f));
        a(uubVar.q0, uubVar.W, uubVar.Y);
        a(uubVar.p0, uubVar.W, uubVar.X);
        a(uubVar.s.c, size, size2);
        a79 a79Var = uubVar.x0;
        if (a79Var != null) {
            a(a79Var, size, size2);
        }
        ne1 ne1Var = uubVar.g1.Q;
        if (ne1Var != null) {
            a(ne1Var, uubVar.W, uubVar.X);
        }
        xo8 xo8Var = uubVar.F1;
        if (xo8Var != null) {
            a(xo8Var, size, size2);
        }
        ytb ytbVar = uubVar.z1;
        if (ytbVar != null) {
            a(ytbVar, size, size2);
        }
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof z66) {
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
        uub uubVar = this.e;
        uubVar.O = i;
        uubVar.m();
        uubVar.n.invalidate();
        float i2 = 1.0f - (Utilities.i(getTranslationY() / cn.M(320.0f), 1.0f, 0.0f) * 0.1f);
        setScaleX(i2);
        setScaleY(i2);
    }
}
