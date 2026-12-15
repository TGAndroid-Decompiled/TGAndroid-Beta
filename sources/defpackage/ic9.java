package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public class ic9 extends FrameLayout implements zxb {
    public static final kc7 I;
    public static final kc7 J;
    public static final kc7 K;
    public static final kc7 L;
    public long E;
    public final v92 F;
    public float G;
    public ValueAnimator H;
    public boolean a;
    public final int b;
    public final hc9 c;
    public final og0 d;
    public final yva e;
    public final mf0 f;
    public final mf0 h;
    public int n;
    public final ad0 r;
    public final View s;
    public final bcb w;
    public final cyb x;
    public final boolean y;

    static {
        int i = gyb.s6;
        I = new kc7(2131232244, i);
        kc7 kc7Var = new kc7(2131232333, i);
        kc7Var.g = 16;
        kc7Var.h = 16;
        kc7Var.i = 5.66f;
        J = kc7Var;
        int i2 = gyb.Qk;
        K = new kc7(2131231980, i2);
        L = new kc7(2131231953, i2);
    }

    public ic9(int i, int i2, cyb cybVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        this.r = new ad0((cyb) null);
        this.G = 1.0f;
        this.y = i;
        this.b = i2;
        this.x = cybVar;
        this.F = new v92(this, cybVar);
        setLayoutParams(new tg9(-1, bm.M(50.0f)));
        if (i == 1) {
            i3 = 48;
        } else {
            i3 = 34;
        }
        hc9 hc9Var = new hc9(this, context, i);
        this.c = hc9Var;
        float f5 = i3;
        hc9Var.setRoundRadius(bm.M(f5));
        addView(hc9Var, l3f.i(f5, f5, 8388627, 10.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            setClipChildren(false);
        }
        og0 og0Var = new og0(context, (byte) 4);
        this.d = og0Var;
        uv7.i(og0Var);
        og0Var.setTextSize(16);
        izb.W(og0Var, gyb.y8, cybVar);
        og0Var.setEllipsizeByGradient(true);
        og0Var.setImportantForAccessibility(2);
        og0Var.setRightPadding(bm.M(30.0f));
        if (ki6.a0) {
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
        addView(og0Var, l3f.i(-1.0f, -2.0f, 55, f6, f2, 12.0f, 0.0f));
        bcb bcbVar = new bcb(this);
        this.w = bcbVar;
        og0Var.setDrawablePadding(bm.M(3.0f));
        og0Var.i(bcbVar.a);
        yva yvaVar = new yva(context);
        this.e = yvaVar;
        yvaVar.setTextSize(13);
        izb.W(yvaVar, gyb.s6, cybVar);
        yvaVar.setEllipsizeByGradient(true);
        yvaVar.setImportantForAccessibility(2);
        yvaVar.setTranslationX(ki6.a0 ? bm.M(30.0f) : 0.0f);
        if (i == 1) {
            f4 = 24.0f;
        } else {
            f4 = 19.0f;
        }
        addView(yvaVar, l3f.i(-1.0f, -2.0f, 55, f6, f4, 20.0f, 0.0f));
        if (z2) {
            mf0 mf0Var = new mf0(context);
            this.f = mf0Var;
            addView(mf0Var, l3f.i(24.0f, 24.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
            mf0 mf0Var2 = new mf0(context);
            this.h = mf0Var2;
            addView(mf0Var2, l3f.i(22.0f, 35.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
        }
        if (z) {
            View view = new View(context);
            this.s = view;
            view.setBackground(gyb.K0(false));
            addView(view, l3f.c(-1.0f, -1));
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
            ofFloat.addUpdateListener(new h29(this, (byte) 6));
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic9.c(org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$Reaction, boolean, long, org.telegram.tgnet.tl.TL_stories$StoryItem, boolean, boolean, boolean):void");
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
            boolean z2 = ki6.a0;
            cyb cybVar = this.x;
            if (z2) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, gyb.T0(cybVar));
            } else {
                canvas.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, gyb.T0(cybVar));
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public float getAlphaInternal() {
        return this.G;
    }

    public cyb getResourcesProvider() {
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
        long C1 = db7.C1(messagePeerReaction.peer_id);
        int i = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
        int i2 = this.b;
        if (i > 0) {
            user = oj7.s1(i2).X1(Long.valueOf(C1));
            M0 = null;
        } else {
            M0 = oj7.s1(i2).M0(Long.valueOf(-C1));
            user = null;
        }
        c(user, M0, messagePeerReaction.reaction, false, messagePeerReaction.date, null, false, messagePeerReaction.dateIsSeen, false);
    }

    @Override
    public final void updateColors() {
        boolean z;
        int i;
        bcb bcbVar = this.w;
        if (bcbVar != null) {
            try {
                om omVar = bcbVar.a;
                if (omVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && omVar.G != null) {
                    if (this.y) {
                        i = gyb.A6;
                    } else {
                        i = gyb.t9;
                    }
                    omVar.k(Integer.valueOf(gyb.u0(i, this.x)));
                    og0 og0Var = this.d;
                    if (og0Var != null) {
                        og0Var.invalidate();
                    }
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(long j) {
    }
}
