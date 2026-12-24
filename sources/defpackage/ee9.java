package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public class ee9 extends FrameLayout implements h0c {
    public static final ld7 I;
    public static final ld7 J;
    public static final ld7 K;
    public static final ld7 L;
    public long E;
    public final u92 F;
    public float G;
    public ValueAnimator H;
    public boolean a;
    public final int b;
    public final de9 c;
    public final og0 d;
    public final xxa e;
    public final mf0 f;
    public final mf0 h;
    public int n;
    public final ad0 r;
    public final View s;
    public final vdb w;
    public final k0c x;
    public final boolean y;

    static {
        int i = p0c.s6;
        I = new ld7(2131232248, i);
        ld7 ld7Var = new ld7(2131232337, i);
        ld7Var.g = 16;
        ld7Var.h = 16;
        ld7Var.i = 5.66f;
        J = ld7Var;
        int i2 = p0c.Qk;
        K = new ld7(2131231984, i2);
        L = new ld7(2131231957, i2);
    }

    public ee9(int i, int i2, k0c k0cVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        this.r = new ad0((k0c) null);
        this.G = 1.0f;
        this.y = i;
        this.b = i2;
        this.x = k0cVar;
        this.F = new u92(this, k0cVar);
        setLayoutParams(new oi9(-1, bm.M(50.0f)));
        if (i == 1) {
            i3 = 48;
        } else {
            i3 = 34;
        }
        de9 de9Var = new de9(this, context, i);
        this.c = de9Var;
        float f5 = i3;
        de9Var.setRoundRadius(bm.M(f5));
        addView(de9Var, o6f.i(f5, f5, 8388627, 10.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            setClipChildren(false);
        }
        og0 og0Var = new og0(context, (byte) 4);
        this.d = og0Var;
        xw7.i(og0Var);
        og0Var.setTextSize(16);
        r1c.W(og0Var, p0c.y8, k0cVar);
        og0Var.setEllipsizeByGradient(true);
        og0Var.setImportantForAccessibility(2);
        og0Var.setRightPadding(bm.M(30.0f));
        if (wi6.a0) {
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
        addView(og0Var, o6f.i(-1.0f, -2.0f, 55, f6, f2, 12.0f, 0.0f));
        vdb vdbVar = new vdb(this);
        this.w = vdbVar;
        og0Var.setDrawablePadding(bm.M(3.0f));
        og0Var.i(vdbVar.a);
        xxa xxaVar = new xxa(context);
        this.e = xxaVar;
        xxaVar.setTextSize(13);
        r1c.W(xxaVar, p0c.s6, k0cVar);
        xxaVar.setEllipsizeByGradient(true);
        xxaVar.setImportantForAccessibility(2);
        xxaVar.setTranslationX(wi6.a0 ? bm.M(30.0f) : 0.0f);
        if (i == 1) {
            f4 = 24.0f;
        } else {
            f4 = 19.0f;
        }
        addView(xxaVar, o6f.i(-1.0f, -2.0f, 55, f6, f4, 20.0f, 0.0f));
        if (z2) {
            mf0 mf0Var = new mf0(context);
            this.f = mf0Var;
            addView(mf0Var, o6f.i(24.0f, 24.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
            mf0 mf0Var2 = new mf0(context);
            this.h = mf0Var2;
            addView(mf0Var2, o6f.i(22.0f, 35.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
        }
        if (z) {
            View view = new View(context);
            this.s = view;
            view.setBackground(p0c.L0(false));
            addView(view, o6f.c(-1.0f, -1));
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
            ofFloat.addUpdateListener(new s39(this, (byte) 6));
            this.H.addListener(new v7(this, f, (byte) 6));
            this.H.setInterpolator(a73.h);
            this.H.setDuration(420L);
            this.H.start();
            return;
        }
        this.G = f;
        invalidate();
    }

    public final void c(org.telegram.tgnet.TLRPC.User r20, org.telegram.tgnet.TLRPC.Chat r21, org.telegram.tgnet.TLRPC.Reaction r22, boolean r23, long r24, org.telegram.tgnet.tl.TL_stories.StoryItem r26, boolean r27, boolean r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ee9.c(org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$Reaction, boolean, long, org.telegram.tgnet.tl.TL_stories$StoryItem, boolean, boolean, boolean):void");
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
            boolean z2 = wi6.a0;
            k0c k0cVar = this.x;
            if (z2) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, p0c.U0(k0cVar));
            } else {
                canvas.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, p0c.U0(k0cVar));
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public float getAlphaInternal() {
        return this.G;
    }

    public k0c getResourcesProvider() {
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
        long F1 = fc7.F1(messagePeerReaction.peer_id);
        int i = (F1 > 0L ? 1 : (F1 == 0L ? 0 : -1));
        int i2 = this.b;
        if (i > 0) {
            user = pk7.u1(i2).Z1(Long.valueOf(F1));
            M0 = null;
        } else {
            M0 = pk7.u1(i2).M0(Long.valueOf(-F1));
            user = null;
        }
        c(user, M0, messagePeerReaction.reaction, false, messagePeerReaction.date, null, false, messagePeerReaction.dateIsSeen, false);
    }

    @Override
    public final void updateColors() {
        boolean z;
        int i;
        vdb vdbVar = this.w;
        if (vdbVar != null) {
            try {
                om omVar = vdbVar.a;
                if (omVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && omVar.G != null) {
                    if (this.y) {
                        i = p0c.A6;
                    } else {
                        i = p0c.t9;
                    }
                    omVar.k(Integer.valueOf(p0c.u0(i, this.x)));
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
