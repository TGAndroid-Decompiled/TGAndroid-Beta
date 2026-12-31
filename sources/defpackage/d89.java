package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
public class d89 extends FrameLayout implements tue {
    public static final c97 L;
    public static final c97 M;
    public static final c97 N;
    public static final c97 O;
    public long H;
    public final k82 I;
    public float J;
    public ValueAnimator K;
    public boolean a;
    public final int b;
    public final c89 c;
    public final yg0 d;
    public final kpa e;
    public final wf0 f;
    public final wf0 h;
    public int n;
    public final nd0 r;
    public final View s;
    public final k49 w;
    public final wue x;
    public final boolean y;

    static {
        int i = ave.s6;
        L = new c97(2131232249, i);
        c97 c97Var = new c97(2131232338, i);
        c97Var.g = 16;
        c97Var.h = 16;
        c97Var.i = 5.66f;
        M = c97Var;
        int i2 = ave.Qk;
        N = new c97(2131231985, i2);
        O = new c97(2131231958, i2);
    }

    public d89(int i, int i2, wue wueVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        this.r = new nd0((wue) null);
        this.J = 1.0f;
        this.y = i;
        this.b = i2;
        this.x = wueVar;
        this.I = new k82(this, wueVar);
        setLayoutParams(new dc9(-1, pm.M(50.0f)));
        if (i == 1) {
            i3 = 48;
        } else {
            i3 = 34;
        }
        c89 c89Var = new c89(this, context, i);
        this.c = c89Var;
        float f5 = i3;
        c89Var.setRoundRadius(pm.M(f5));
        addView(c89Var, g2i.i(f5, f5, 8388627, 10.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            setClipChildren(false);
        }
        yg0 yg0Var = new yg0(context, (byte) 4);
        this.d = yg0Var;
        ws7.i(yg0Var);
        yg0Var.setTextSize(16);
        bwe.W(yg0Var, ave.y8, wueVar);
        yg0Var.setEllipsizeByGradient(true);
        yg0Var.setImportantForAccessibility(2);
        yg0Var.setRightPadding(pm.M(30.0f));
        if (rf6.a0) {
            f = pm.M(30.0f);
        } else {
            f = 0.0f;
        }
        yg0Var.setTranslationX(f);
        yg0Var.setRightDrawableOutside(true);
        if (i == 1) {
            f2 = 7.66f;
            f3 = 73.0f;
        } else {
            f2 = 5.33f;
            f3 = 55.0f;
        }
        float f6 = f3;
        addView(yg0Var, g2i.i(-1.0f, -2.0f, 55, f6, f2, 12.0f, 0.0f));
        k49 k49Var = new k49(this);
        this.w = k49Var;
        yg0Var.setDrawablePadding(pm.M(3.0f));
        yg0Var.i((cn) k49Var.b);
        kpa kpaVar = new kpa(context);
        this.e = kpaVar;
        kpaVar.setTextSize(13);
        bwe.W(kpaVar, ave.s6, wueVar);
        kpaVar.setEllipsizeByGradient(true);
        kpaVar.setImportantForAccessibility(2);
        kpaVar.setTranslationX(rf6.a0 ? pm.M(30.0f) : 0.0f);
        if (i == 1) {
            f4 = 24.0f;
        } else {
            f4 = 19.0f;
        }
        addView(kpaVar, g2i.i(-1.0f, -2.0f, 55, f6, f4, 20.0f, 0.0f));
        if (z2) {
            wf0 wf0Var = new wf0(context);
            this.f = wf0Var;
            addView(wf0Var, g2i.i(24.0f, 24.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
            wf0 wf0Var2 = new wf0(context);
            this.h = wf0Var2;
            addView(wf0Var2, g2i.i(22.0f, 35.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
        }
        if (z) {
            View view = new View(context);
            this.s = view;
            view.setBackground(ave.L0(false));
            addView(view, g2i.c(-1.0f, -1));
        }
    }

    public final void a(boolean z, float f) {
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.K = null;
        }
        if (z) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.J, f);
            this.K = ofFloat;
            ofFloat.addUpdateListener(new gv8(this, (byte) 9));
            this.K.addListener(new v7(this, f, (byte) 6));
            this.K.setInterpolator(t43.h);
            this.K.setDuration(420L);
            this.K.start();
            return;
        }
        this.J = f;
        invalidate();
    }

    public final void c(defpackage.s8d r20, defpackage.iqb r21, defpackage.qqc r22, boolean r23, long r24, defpackage.e0d r26, boolean r27, boolean r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d89.c(s8d, iqb, qqc, boolean, long, e0d, boolean, boolean, boolean):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float f;
        if (this.J < 1.0f) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (this.J * 255.0f), 31);
            z = true;
        } else {
            z = false;
        }
        super.dispatchDraw(canvas);
        if (this.a) {
            if (this.y) {
                f = 73.0f;
            } else {
                f = 55.0f;
            }
            float M2 = pm.M(f);
            boolean z2 = rf6.a0;
            wue wueVar = this.x;
            if (z2) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M2, getMeasuredHeight() - 1, ave.V0(wueVar));
            } else {
                canvas.drawLine(M2, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, ave.V0(wueVar));
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public float getAlphaInternal() {
        return this.J;
    }

    public wue getResourcesProvider() {
        return this.x;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ((cn) this.w.b).a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ((cn) this.w.b).b();
        this.I.g();
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        if (!this.y) {
            i3 = 50;
        } else {
            i3 = 58;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pm.M(i3), 1073741824));
    }

    public void setUserReaction(rgc rgcVar) {
        iqb O0;
        s8d s8dVar;
        if (rgcVar == null) {
            return;
        }
        long G1 = z77.G1(rgcVar.peer_id);
        int i = (G1 > 0L ? 1 : (G1 == 0L ? 0 : -1));
        int i2 = this.b;
        if (i > 0) {
            s8dVar = gg7.w1(i2).b2(Long.valueOf(G1));
            O0 = null;
        } else {
            O0 = gg7.w1(i2).O0(Long.valueOf(-G1));
            s8dVar = null;
        }
        c(s8dVar, O0, rgcVar.reaction, false, rgcVar.date, null, false, rgcVar.dateIsSeen, false);
    }

    @Override
    public final void updateColors() {
        boolean z;
        int i;
        k49 k49Var = this.w;
        if (k49Var != null) {
            try {
                cn cnVar = (cn) k49Var.b;
                if (cnVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && cnVar.J != null) {
                    if (this.y) {
                        i = ave.A6;
                    } else {
                        i = ave.t9;
                    }
                    cnVar.k(Integer.valueOf(ave.u0(i, this.x)));
                    yg0 yg0Var = this.d;
                    if (yg0Var != null) {
                        yg0Var.invalidate();
                    }
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(long j) {
    }
}
