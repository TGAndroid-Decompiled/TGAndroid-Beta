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
public final class jgb extends FrameLayout {
    public float a;
    public float b;
    public final Paint c;
    public LinearGradient d;
    public final rgb e;

    public jgb(rgb rgbVar, Activity activity) {
        super(activity);
        this.e = rgbVar;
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
            setBackground(zsb.b0(gl.M(12.0f), -16777216));
        } else {
            setBackground(null);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        boolean drawChild = super.drawChild(canvas, view, j);
        rgb rgbVar = this.e;
        if (view == rgbVar.i0) {
            if (rgbVar.W) {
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
        rgb rgbVar = this.e;
        if (rgbVar.W) {
            i5 = rgbVar.a0;
        } else {
            i5 = 0;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        rgbVar.i0.layout(0, 0, rgbVar.T, rgbVar.U);
        rgbVar.i0.setPivotX(rgbVar.T * 0.5f);
        FrameLayout frameLayout = rgbVar.j0;
        frameLayout.layout(0, i5, rgbVar.T, frameLayout.getMeasuredHeight() + i5);
        FrameLayout frameLayout2 = rgbVar.l0;
        frameLayout2.layout(0, rgbVar.U - frameLayout2.getMeasuredHeight(), rgbVar.T, rgbVar.U);
        FrameLayout frameLayout3 = rgbVar.n0;
        int i6 = rgbVar.U;
        frameLayout3.layout(0, i6, rgbVar.T, frameLayout3.getMeasuredHeight() + i6);
        rgbVar.m0.layout(0, 0, rgbVar.T, rgbVar.U);
        ev8 ev8Var = rgbVar.u0;
        if (ev8Var != null) {
            ev8Var.layout(0, 0, measuredWidth, measuredHeight);
        }
        rgbVar.s.c.layout(0, 0, measuredWidth, measuredHeight);
        zb1 zb1Var = rgbVar.d1.N;
        if (zb1Var != null) {
            zb1Var.layout(0, 0, rgbVar.T, rgbVar.U);
            rgbVar.d1.y();
        }
        id8 id8Var = rgbVar.C1;
        if (id8Var != null) {
            id8Var.layout(0, 0, id8Var.getMeasuredWidth(), rgbVar.C1.getMeasuredHeight());
        }
        vfb vfbVar = rgbVar.w1;
        if (vfbVar != null) {
            vfbVar.layout(0, 0, vfbVar.getMeasuredWidth(), rgbVar.w1.getMeasuredHeight());
        }
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt instanceof dx5) {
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
        rgb rgbVar = this.e;
        a(rgbVar.i0, rgbVar.T, rgbVar.U);
        rgbVar.h();
        a(rgbVar.j0, rgbVar.T, gl.M(150.0f));
        a(rgbVar.l0, rgbVar.T, gl.M(220.0f));
        a(rgbVar.n0, rgbVar.T, rgbVar.V);
        a(rgbVar.m0, rgbVar.T, rgbVar.U);
        a(rgbVar.s.c, size, size2);
        ev8 ev8Var = rgbVar.u0;
        if (ev8Var != null) {
            a(ev8Var, size, size2);
        }
        zb1 zb1Var = rgbVar.d1.N;
        if (zb1Var != null) {
            a(zb1Var, rgbVar.T, rgbVar.U);
        }
        id8 id8Var = rgbVar.C1;
        if (id8Var != null) {
            a(id8Var, size, size2);
        }
        vfb vfbVar = rgbVar.w1;
        if (vfbVar != null) {
            a(vfbVar, size, size2);
        }
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof dx5) {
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
        rgb rgbVar = this.e;
        rgbVar.L = i;
        rgbVar.m();
        rgbVar.n.invalidate();
        float i2 = 1.0f - (Utilities.i(getTranslationY() / gl.M(320.0f), 1.0f, 0.0f) * 0.1f);
        setScaleX(i2);
        setScaleY(i2);
    }
}
