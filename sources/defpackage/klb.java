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
public final class klb extends FrameLayout {
    public float a;
    public float b;
    public final Paint c;
    public LinearGradient d;
    public final rlb e;

    public klb(rlb rlbVar, Activity activity) {
        super(activity);
        this.e = rlbVar;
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
            setBackground(yle.Z(nm.M(12.0f), -16777216));
        } else {
            setBackground(null);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        boolean drawChild = super.drawChild(canvas, view, j);
        rlb rlbVar = this.e;
        if (view == rlbVar.l0) {
            if (rlbVar.Z) {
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
        rlb rlbVar = this.e;
        if (rlbVar.Z) {
            i5 = rlbVar.d0;
        } else {
            i5 = 0;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        rlbVar.l0.layout(0, 0, rlbVar.W, rlbVar.X);
        rlbVar.l0.setPivotX(rlbVar.W * 0.5f);
        FrameLayout frameLayout = rlbVar.m0;
        frameLayout.layout(0, i5, rlbVar.W, frameLayout.getMeasuredHeight() + i5);
        FrameLayout frameLayout2 = rlbVar.o0;
        frameLayout2.layout(0, rlbVar.X - frameLayout2.getMeasuredHeight(), rlbVar.W, rlbVar.X);
        FrameLayout frameLayout3 = rlbVar.q0;
        int i6 = rlbVar.X;
        frameLayout3.layout(0, i6, rlbVar.W, frameLayout3.getMeasuredHeight() + i6);
        rlbVar.p0.layout(0, 0, rlbVar.W, rlbVar.X);
        vv8 vv8Var = rlbVar.x0;
        if (vv8Var != null) {
            vv8Var.layout(0, 0, measuredWidth, measuredHeight);
        }
        rlbVar.s.c.layout(0, 0, measuredWidth, measuredHeight);
        bd1 bd1Var = rlbVar.g1.Q;
        if (bd1Var != null) {
            bd1Var.layout(0, 0, rlbVar.W, rlbVar.X);
            rlbVar.g1.y();
        }
        cj8 cj8Var = rlbVar.F1;
        if (cj8Var != null) {
            cj8Var.layout(0, 0, cj8Var.getMeasuredWidth(), rlbVar.F1.getMeasuredHeight());
        }
        wkb wkbVar = rlbVar.z1;
        if (wkbVar != null) {
            wkbVar.layout(0, 0, wkbVar.getMeasuredWidth(), rlbVar.z1.getMeasuredHeight());
        }
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt instanceof d16) {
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
        rlb rlbVar = this.e;
        a(rlbVar.l0, rlbVar.W, rlbVar.X);
        rlbVar.h();
        a(rlbVar.m0, rlbVar.W, nm.M(150.0f));
        a(rlbVar.o0, rlbVar.W, nm.M(220.0f));
        a(rlbVar.q0, rlbVar.W, rlbVar.Y);
        a(rlbVar.p0, rlbVar.W, rlbVar.X);
        a(rlbVar.s.c, size, size2);
        vv8 vv8Var = rlbVar.x0;
        if (vv8Var != null) {
            a(vv8Var, size, size2);
        }
        bd1 bd1Var = rlbVar.g1.Q;
        if (bd1Var != null) {
            a(bd1Var, rlbVar.W, rlbVar.X);
        }
        cj8 cj8Var = rlbVar.F1;
        if (cj8Var != null) {
            a(cj8Var, size, size2);
        }
        wkb wkbVar = rlbVar.z1;
        if (wkbVar != null) {
            a(wkbVar, size, size2);
        }
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof d16) {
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
        rlb rlbVar = this.e;
        rlbVar.O = i;
        rlbVar.m();
        rlbVar.n.invalidate();
        float i2 = 1.0f - (Utilities.i(getTranslationY() / nm.M(320.0f), 1.0f, 0.0f) * 0.1f);
        setScaleX(i2);
        setScaleY(i2);
    }
}
