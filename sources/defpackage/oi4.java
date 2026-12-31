package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
public final class oi4 extends View {
    public float H;
    public float I;
    public float J;
    public boolean K;
    public boolean L;
    public int M;
    public int N;
    public StaticLayout O;
    public StaticLayout P;
    public StaticLayout Q;
    public CharSequence R;
    public ln S;
    public StaticLayout T;
    public ln U;
    public StaticLayout V;
    public ln W;
    public ValueAnimator a;
    public StaticLayout a0;
    public mi4 b;
    public boolean b0;
    public int c;
    public boolean c0;
    public int d;
    public boolean d0;
    public int e;
    public float e0;
    public final RectF f;
    public int f0;
    public int g0;
    public CharSequence h;
    public int h0;
    public float i0;
    public float j0;
    public float k0;
    public float l0;
    public float m0;
    public boolean n;
    public float n0;
    public float o0;
    public boolean p0;
    public final qi4 q0;
    public ln r;
    public StaticLayout s;
    public int w;
    public boolean x;
    public float y;

    public oi4(qi4 qi4Var, Context context) {
        super(context);
        this.q0 = qi4Var;
        this.f = new RectF();
        this.M = -1;
    }

    public final void a() {
        this.x = false;
        this.L = false;
        this.b0 = false;
        this.K = false;
        this.d0 = false;
        this.a = null;
        invalidate();
    }

    public final void b(float f, int i) {
        if (i == 6) {
            this.H = 0.0f;
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, pm.M(f));
        ofFloat.addUpdateListener(new hi4(this, (byte) 1));
        animatorSet.playTogether(ofFloat);
        animatorSet.setDuration(50L);
        animatorSet.addListener(new ni4(this, i, f, (byte) 0));
        animatorSet.start();
    }

    @Override
    public int getId() {
        return this.b.a;
    }

    @Override
    public final void onAttachedToWindow() {
        int i;
        int i2;
        int i3;
        this.p0 = true;
        super.onAttachedToWindow();
        int i4 = 26;
        if (this.b.g) {
            i = 26;
        } else {
            i = 0;
        }
        this.r = pn.update(i, this, this.r, this.s);
        if (this.b.g) {
            i2 = 26;
        } else {
            i2 = 0;
        }
        this.S = pn.update(i2, this, this.S, this.T);
        if (this.b.g) {
            i3 = 26;
        } else {
            i3 = 0;
        }
        this.U = pn.update(i3, this, this.U, this.V);
        if (!this.b.g) {
            i4 = 0;
        }
        this.W = pn.update(i4, this, this.W, this.a0);
    }

    @Override
    public final void onDetachedFromWindow() {
        this.p0 = false;
        super.onDetachedFromWindow();
        this.x = false;
        this.L = false;
        this.b0 = false;
        this.K = false;
        this.d0 = false;
        ValueAnimator valueAnimator = this.a;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.a.removeAllUpdateListeners();
            this.a.cancel();
            this.a = null;
        }
        invalidate();
        pn.release(this, this.r);
        pn.release(this, this.S);
        pn.release(this, this.U);
        pn.release(this, this.W);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r42) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oi4.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        int i;
        int i2;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        mi4 mi4Var = this.b;
        if (mi4Var != null && (i2 = this.q0.P) != -1 && mi4Var.a == i2) {
            z = true;
        } else {
            z = false;
        }
        accessibilityNodeInfo.setSelected(z);
        accessibilityNodeInfo.addAction(16);
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, rf6.M0(2131754811, null)));
        if (this.b != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.b.b);
            mi4 mi4Var2 = this.b;
            if (mi4Var2 != null) {
                i = mi4Var2.d;
            } else {
                i = 0;
            }
            if (i > 0) {
                sb.append("\n");
                sb.append(rf6.G(i, "AccDescrUnreadCount", new Object[0]));
            }
            accessibilityNodeInfo.setContentDescription(sb);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(pm.M(24.0f) + this.b.a(false) + this.q0.R, View.MeasureSpec.getSize(i2));
    }
}
