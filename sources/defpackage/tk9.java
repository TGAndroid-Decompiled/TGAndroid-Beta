package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public class tk9 extends FrameLayout implements hrd {
    public static final bj7 L;
    public static final bj7 M;
    public static final bj7 N;
    public static final bj7 O;
    public long H;
    public final rb2 I;
    public float J;
    public ValueAnimator K;
    public boolean a;
    public final int b;
    public final sk9 c;
    public final xh0 d;
    public final i5b e;
    public final vg0 f;
    public final vg0 h;
    public int n;
    public final je0 r;
    public final View s;
    public final klb w;
    public final krd x;
    public final boolean y;

    static {
        int i = ord.s6;
        L = new bj7(2131232249, i);
        bj7 bj7Var = new bj7(2131232338, i);
        bj7Var.g = 16;
        bj7Var.h = 16;
        bj7Var.i = 5.66f;
        M = bj7Var;
        int i2 = ord.Qk;
        N = new bj7(2131231985, i2);
        O = new bj7(2131231958, i2);
    }

    public tk9(int i, int i2, krd krdVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        this.r = new je0((krd) null);
        this.J = 1.0f;
        this.y = i;
        this.b = i2;
        this.x = krdVar;
        this.I = new rb2(this, krdVar);
        setLayoutParams(new bp9(-1, an.M(50.0f)));
        if (i == 1) {
            i3 = 48;
        } else {
            i3 = 34;
        }
        sk9 sk9Var = new sk9(this, context, i);
        this.c = sk9Var;
        float f5 = i3;
        sk9Var.setRoundRadius(an.M(f5));
        addView(sk9Var, tzg.i(f5, f5, 8388627, 10.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            setClipChildren(false);
        }
        xh0 xh0Var = new xh0(context, (byte) 4);
        this.d = xh0Var;
        e38.i(xh0Var);
        xh0Var.setTextSize(16);
        qsd.W(xh0Var, ord.y8, krdVar);
        xh0Var.setEllipsizeByGradient(true);
        xh0Var.setImportantForAccessibility(2);
        xh0Var.setRightPadding(an.M(30.0f));
        if (qo6.a0) {
            f = an.M(30.0f);
        } else {
            f = 0.0f;
        }
        xh0Var.setTranslationX(f);
        xh0Var.setRightDrawableOutside(true);
        if (i == 1) {
            f2 = 7.66f;
            f3 = 73.0f;
        } else {
            f2 = 5.33f;
            f3 = 55.0f;
        }
        float f6 = f3;
        addView(xh0Var, tzg.i(-1.0f, -2.0f, 55, f6, f2, 12.0f, 0.0f));
        klb klbVar = new klb(this);
        this.w = klbVar;
        xh0Var.setDrawablePadding(an.M(3.0f));
        xh0Var.i(klbVar.a);
        i5b i5bVar = new i5b(context);
        this.e = i5bVar;
        i5bVar.setTextSize(13);
        qsd.W(i5bVar, ord.s6, krdVar);
        i5bVar.setEllipsizeByGradient(true);
        i5bVar.setImportantForAccessibility(2);
        i5bVar.setTranslationX(qo6.a0 ? an.M(30.0f) : 0.0f);
        if (i == 1) {
            f4 = 24.0f;
        } else {
            f4 = 19.0f;
        }
        addView(i5bVar, tzg.i(-1.0f, -2.0f, 55, f6, f4, 20.0f, 0.0f));
        if (z2) {
            vg0 vg0Var = new vg0(context);
            this.f = vg0Var;
            addView(vg0Var, tzg.i(24.0f, 24.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
            vg0 vg0Var2 = new vg0(context);
            this.h = vg0Var2;
            addView(vg0Var2, tzg.i(22.0f, 35.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
        }
        if (z) {
            View view = new View(context);
            this.s = view;
            view.setBackground(ord.L0(false));
            addView(view, tzg.c(-1.0f, -1));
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
            ofFloat.addUpdateListener(new d79(this, (byte) 9));
            this.K.addListener(new v7(this, f, (byte) 6));
            this.K.setInterpolator(d93.h);
            this.K.setDuration(420L);
            this.K.start();
            return;
        }
        this.J = f;
        invalidate();
    }

    public final void c(org.telegram.tgnet.TLRPC.User r20, org.telegram.tgnet.TLRPC.Chat r21, org.telegram.tgnet.TLRPC.Reaction r22, boolean r23, long r24, org.telegram.tgnet.tl.TL_stories.StoryItem r26, boolean r27, boolean r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tk9.c(org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$Reaction, boolean, long, org.telegram.tgnet.tl.TL_stories$StoryItem, boolean, boolean, boolean):void");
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
            float M2 = an.M(f);
            boolean z2 = qo6.a0;
            krd krdVar = this.x;
            if (z2) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M2, getMeasuredHeight() - 1, ord.V0(krdVar));
            } else {
                canvas.drawLine(M2, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, ord.V0(krdVar));
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public float getAlphaInternal() {
        return this.J;
    }

    public krd getResourcesProvider() {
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(i3), 1073741824));
    }

    public void setUserReaction(TLRPC.MessagePeerReaction messagePeerReaction) {
        TLRPC.Chat O0;
        TLRPC.User user;
        if (messagePeerReaction == null) {
            return;
        }
        long F1 = vh7.F1(messagePeerReaction.peer_id);
        int i = (F1 > 0L ? 1 : (F1 == 0L ? 0 : -1));
        int i2 = this.b;
        if (i > 0) {
            user = kq7.w1(i2).b2(Long.valueOf(F1));
            O0 = null;
        } else {
            O0 = kq7.w1(i2).O0(Long.valueOf(-F1));
            user = null;
        }
        c(user, O0, messagePeerReaction.reaction, false, messagePeerReaction.date, null, false, messagePeerReaction.dateIsSeen, false);
    }

    @Override
    public final void updateColors() {
        boolean z;
        int i;
        klb klbVar = this.w;
        if (klbVar != null) {
            try {
                nn nnVar = klbVar.a;
                if (nnVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && nnVar.J != null) {
                    if (this.y) {
                        i = ord.A6;
                    } else {
                        i = ord.t9;
                    }
                    nnVar.k(Integer.valueOf(ord.u0(i, this.x)));
                    xh0 xh0Var = this.d;
                    if (xh0Var != null) {
                        xh0Var.invalidate();
                    }
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(long j) {
    }
}
