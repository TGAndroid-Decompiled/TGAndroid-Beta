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
public final class flb extends FrameLayout {
    public float a;
    public float b;
    public final Paint c;
    public LinearGradient d;
    public final nlb e;

    public flb(nlb nlbVar, Activity activity) {
        super(activity);
        this.e = nlbVar;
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
            setBackground(vxb.Y(bm.M(12.0f), -16777216));
        } else {
            setBackground(null);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        boolean drawChild = super.drawChild(canvas, view, j);
        nlb nlbVar = this.e;
        if (view == nlbVar.i0) {
            if (nlbVar.W) {
                f = bm.m;
            } else {
                f = 0.0f;
            }
            LinearGradient linearGradient = this.d;
            Paint paint = this.c;
            if (linearGradient == null) {
                LinearGradient linearGradient2 = new LinearGradient(0.0f, f, 0.0f, f + bm.M(72.0f), new int[]{1073741824, 0}, new float[]{f / (bm.M(72.0f) + f), 1.0f}, Shader.TileMode.CLAMP);
                this.d = linearGradient2;
                paint.setShader(linearGradient2);
            }
            paint.setAlpha(255);
            RectF rectF = bm.P;
            rectF.set(0.0f, 0.0f, getWidth(), bm.M(84.0f) + f);
            canvas.drawRoundRect(rectF, bm.M(12.0f), bm.M(12.0f), paint);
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
        nlb nlbVar = this.e;
        if (nlbVar.W) {
            i5 = nlbVar.a0;
        } else {
            i5 = 0;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        nlbVar.i0.layout(0, 0, nlbVar.T, nlbVar.U);
        nlbVar.i0.setPivotX(nlbVar.T * 0.5f);
        FrameLayout frameLayout = nlbVar.j0;
        frameLayout.layout(0, i5, nlbVar.T, frameLayout.getMeasuredHeight() + i5);
        FrameLayout frameLayout2 = nlbVar.l0;
        frameLayout2.layout(0, nlbVar.U - frameLayout2.getMeasuredHeight(), nlbVar.T, nlbVar.U);
        FrameLayout frameLayout3 = nlbVar.n0;
        int i6 = nlbVar.U;
        frameLayout3.layout(0, i6, nlbVar.T, frameLayout3.getMeasuredHeight() + i6);
        nlbVar.m0.layout(0, 0, nlbVar.T, nlbVar.U);
        lz8 lz8Var = nlbVar.u0;
        if (lz8Var != null) {
            lz8Var.layout(0, 0, measuredWidth, measuredHeight);
        }
        nlbVar.s.c.layout(0, 0, measuredWidth, measuredHeight);
        zc1 zc1Var = nlbVar.d1.N;
        if (zc1Var != null) {
            zc1Var.layout(0, 0, nlbVar.T, nlbVar.U);
            nlbVar.d1.y();
        }
        oh8 oh8Var = nlbVar.C1;
        if (oh8Var != null) {
            oh8Var.layout(0, 0, oh8Var.getMeasuredWidth(), nlbVar.C1.getMeasuredHeight());
        }
        rkb rkbVar = nlbVar.w1;
        if (rkbVar != null) {
            rkbVar.layout(0, 0, rkbVar.getMeasuredWidth(), nlbVar.w1.getMeasuredHeight());
        }
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt instanceof m06) {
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
        nlb nlbVar = this.e;
        a(nlbVar.i0, nlbVar.T, nlbVar.U);
        nlbVar.h();
        a(nlbVar.j0, nlbVar.T, bm.M(150.0f));
        a(nlbVar.l0, nlbVar.T, bm.M(220.0f));
        a(nlbVar.n0, nlbVar.T, nlbVar.V);
        a(nlbVar.m0, nlbVar.T, nlbVar.U);
        a(nlbVar.s.c, size, size2);
        lz8 lz8Var = nlbVar.u0;
        if (lz8Var != null) {
            a(lz8Var, size, size2);
        }
        zc1 zc1Var = nlbVar.d1.N;
        if (zc1Var != null) {
            a(zc1Var, nlbVar.T, nlbVar.U);
        }
        oh8 oh8Var = nlbVar.C1;
        if (oh8Var != null) {
            a(oh8Var, size, size2);
        }
        rkb rkbVar = nlbVar.w1;
        if (rkbVar != null) {
            a(rkbVar, size, size2);
        }
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof m06) {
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
        nlb nlbVar = this.e;
        nlbVar.L = i;
        nlbVar.m();
        nlbVar.n.invalidate();
        float i2 = 1.0f - (Utilities.i(getTranslationY() / bm.M(320.0f), 1.0f, 0.0f) * 0.1f);
        setScaleX(i2);
        setScaleY(i2);
    }
}
