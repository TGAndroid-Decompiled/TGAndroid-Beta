package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public class cc9 extends FrameLayout implements oxb {
    public static final dc7 I;
    public static final dc7 J;
    public static final dc7 K;
    public static final dc7 L;
    public long E;
    public final v92 F;
    public float G;
    public ValueAnimator H;
    public boolean a;
    public final int b;
    public final bc9 c;
    public final og0 d;
    public final sva e;
    public final mf0 f;
    public final mf0 h;
    public int n;
    public final ad0 r;
    public final View s;
    public final vbb w;
    public final rxb x;
    public final boolean y;

    static {
        int i = vxb.s6;
        I = new dc7(2131232244, i);
        dc7 dc7Var = new dc7(2131232333, i);
        dc7Var.g = 16;
        dc7Var.h = 16;
        dc7Var.i = 5.66f;
        J = dc7Var;
        int i2 = vxb.Qk;
        K = new dc7(2131231980, i2);
        L = new dc7(2131231953, i2);
    }

    public cc9(int i, int i2, rxb rxbVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        this.r = new ad0((rxb) null);
        this.G = 1.0f;
        this.y = i;
        this.b = i2;
        this.x = rxbVar;
        this.F = new v92(this, rxbVar);
        setLayoutParams(new ng9(-1, bm.M(50.0f)));
        if (i == 1) {
            i3 = 48;
        } else {
            i3 = 34;
        }
        bc9 bc9Var = new bc9(this, context, i);
        this.c = bc9Var;
        float f5 = i3;
        bc9Var.setRoundRadius(bm.M(f5));
        addView(bc9Var, x2f.i(f5, f5, 8388627, 10.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            setClipChildren(false);
        }
        og0 og0Var = new og0(context, (byte) 4);
        this.d = og0Var;
        ov7.i(og0Var);
        og0Var.setTextSize(16);
        xyb.W(og0Var, vxb.y8, rxbVar);
        og0Var.setEllipsizeByGradient(true);
        og0Var.setImportantForAccessibility(2);
        og0Var.setRightPadding(bm.M(30.0f));
        if (fi6.a0) {
            f = bm.M(30.0f);
        } else {
            f = 0.0f;
        }
        og0Var.setTranslationX(f);
        og0Var.setRightDrawableOutside(true);
        if (i == 1) {
            f2 = 7.66f;
            f3 = 73.0f;
        } else {
            f2 = 5.33f;
            f3 = 55.0f;
        }
        float f6 = f3;
        addView(og0Var, x2f.i(-1.0f, -2.0f, 55, f6, f2, 12.0f, 0.0f));
        vbb vbbVar = new vbb(this);
        this.w = vbbVar;
        og0Var.setDrawablePadding(bm.M(3.0f));
        og0Var.i(vbbVar.a);
        sva svaVar = new sva(context);
        this.e = svaVar;
        svaVar.setTextSize(13);
        xyb.W(svaVar, vxb.s6, rxbVar);
        svaVar.setEllipsizeByGradient(true);
        svaVar.setImportantForAccessibility(2);
        svaVar.setTranslationX(fi6.a0 ? bm.M(30.0f) : 0.0f);
        if (i == 1) {
            f4 = 24.0f;
        } else {
            f4 = 19.0f;
        }
        addView(svaVar, x2f.i(-1.0f, -2.0f, 55, f6, f4, 20.0f, 0.0f));
        if (z2) {
            mf0 mf0Var = new mf0(context);
            this.f = mf0Var;
            addView(mf0Var, x2f.i(24.0f, 24.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
            mf0 mf0Var2 = new mf0(context);
            this.h = mf0Var2;
            addView(mf0Var2, x2f.i(22.0f, 35.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
        }
        if (z) {
            View view = new View(context);
            this.s = view;
            view.setBackground(vxb.K0(false));
            addView(view, x2f.c(-1.0f, -1));
        }
    }

    public final void a(boolean z, float f) {
        ValueAnimator valueAnimator = this.H;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.H = null;
        }
        if (z) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.G, f);
            this.H = ofFloat;
            ofFloat.addUpdateListener(new b29(this, (byte) 6));
            this.H.addListener(new v7(this, f, (byte) 6));
            this.H.setInterpolator(f73.h);
            this.H.setDuration(420L);
            this.H.start();
            return;
        }
        this.G = f;
        invalidate();
    }

    public final void c(org.telegram.tgnet.TLRPC.User r20, org.telegram.tgnet.TLRPC.Chat r21, org.telegram.tgnet.TLRPC.Reaction r22, boolean r23, long r24, org.telegram.tgnet.tl.TL_stories.StoryItem r26, boolean r27, boolean r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cc9.c(org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$Reaction, boolean, long, org.telegram.tgnet.tl.TL_stories$StoryItem, boolean, boolean, boolean):void");
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        float f;
        if (this.G < 1.0f) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (this.G * 255.0f), 31);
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
            float M = bm.M(f);
            boolean z2 = fi6.a0;
            rxb rxbVar = this.x;
            if (z2) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, vxb.T0(rxbVar));
            } else {
                canvas.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, vxb.T0(rxbVar));
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public float getAlphaInternal() {
        return this.G;
    }

    public rxb getResourcesProvider() {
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
        this.F.g();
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(i3), 1073741824));
    }

    public void setUserReaction(TLRPC.MessagePeerReaction messagePeerReaction) {
        TLRPC.Chat M0;
        TLRPC.User user;
        if (messagePeerReaction == null) {
            return;
        }
        long C1 = xa7.C1(messagePeerReaction.peer_id);
        int i = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
        int i2 = this.b;
        if (i > 0) {
            user = ij7.s1(i2).X1(Long.valueOf(C1));
            M0 = null;
        } else {
            M0 = ij7.s1(i2).M0(Long.valueOf(-C1));
            user = null;
        }
        c(user, M0, messagePeerReaction.reaction, false, messagePeerReaction.date, null, false, messagePeerReaction.dateIsSeen, false);
    }

    @Override
    public final void updateColors() {
        boolean z;
        int i;
        vbb vbbVar = this.w;
        if (vbbVar != null) {
            try {
                om omVar = vbbVar.a;
                if (omVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && omVar.G != null) {
                    if (this.y) {
                        i = vxb.A6;
                    } else {
                        i = vxb.t9;
                    }
                    omVar.k(Integer.valueOf(vxb.u0(i, this.x)));
                    og0 og0Var = this.d;
                    if (og0Var != null) {
                        og0Var.invalidate();
                    }
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(long j) {
    }
}
