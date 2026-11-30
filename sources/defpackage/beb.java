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
public final class beb extends FrameLayout {
    public float a;
    public float b;
    public final Paint c;
    public LinearGradient d;
    public final jeb e;

    public beb(jeb jebVar, Activity activity) {
        super(activity);
        this.e = jebVar;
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
            setBackground(pqb.b0(gl.M(12.0f), -16777216));
        } else {
            setBackground(null);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        boolean drawChild = super.drawChild(canvas, view, j);
        jeb jebVar = this.e;
        if (view == jebVar.i0) {
            if (jebVar.W) {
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
        jeb jebVar = this.e;
        if (jebVar.W) {
            i5 = jebVar.a0;
        } else {
            i5 = 0;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        jebVar.i0.layout(0, 0, jebVar.T, jebVar.U);
        jebVar.i0.setPivotX(jebVar.T * 0.5f);
        FrameLayout frameLayout = jebVar.j0;
        frameLayout.layout(0, i5, jebVar.T, frameLayout.getMeasuredHeight() + i5);
        FrameLayout frameLayout2 = jebVar.l0;
        frameLayout2.layout(0, jebVar.U - frameLayout2.getMeasuredHeight(), jebVar.T, jebVar.U);
        FrameLayout frameLayout3 = jebVar.n0;
        int i6 = jebVar.U;
        frameLayout3.layout(0, i6, jebVar.T, frameLayout3.getMeasuredHeight() + i6);
        jebVar.m0.layout(0, 0, jebVar.T, jebVar.U);
        vs8 vs8Var = jebVar.u0;
        if (vs8Var != null) {
            vs8Var.layout(0, 0, measuredWidth, measuredHeight);
        }
        jebVar.s.c.layout(0, 0, measuredWidth, measuredHeight);
        ob1 ob1Var = jebVar.d1.N;
        if (ob1Var != null) {
            ob1Var.layout(0, 0, jebVar.T, jebVar.U);
            jebVar.d1.y();
        }
        ab8 ab8Var = jebVar.C1;
        if (ab8Var != null) {
            ab8Var.layout(0, 0, ab8Var.getMeasuredWidth(), jebVar.C1.getMeasuredHeight());
        }
        ndb ndbVar = jebVar.w1;
        if (ndbVar != null) {
            ndbVar.layout(0, 0, ndbVar.getMeasuredWidth(), jebVar.w1.getMeasuredHeight());
        }
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt instanceof cv5) {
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
        jeb jebVar = this.e;
        a(jebVar.i0, jebVar.T, jebVar.U);
        jebVar.h();
        a(jebVar.j0, jebVar.T, gl.M(150.0f));
        a(jebVar.l0, jebVar.T, gl.M(220.0f));
        a(jebVar.n0, jebVar.T, jebVar.V);
        a(jebVar.m0, jebVar.T, jebVar.U);
        a(jebVar.s.c, size, size2);
        vs8 vs8Var = jebVar.u0;
        if (vs8Var != null) {
            a(vs8Var, size, size2);
        }
        ob1 ob1Var = jebVar.d1.N;
        if (ob1Var != null) {
            a(ob1Var, jebVar.T, jebVar.U);
        }
        ab8 ab8Var = jebVar.C1;
        if (ab8Var != null) {
            a(ab8Var, size, size2);
        }
        ndb ndbVar = jebVar.w1;
        if (ndbVar != null) {
            a(ndbVar, size, size2);
        }
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof cv5) {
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
        jeb jebVar = this.e;
        jebVar.L = i;
        jebVar.m();
        jebVar.n.invalidate();
        float i2 = 1.0f - (Utilities.i(getTranslationY() / gl.M(320.0f), 1.0f, 0.0f) * 0.1f);
        setScaleX(i2);
        setScaleY(i2);
    }
}
