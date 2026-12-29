package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
public class ld9 extends FrameLayout implements rle {
    public static final gd7 L;
    public static final gd7 M;
    public static final gd7 N;
    public static final gd7 O;
    public long H;
    public final r92 I;
    public float J;
    public ValueAnimator K;
    public boolean a;
    public final int b;
    public final kd9 c;
    public final eh0 d;
    public final bwa e;
    public final cg0 f;
    public final cg0 h;
    public int n;
    public final sd0 r;
    public final View s;
    public final wbb w;
    public final ule x;
    public final boolean y;

    static {
        int i = yle.s6;
        L = new gd7(2131232249, i);
        gd7 gd7Var = new gd7(2131232338, i);
        gd7Var.g = 16;
        gd7Var.h = 16;
        gd7Var.i = 5.66f;
        M = gd7Var;
        int i2 = yle.Qk;
        N = new gd7(2131231985, i2);
        O = new gd7(2131231958, i2);
    }

    public ld9(int i, int i2, ule uleVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        this.r = new sd0((ule) null);
        this.J = 1.0f;
        this.y = i;
        this.b = i2;
        this.x = uleVar;
        this.I = new r92(this, uleVar);
        setLayoutParams(new oh9(-1, nm.M(50.0f)));
        if (i == 1) {
            i3 = 48;
        } else {
            i3 = 34;
        }
        kd9 kd9Var = new kd9(this, context, i);
        this.c = kd9Var;
        float f5 = i3;
        kd9Var.setRoundRadius(nm.M(f5));
        addView(kd9Var, euh.i(f5, f5, 8388627, 10.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            setClipChildren(false);
        }
        eh0 eh0Var = new eh0(context, (byte) 4);
        this.d = eh0Var;
        ex7.i(eh0Var);
        eh0Var.setTextSize(16);
        ane.W(eh0Var, yle.y8, uleVar);
        eh0Var.setEllipsizeByGradient(true);
        eh0Var.setImportantForAccessibility(2);
        eh0Var.setRightPadding(nm.M(30.0f));
        if (fj6.a0) {
            f = nm.M(30.0f);
        } else {
            f = 0.0f;
        }
        eh0Var.setTranslationX(f);
        eh0Var.setRightDrawableOutside(true);
        if (i == 1) {
            f2 = 7.66f;
            f3 = 73.0f;
        } else {
            f2 = 5.33f;
            f3 = 55.0f;
        }
        float f6 = f3;
        addView(eh0Var, euh.i(-1.0f, -2.0f, 55, f6, f2, 12.0f, 0.0f));
        wbb wbbVar = new wbb(this);
        this.w = wbbVar;
        eh0Var.setDrawablePadding(nm.M(3.0f));
        eh0Var.i(wbbVar.a);
        bwa bwaVar = new bwa(context);
        this.e = bwaVar;
        bwaVar.setTextSize(13);
        ane.W(bwaVar, yle.s6, uleVar);
        bwaVar.setEllipsizeByGradient(true);
        bwaVar.setImportantForAccessibility(2);
        bwaVar.setTranslationX(fj6.a0 ? nm.M(30.0f) : 0.0f);
        if (i == 1) {
            f4 = 24.0f;
        } else {
            f4 = 19.0f;
        }
        addView(bwaVar, euh.i(-1.0f, -2.0f, 55, f6, f4, 20.0f, 0.0f));
        if (z2) {
            cg0 cg0Var = new cg0(context);
            this.f = cg0Var;
            addView(cg0Var, euh.i(24.0f, 24.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
            cg0 cg0Var2 = new cg0(context);
            this.h = cg0Var2;
            addView(cg0Var2, euh.i(22.0f, 35.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
        }
        if (z) {
            View view = new View(context);
            this.s = view;
            view.setBackground(yle.L0(false));
            addView(view, euh.c(-1.0f, -1));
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
            ofFloat.addUpdateListener(new h09(this, (byte) 9));
            this.K.addListener(new t7(this, f, (byte) 6));
            this.K.setInterpolator(i63.h);
            this.K.setDuration(420L);
            this.K.start();
            return;
        }
        this.J = f;
        invalidate();
    }

    public final void c(defpackage.k2d r20, defpackage.bxb r21, org.telegram.tgnet.TLRPC.Reaction r22, boolean r23, long r24, org.telegram.tgnet.tl.TL_stories.StoryItem r26, boolean r27, boolean r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ld9.c(k2d, bxb, org.telegram.tgnet.TLRPC$Reaction, boolean, long, org.telegram.tgnet.tl.TL_stories$StoryItem, boolean, boolean, boolean):void");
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
            float M2 = nm.M(f);
            boolean z2 = fj6.a0;
            ule uleVar = this.x;
            if (z2) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M2, getMeasuredHeight() - 1, yle.V0(uleVar));
            } else {
                canvas.drawLine(M2, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, yle.V0(uleVar));
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public float getAlphaInternal() {
        return this.J;
    }

    public ule getResourcesProvider() {
        return this.x;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.w.a.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.w.a.b();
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(i3), 1073741824));
    }

    public void setUserReaction(cic cicVar) {
        bxb O0;
        k2d k2dVar;
        if (cicVar == null) {
            return;
        }
        long G1 = dc7.G1(cicVar.peer_id);
        int i = (G1 > 0L ? 1 : (G1 == 0L ? 0 : -1));
        int i2 = this.b;
        if (i > 0) {
            k2dVar = mk7.w1(i2).b2(Long.valueOf(G1));
            O0 = null;
        } else {
            O0 = mk7.w1(i2).O0(Long.valueOf(-G1));
            k2dVar = null;
        }
        c(k2dVar, O0, cicVar.reaction, false, cicVar.date, null, false, cicVar.dateIsSeen, false);
    }

    @Override
    public final void updateColors() {
        boolean z;
        int i;
        wbb wbbVar = this.w;
        if (wbbVar != null) {
            try {
                an anVar = wbbVar.a;
                if (anVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && anVar.J != null) {
                    if (this.y) {
                        i = yle.A6;
                    } else {
                        i = yle.t9;
                    }
                    anVar.k(Integer.valueOf(yle.u0(i, this.x)));
                    eh0 eh0Var = this.d;
                    if (eh0Var != null) {
                        eh0Var.invalidate();
                    }
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(long j) {
    }
}
