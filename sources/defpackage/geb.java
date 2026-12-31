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
public final class geb extends FrameLayout {
    public float a;
    public float b;
    public final Paint c;
    public LinearGradient d;
    public final neb e;

    public geb(neb nebVar, Activity activity) {
        super(activity);
        this.e = nebVar;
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
            setBackground(ave.Z(pm.M(12.0f), -16777216));
        } else {
            setBackground(null);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        boolean drawChild = super.drawChild(canvas, view, j);
        neb nebVar = this.e;
        if (view == nebVar.l0) {
            if (nebVar.Z) {
                f = pm.m;
            } else {
                f = 0.0f;
            }
            LinearGradient linearGradient = this.d;
            Paint paint = this.c;
            if (linearGradient == null) {
                LinearGradient linearGradient2 = new LinearGradient(0.0f, f, 0.0f, f + pm.M(72.0f), new int[]{1073741824, 0}, new float[]{f / (pm.M(72.0f) + f), 1.0f}, Shader.TileMode.CLAMP);
                this.d = linearGradient2;
                paint.setShader(linearGradient2);
            }
            paint.setAlpha(255);
            RectF rectF = pm.P;
            rectF.set(0.0f, 0.0f, getWidth(), pm.M(84.0f) + f);
            canvas.drawRoundRect(rectF, pm.M(12.0f), pm.M(12.0f), paint);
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
        neb nebVar = this.e;
        if (nebVar.Z) {
            i5 = nebVar.d0;
        } else {
            i5 = 0;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        nebVar.l0.layout(0, 0, nebVar.W, nebVar.X);
        nebVar.l0.setPivotX(nebVar.W * 0.5f);
        FrameLayout frameLayout = nebVar.m0;
        frameLayout.layout(0, i5, nebVar.W, frameLayout.getMeasuredHeight() + i5);
        FrameLayout frameLayout2 = nebVar.o0;
        frameLayout2.layout(0, nebVar.X - frameLayout2.getMeasuredHeight(), nebVar.W, nebVar.X);
        FrameLayout frameLayout3 = nebVar.q0;
        int i6 = nebVar.X;
        frameLayout3.layout(0, i6, nebVar.W, frameLayout3.getMeasuredHeight() + i6);
        nebVar.p0.layout(0, 0, nebVar.W, nebVar.X);
        ti8 ti8Var = nebVar.x0;
        if (ti8Var != null) {
            ti8Var.layout(0, 0, measuredWidth, measuredHeight);
        }
        nebVar.s.c.layout(0, 0, measuredWidth, measuredHeight);
        mc1 mc1Var = nebVar.g1.Q;
        if (mc1Var != null) {
            mc1Var.layout(0, 0, nebVar.W, nebVar.X);
            nebVar.g1.y();
        }
        ge8 ge8Var = nebVar.F1;
        if (ge8Var != null) {
            ge8Var.layout(0, 0, ge8Var.getMeasuredWidth(), nebVar.F1.getMeasuredHeight());
        }
        sdb sdbVar = nebVar.z1;
        if (sdbVar != null) {
            sdbVar.layout(0, 0, sdbVar.getMeasuredWidth(), nebVar.z1.getMeasuredHeight());
        }
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt instanceof sx5) {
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
        neb nebVar = this.e;
        a(nebVar.l0, nebVar.W, nebVar.X);
        nebVar.h();
        a(nebVar.m0, nebVar.W, pm.M(150.0f));
        a(nebVar.o0, nebVar.W, pm.M(220.0f));
        a(nebVar.q0, nebVar.W, nebVar.Y);
        a(nebVar.p0, nebVar.W, nebVar.X);
        a(nebVar.s.c, size, size2);
        ti8 ti8Var = nebVar.x0;
        if (ti8Var != null) {
            a(ti8Var, size, size2);
        }
        mc1 mc1Var = nebVar.g1.Q;
        if (mc1Var != null) {
            a(mc1Var, nebVar.W, nebVar.X);
        }
        ge8 ge8Var = nebVar.F1;
        if (ge8Var != null) {
            a(ge8Var, size, size2);
        }
        sdb sdbVar = nebVar.z1;
        if (sdbVar != null) {
            a(sdbVar, size, size2);
        }
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof sx5) {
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
        neb nebVar = this.e;
        nebVar.O = i;
        nebVar.m();
        nebVar.n.invalidate();
        float i2 = 1.0f - (Utilities.i(getTranslationY() / pm.M(320.0f), 1.0f, 0.0f) * 0.1f);
        setScaleX(i2);
        setScaleY(i2);
    }
}
