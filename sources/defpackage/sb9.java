package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
public class sb9 extends FrameLayout implements tie {
    public static final ac7 L;
    public static final ac7 M;
    public static final ac7 N;
    public static final ac7 O;
    public long H;
    public final q92 I;
    public float J;
    public ValueAnimator K;
    public boolean a;
    public final int b;
    public final rb9 c;
    public final eh0 d;
    public final hua e;
    public final cg0 f;
    public final cg0 h;
    public int n;
    public final sd0 r;
    public final View s;
    public final dab w;
    public final wie x;
    public final boolean y;

    static {
        int i = aje.s6;
        L = new ac7(2131232249, i);
        ac7 ac7Var = new ac7(2131232338, i);
        ac7Var.g = 16;
        ac7Var.h = 16;
        ac7Var.i = 5.66f;
        M = ac7Var;
        int i2 = aje.Qk;
        N = new ac7(2131231985, i2);
        O = new ac7(2131231958, i2);
    }

    public sb9(int i, int i2, wie wieVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        this.r = new sd0((wie) null);
        this.J = 1.0f;
        this.y = i;
        this.b = i2;
        this.x = wieVar;
        this.I = new q92(this, wieVar);
        setLayoutParams(new wf9(-1, nm.M(50.0f)));
        if (i == 1) {
            i3 = 48;
        } else {
            i3 = 34;
        }
        rb9 rb9Var = new rb9(this, context, i);
        this.c = rb9Var;
        float f5 = i3;
        rb9Var.setRoundRadius(nm.M(f5));
        addView(rb9Var, nqh.i(f5, f5, 8388627, 10.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            setClipChildren(false);
        }
        eh0 eh0Var = new eh0(context, (byte) 4);
        this.d = eh0Var;
        yv7.i(eh0Var);
        eh0Var.setTextSize(16);
        cke.W(eh0Var, aje.y8, wieVar);
        eh0Var.setEllipsizeByGradient(true);
        eh0Var.setImportantForAccessibility(2);
        eh0Var.setRightPadding(nm.M(30.0f));
        if (ki6.a0) {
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
        addView(eh0Var, nqh.i(-1.0f, -2.0f, 55, f6, f2, 12.0f, 0.0f));
        dab dabVar = new dab(this);
        this.w = dabVar;
        eh0Var.setDrawablePadding(nm.M(3.0f));
        eh0Var.i(dabVar.a);
        hua huaVar = new hua(context);
        this.e = huaVar;
        huaVar.setTextSize(13);
        cke.W(huaVar, aje.s6, wieVar);
        huaVar.setEllipsizeByGradient(true);
        huaVar.setImportantForAccessibility(2);
        huaVar.setTranslationX(ki6.a0 ? nm.M(30.0f) : 0.0f);
        if (i == 1) {
            f4 = 24.0f;
        } else {
            f4 = 19.0f;
        }
        addView(huaVar, nqh.i(-1.0f, -2.0f, 55, f6, f4, 20.0f, 0.0f));
        if (z2) {
            cg0 cg0Var = new cg0(context);
            this.f = cg0Var;
            addView(cg0Var, nqh.i(24.0f, 24.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
            cg0 cg0Var2 = new cg0(context);
            this.h = cg0Var2;
            addView(cg0Var2, nqh.i(22.0f, 35.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
        }
        if (z) {
            View view = new View(context);
            this.s = view;
            view.setBackground(aje.L0(false));
            addView(view, nqh.c(-1.0f, -1));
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
            ofFloat.addUpdateListener(new py8(this, (byte) 9));
            this.K.addListener(new t7(this, f, (byte) 6));
            this.K.setInterpolator(h63.h);
            this.K.setDuration(420L);
            this.K.start();
            return;
        }
        this.J = f;
        invalidate();
    }

    public final void c(defpackage.qzc r20, defpackage.tub r21, org.telegram.tgnet.TLRPC.Reaction r22, boolean r23, long r24, org.telegram.tgnet.tl.TL_stories.StoryItem r26, boolean r27, boolean r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sb9.c(qzc, tub, org.telegram.tgnet.TLRPC$Reaction, boolean, long, org.telegram.tgnet.tl.TL_stories$StoryItem, boolean, boolean, boolean):void");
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
            boolean z2 = ki6.a0;
            wie wieVar = this.x;
            if (z2) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M2, getMeasuredHeight() - 1, aje.V0(wieVar));
            } else {
                canvas.drawLine(M2, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, aje.V0(wieVar));
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public float getAlphaInternal() {
        return this.J;
    }

    public wie getResourcesProvider() {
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

    public void setUserReaction(kfc kfcVar) {
        tub O0;
        qzc qzcVar;
        if (kfcVar == null) {
            return;
        }
        long G1 = xa7.G1(kfcVar.peer_id);
        int i = (G1 > 0L ? 1 : (G1 == 0L ? 0 : -1));
        int i2 = this.b;
        if (i > 0) {
            qzcVar = gj7.w1(i2).b2(Long.valueOf(G1));
            O0 = null;
        } else {
            O0 = gj7.w1(i2).O0(Long.valueOf(-G1));
            qzcVar = null;
        }
        c(qzcVar, O0, kfcVar.reaction, false, kfcVar.date, null, false, kfcVar.dateIsSeen, false);
    }

    @Override
    public final void updateColors() {
        boolean z;
        int i;
        dab dabVar = this.w;
        if (dabVar != null) {
            try {
                an anVar = dabVar.a;
                if (anVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && anVar.J != null) {
                    if (this.y) {
                        i = aje.A6;
                    } else {
                        i = aje.t9;
                    }
                    anVar.k(Integer.valueOf(aje.u0(i, this.x)));
                    eh0 eh0Var = this.d;
                    if (eh0Var != null) {
                        eh0Var.invalidate();
                    }
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(long j) {
    }
}
