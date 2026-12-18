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
public final class jtb extends FrameLayout {
    public float a;
    public float b;
    public final Paint c;
    public LinearGradient d;
    public final qtb e;

    public jtb(qtb qtbVar, Activity activity) {
        super(activity);
        this.e = qtbVar;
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
            setBackground(j6c.Y(cm.M(12.0f), -16777216));
        } else {
            setBackground(null);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        boolean drawChild = super.drawChild(canvas, view, j);
        qtb qtbVar = this.e;
        if (view == qtbVar.l0) {
            if (qtbVar.Z) {
                f = cm.m;
            } else {
                f = 0.0f;
            }
            LinearGradient linearGradient = this.d;
            Paint paint = this.c;
            if (linearGradient == null) {
                LinearGradient linearGradient2 = new LinearGradient(0.0f, f, 0.0f, f + cm.M(72.0f), new int[]{1073741824, 0}, new float[]{f / (cm.M(72.0f) + f), 1.0f}, Shader.TileMode.CLAMP);
                this.d = linearGradient2;
                paint.setShader(linearGradient2);
            }
            paint.setAlpha(255);
            RectF rectF = cm.P;
            rectF.set(0.0f, 0.0f, getWidth(), cm.M(84.0f) + f);
            canvas.drawRoundRect(rectF, cm.M(12.0f), cm.M(12.0f), paint);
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
        qtb qtbVar = this.e;
        if (qtbVar.Z) {
            i5 = qtbVar.d0;
        } else {
            i5 = 0;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        qtbVar.l0.layout(0, 0, qtbVar.W, qtbVar.X);
        qtbVar.l0.setPivotX(qtbVar.W * 0.5f);
        FrameLayout frameLayout = qtbVar.m0;
        frameLayout.layout(0, i5, qtbVar.W, frameLayout.getMeasuredHeight() + i5);
        FrameLayout frameLayout2 = qtbVar.o0;
        frameLayout2.layout(0, qtbVar.X - frameLayout2.getMeasuredHeight(), qtbVar.W, qtbVar.X);
        FrameLayout frameLayout3 = qtbVar.q0;
        int i6 = qtbVar.X;
        frameLayout3.layout(0, i6, qtbVar.W, frameLayout3.getMeasuredHeight() + i6);
        qtbVar.p0.layout(0, 0, qtbVar.W, qtbVar.X);
        l69 l69Var = qtbVar.x0;
        if (l69Var != null) {
            l69Var.layout(0, 0, measuredWidth, measuredHeight);
        }
        qtbVar.s.c.layout(0, 0, measuredWidth, measuredHeight);
        qd1 qd1Var = qtbVar.g1.Q;
        if (qd1Var != null) {
            qd1Var.layout(0, 0, qtbVar.W, qtbVar.X);
            qtbVar.g1.y();
        }
        ko8 ko8Var = qtbVar.F1;
        if (ko8Var != null) {
            ko8Var.layout(0, 0, ko8Var.getMeasuredWidth(), qtbVar.F1.getMeasuredHeight());
        }
        vsb vsbVar = qtbVar.z1;
        if (vsbVar != null) {
            vsbVar.layout(0, 0, vsbVar.getMeasuredWidth(), qtbVar.z1.getMeasuredHeight());
        }
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt instanceof u56) {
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
        qtb qtbVar = this.e;
        a(qtbVar.l0, qtbVar.W, qtbVar.X);
        qtbVar.h();
        a(qtbVar.m0, qtbVar.W, cm.M(150.0f));
        a(qtbVar.o0, qtbVar.W, cm.M(220.0f));
        a(qtbVar.q0, qtbVar.W, qtbVar.Y);
        a(qtbVar.p0, qtbVar.W, qtbVar.X);
        a(qtbVar.s.c, size, size2);
        l69 l69Var = qtbVar.x0;
        if (l69Var != null) {
            a(l69Var, size, size2);
        }
        qd1 qd1Var = qtbVar.g1.Q;
        if (qd1Var != null) {
            a(qd1Var, qtbVar.W, qtbVar.X);
        }
        ko8 ko8Var = qtbVar.F1;
        if (ko8Var != null) {
            a(ko8Var, size, size2);
        }
        vsb vsbVar = qtbVar.z1;
        if (vsbVar != null) {
            a(vsbVar, size, size2);
        }
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof u56) {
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
        qtb qtbVar = this.e;
        qtbVar.O = i;
        qtbVar.m();
        qtbVar.n.invalidate();
        float i2 = 1.0f - (Utilities.i(getTranslationY() / cm.M(320.0f), 1.0f, 0.0f) * 0.1f);
        setScaleX(i2);
        setScaleY(i2);
    }
}
