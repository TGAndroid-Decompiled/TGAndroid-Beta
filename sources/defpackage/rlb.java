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
public final class rlb extends FrameLayout {
    public float a;
    public float b;
    public final Paint c;
    public LinearGradient d;
    public final zlb e;

    public rlb(zlb zlbVar, Activity activity) {
        super(activity);
        this.e = zlbVar;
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
            setBackground(gyb.Y(bm.M(12.0f), -16777216));
        } else {
            setBackground(null);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        boolean drawChild = super.drawChild(canvas, view, j);
        zlb zlbVar = this.e;
        if (view == zlbVar.i0) {
            if (zlbVar.W) {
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
        zlb zlbVar = this.e;
        if (zlbVar.W) {
            i5 = zlbVar.a0;
        } else {
            i5 = 0;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        zlbVar.i0.layout(0, 0, zlbVar.T, zlbVar.U);
        zlbVar.i0.setPivotX(zlbVar.T * 0.5f);
        FrameLayout frameLayout = zlbVar.j0;
        frameLayout.layout(0, i5, zlbVar.T, frameLayout.getMeasuredHeight() + i5);
        FrameLayout frameLayout2 = zlbVar.l0;
        frameLayout2.layout(0, zlbVar.U - frameLayout2.getMeasuredHeight(), zlbVar.T, zlbVar.U);
        FrameLayout frameLayout3 = zlbVar.n0;
        int i6 = zlbVar.U;
        frameLayout3.layout(0, i6, zlbVar.T, frameLayout3.getMeasuredHeight() + i6);
        zlbVar.m0.layout(0, 0, zlbVar.T, zlbVar.U);
        sz8 sz8Var = zlbVar.u0;
        if (sz8Var != null) {
            sz8Var.layout(0, 0, measuredWidth, measuredHeight);
        }
        zlbVar.s.c.layout(0, 0, measuredWidth, measuredHeight);
        zc1 zc1Var = zlbVar.d1.N;
        if (zc1Var != null) {
            zc1Var.layout(0, 0, zlbVar.T, zlbVar.U);
            zlbVar.d1.y();
        }
        uh8 uh8Var = zlbVar.C1;
        if (uh8Var != null) {
            uh8Var.layout(0, 0, uh8Var.getMeasuredWidth(), zlbVar.C1.getMeasuredHeight());
        }
        dlb dlbVar = zlbVar.w1;
        if (dlbVar != null) {
            dlbVar.layout(0, 0, dlbVar.getMeasuredWidth(), zlbVar.w1.getMeasuredHeight());
        }
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt instanceof r06) {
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
        zlb zlbVar = this.e;
        a(zlbVar.i0, zlbVar.T, zlbVar.U);
        zlbVar.h();
        a(zlbVar.j0, zlbVar.T, bm.M(150.0f));
        a(zlbVar.l0, zlbVar.T, bm.M(220.0f));
        a(zlbVar.n0, zlbVar.T, zlbVar.V);
        a(zlbVar.m0, zlbVar.T, zlbVar.U);
        a(zlbVar.s.c, size, size2);
        sz8 sz8Var = zlbVar.u0;
        if (sz8Var != null) {
            a(sz8Var, size, size2);
        }
        zc1 zc1Var = zlbVar.d1.N;
        if (zc1Var != null) {
            a(zc1Var, zlbVar.T, zlbVar.U);
        }
        uh8 uh8Var = zlbVar.C1;
        if (uh8Var != null) {
            a(uh8Var, size, size2);
        }
        dlb dlbVar = zlbVar.w1;
        if (dlbVar != null) {
            a(dlbVar, size, size2);
        }
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof r06) {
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
        zlb zlbVar = this.e;
        zlbVar.L = i;
        zlbVar.m();
        zlbVar.n.invalidate();
        float i2 = 1.0f - (Utilities.i(getTranslationY() / bm.M(320.0f), 1.0f, 0.0f) * 0.1f);
        setScaleX(i2);
        setScaleY(i2);
    }
}
