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
public final class tib extends FrameLayout {
    public float a;
    public float b;
    public final Paint c;
    public LinearGradient d;
    public final bjb e;

    public tib(bjb bjbVar, Activity activity) {
        super(activity);
        this.e = bjbVar;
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
            setBackground(lvb.b0(pl.M(12.0f), -16777216));
        } else {
            setBackground(null);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        boolean drawChild = super.drawChild(canvas, view, j);
        bjb bjbVar = this.e;
        if (view == bjbVar.i0) {
            if (bjbVar.W) {
                f = pl.m;
            } else {
                f = 0.0f;
            }
            LinearGradient linearGradient = this.d;
            Paint paint = this.c;
            if (linearGradient == null) {
                LinearGradient linearGradient2 = new LinearGradient(0.0f, f, 0.0f, f + pl.M(72.0f), new int[]{1073741824, 0}, new float[]{f / (pl.M(72.0f) + f), 1.0f}, Shader.TileMode.CLAMP);
                this.d = linearGradient2;
                paint.setShader(linearGradient2);
            }
            paint.setAlpha(255);
            RectF rectF = pl.P;
            rectF.set(0.0f, 0.0f, getWidth(), pl.M(84.0f) + f);
            canvas.drawRoundRect(rectF, pl.M(12.0f), pl.M(12.0f), paint);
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
        bjb bjbVar = this.e;
        if (bjbVar.W) {
            i5 = bjbVar.a0;
        } else {
            i5 = 0;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        bjbVar.i0.layout(0, 0, bjbVar.T, bjbVar.U);
        bjbVar.i0.setPivotX(bjbVar.T * 0.5f);
        FrameLayout frameLayout = bjbVar.j0;
        frameLayout.layout(0, i5, bjbVar.T, frameLayout.getMeasuredHeight() + i5);
        FrameLayout frameLayout2 = bjbVar.l0;
        frameLayout2.layout(0, bjbVar.U - frameLayout2.getMeasuredHeight(), bjbVar.T, bjbVar.U);
        FrameLayout frameLayout3 = bjbVar.n0;
        int i6 = bjbVar.U;
        frameLayout3.layout(0, i6, bjbVar.T, frameLayout3.getMeasuredHeight() + i6);
        bjbVar.m0.layout(0, 0, bjbVar.T, bjbVar.U);
        fx8 fx8Var = bjbVar.u0;
        if (fx8Var != null) {
            fx8Var.layout(0, 0, measuredWidth, measuredHeight);
        }
        bjbVar.s.c.layout(0, 0, measuredWidth, measuredHeight);
        mc1 mc1Var = bjbVar.d1.N;
        if (mc1Var != null) {
            mc1Var.layout(0, 0, bjbVar.T, bjbVar.U);
            bjbVar.d1.y();
        }
        kf8 kf8Var = bjbVar.C1;
        if (kf8Var != null) {
            kf8Var.layout(0, 0, kf8Var.getMeasuredWidth(), bjbVar.C1.getMeasuredHeight());
        }
        fib fibVar = bjbVar.w1;
        if (fibVar != null) {
            fibVar.layout(0, 0, fibVar.getMeasuredWidth(), bjbVar.w1.getMeasuredHeight());
        }
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt instanceof jy5) {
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
        bjb bjbVar = this.e;
        a(bjbVar.i0, bjbVar.T, bjbVar.U);
        bjbVar.h();
        a(bjbVar.j0, bjbVar.T, pl.M(150.0f));
        a(bjbVar.l0, bjbVar.T, pl.M(220.0f));
        a(bjbVar.n0, bjbVar.T, bjbVar.V);
        a(bjbVar.m0, bjbVar.T, bjbVar.U);
        a(bjbVar.s.c, size, size2);
        fx8 fx8Var = bjbVar.u0;
        if (fx8Var != null) {
            a(fx8Var, size, size2);
        }
        mc1 mc1Var = bjbVar.d1.N;
        if (mc1Var != null) {
            a(mc1Var, bjbVar.T, bjbVar.U);
        }
        kf8 kf8Var = bjbVar.C1;
        if (kf8Var != null) {
            a(kf8Var, size, size2);
        }
        fib fibVar = bjbVar.w1;
        if (fibVar != null) {
            a(fibVar, size, size2);
        }
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof jy5) {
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
        bjb bjbVar = this.e;
        bjbVar.L = i;
        bjbVar.m();
        bjbVar.n.invalidate();
        float i2 = 1.0f - (Utilities.i(getTranslationY() / pl.M(320.0f), 1.0f, 0.0f) * 0.1f);
        setScaleX(i2);
        setScaleY(i2);
    }
}
