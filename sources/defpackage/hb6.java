package defpackage;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
public final class hb6 implements View.OnTouchListener {
    public static final int K = ViewConfiguration.getTapTimeout();
    public boolean H;
    public boolean I;
    public final vt3 J;
    public final m90 a;
    public final AccelerateInterpolator b;
    public final vt3 c;
    public o1 d;
    public final float[] e;
    public final float[] f;
    public final int h;
    public final float[] n;
    public final float[] r;
    public final float[] s;
    public boolean w;
    public boolean x;
    public boolean y;

    public hb6(vt3 vt3Var) {
        ?? obj = new Object();
        obj.d = Long.MIN_VALUE;
        obj.f = -1L;
        obj.e = 0L;
        this.a = obj;
        this.b = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.e = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.f = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.n = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.r = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.s = fArr5;
        this.c = vt3Var;
        float f = Resources.getSystem().getDisplayMetrics().density;
        float f2 = ((int) ((1575.0f * f) + 0.5f)) / 1000.0f;
        fArr5[0] = f2;
        fArr5[1] = f2;
        float f3 = ((int) ((f * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f3;
        fArr4[1] = f3;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.h = K;
        obj.a = (short) 500;
        obj.b = (short) 500;
        this.J = vt3Var;
    }

    public static float b(float f, float f2, float f3) {
        if (f > f3) {
            return f3;
        }
        if (f < f2) {
            return f2;
        }
        return f;
    }

    public final float a(float r4, float r5, float r6, int r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hb6.a(float, float, float, int):float");
    }

    public final float c(float f, float f2) {
        if (f2 != 0.0f && f < f2) {
            if (f >= 0.0f) {
                return 1.0f - (f / f2);
            }
            if (this.H) {
                return 1.0f;
            }
        }
        return 0.0f;
    }

    public final void d() {
        short s = 0;
        if (this.x) {
            this.H = false;
            return;
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        m90 m90Var = this.a;
        int i = (int) (currentAnimationTimeMillis - m90Var.d);
        short s2 = m90Var.b;
        if (i > s2) {
            s = s2;
        } else if (i >= 0) {
            s = i;
        }
        m90Var.h = s;
        m90Var.g = m90Var.a(currentAnimationTimeMillis);
        m90Var.f = currentAnimationTimeMillis;
    }

    public final boolean e() {
        vt3 vt3Var;
        int count;
        float f = this.a.c;
        int abs = (int) (f / Math.abs(f));
        if (abs != 0 && (count = (vt3Var = this.J).getCount()) != 0) {
            int childCount = vt3Var.getChildCount();
            int firstVisiblePosition = vt3Var.getFirstVisiblePosition();
            int i = firstVisiblePosition + childCount;
            if (abs <= 0 ? !(abs >= 0 || (firstVisiblePosition <= 0 && vt3Var.getChildAt(0).getTop() >= 0)) : !(i >= count && vt3Var.getChildAt(childCount - 1).getBottom() <= vt3Var.getHeight())) {
                return true;
            }
        }
        return false;
    }

    @Override
    public final boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hb6.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
