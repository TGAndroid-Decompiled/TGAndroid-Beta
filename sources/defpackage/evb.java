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
public final class evb extends FrameLayout {
    public float a;
    public float b;
    public final Paint c;
    public LinearGradient d;
    public final lvb e;

    public evb(lvb lvbVar, Activity activity) {
        super(activity);
        this.e = lvbVar;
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
            setBackground(ord.Z(an.M(12.0f), -16777216));
        } else {
            setBackground(null);
        }
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        float f;
        boolean drawChild = super.drawChild(canvas, view, j);
        lvb lvbVar = this.e;
        if (view == lvbVar.l0) {
            if (lvbVar.Z) {
                f = an.m;
            } else {
                f = 0.0f;
            }
            LinearGradient linearGradient = this.d;
            Paint paint = this.c;
            if (linearGradient == null) {
                LinearGradient linearGradient2 = new LinearGradient(0.0f, f, 0.0f, f + an.M(72.0f), new int[]{1073741824, 0}, new float[]{f / (an.M(72.0f) + f), 1.0f}, Shader.TileMode.CLAMP);
                this.d = linearGradient2;
                paint.setShader(linearGradient2);
            }
            paint.setAlpha(255);
            RectF rectF = an.P;
            rectF.set(0.0f, 0.0f, getWidth(), an.M(84.0f) + f);
            canvas.drawRoundRect(rectF, an.M(12.0f), an.M(12.0f), paint);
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
        lvb lvbVar = this.e;
        if (lvbVar.Z) {
            i5 = lvbVar.d0;
        } else {
            i5 = 0;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        lvbVar.l0.layout(0, 0, lvbVar.W, lvbVar.X);
        lvbVar.l0.setPivotX(lvbVar.W * 0.5f);
        FrameLayout frameLayout = lvbVar.m0;
        frameLayout.layout(0, i5, lvbVar.W, frameLayout.getMeasuredHeight() + i5);
        FrameLayout frameLayout2 = lvbVar.o0;
        frameLayout2.layout(0, lvbVar.X - frameLayout2.getMeasuredHeight(), lvbVar.W, lvbVar.X);
        FrameLayout frameLayout3 = lvbVar.q0;
        int i6 = lvbVar.X;
        frameLayout3.layout(0, i6, lvbVar.W, frameLayout3.getMeasuredHeight() + i6);
        lvbVar.p0.layout(0, 0, lvbVar.W, lvbVar.X);
        u79 u79Var = lvbVar.x0;
        if (u79Var != null) {
            u79Var.layout(0, 0, measuredWidth, measuredHeight);
        }
        lvbVar.s.c.layout(0, 0, measuredWidth, measuredHeight);
        je1 je1Var = lvbVar.g1.Q;
        if (je1Var != null) {
            je1Var.layout(0, 0, lvbVar.W, lvbVar.X);
            lvbVar.g1.y();
        }
        sp8 sp8Var = lvbVar.F1;
        if (sp8Var != null) {
            sp8Var.layout(0, 0, sp8Var.getMeasuredWidth(), lvbVar.F1.getMeasuredHeight());
        }
        qub qubVar = lvbVar.z1;
        if (qubVar != null) {
            qubVar.layout(0, 0, qubVar.getMeasuredWidth(), lvbVar.z1.getMeasuredHeight());
        }
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt instanceof u66) {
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
        lvb lvbVar = this.e;
        a(lvbVar.l0, lvbVar.W, lvbVar.X);
        lvbVar.h();
        a(lvbVar.m0, lvbVar.W, an.M(150.0f));
        a(lvbVar.o0, lvbVar.W, an.M(220.0f));
        a(lvbVar.q0, lvbVar.W, lvbVar.Y);
        a(lvbVar.p0, lvbVar.W, lvbVar.X);
        a(lvbVar.s.c, size, size2);
        u79 u79Var = lvbVar.x0;
        if (u79Var != null) {
            a(u79Var, size, size2);
        }
        je1 je1Var = lvbVar.g1.Q;
        if (je1Var != null) {
            a(je1Var, lvbVar.W, lvbVar.X);
        }
        sp8 sp8Var = lvbVar.F1;
        if (sp8Var != null) {
            a(sp8Var, size, size2);
        }
        qub qubVar = lvbVar.z1;
        if (qubVar != null) {
            a(qubVar, size, size2);
        }
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof u66) {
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
        lvb lvbVar = this.e;
        lvbVar.O = i;
        lvbVar.m();
        lvbVar.n.invalidate();
        float i2 = 1.0f - (Utilities.i(getTranslationY() / an.M(320.0f), 1.0f, 0.0f) * 0.1f);
        setScaleX(i2);
        setScaleY(i2);
    }
}
