package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public class fa9 extends FrameLayout implements kvb {
    public static final qa7 I;
    public static final qa7 J;
    public static final qa7 K;
    public static final qa7 L;
    public long E;
    public final t92 F;
    public float G;
    public ValueAnimator H;
    public boolean a;
    public final int b;
    public final ea9 c;
    public final ig0 d;
    public final tta e;
    public final gf0 f;
    public final gf0 h;
    public int n;
    public final uc0 r;
    public final View s;
    public final r9b w;
    public final nvb x;
    public final boolean y;

    static {
        int i = svb.y6;
        I = new qa7(2131232242, i);
        qa7 qa7Var = new qa7(2131232331, i);
        qa7Var.g = 16;
        qa7Var.h = 16;
        qa7Var.i = 5.66f;
        J = qa7Var;
        int i2 = svb.Wk;
        K = new qa7(2131231978, i2);
        L = new qa7(2131231952, i2);
    }

    public fa9(int i, int i2, nvb nvbVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        this.r = new uc0((nvb) null);
        this.G = 1.0f;
        this.y = i;
        this.b = i2;
        this.x = nvbVar;
        this.F = new t92(this, nvbVar);
        setLayoutParams(new qe9(-1, ul.M(50.0f)));
        if (i == 1) {
            i3 = 48;
        } else {
            i3 = 34;
        }
        ea9 ea9Var = new ea9(this, context, i);
        this.c = ea9Var;
        float f5 = i3;
        ea9Var.setRoundRadius(ul.M(f5));
        addView(ea9Var, n0f.i(f5, f5, 8388627, 10.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            setClipChildren(false);
        }
        ig0 ig0Var = new ig0(context, (byte) 4);
        this.d = ig0Var;
        yt7.i(ig0Var);
        ig0Var.setTextSize(16);
        qwb.W(ig0Var, svb.E8, nvbVar);
        ig0Var.setEllipsizeByGradient(true);
        ig0Var.setImportantForAccessibility(2);
        ig0Var.setRightPadding(ul.M(30.0f));
        if (fg6.a0) {
            f = ul.M(30.0f);
        } else {
            f = 0.0f;
        }
        ig0Var.setTranslationX(f);
        ig0Var.setRightDrawableOutside(true);
        if (i == 1) {
            f2 = 7.66f;
            f3 = 73.0f;
        } else {
            f2 = 5.33f;
            f3 = 55.0f;
        }
        float f6 = f3;
        addView(ig0Var, n0f.i(-1.0f, -2.0f, 55, f6, f2, 12.0f, 0.0f));
        r9b r9bVar = new r9b(this);
        this.w = r9bVar;
        ig0Var.setDrawablePadding(ul.M(3.0f));
        ig0Var.i(r9bVar.a);
        tta ttaVar = new tta(context);
        this.e = ttaVar;
        ttaVar.setTextSize(13);
        qwb.W(ttaVar, svb.y6, nvbVar);
        ttaVar.setEllipsizeByGradient(true);
        ttaVar.setImportantForAccessibility(2);
        ttaVar.setTranslationX(fg6.a0 ? ul.M(30.0f) : 0.0f);
        if (i == 1) {
            f4 = 24.0f;
        } else {
            f4 = 19.0f;
        }
        addView(ttaVar, n0f.i(-1.0f, -2.0f, 55, f6, f4, 20.0f, 0.0f));
        if (z2) {
            gf0 gf0Var = new gf0(context);
            this.f = gf0Var;
            addView(gf0Var, n0f.i(24.0f, 24.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
            gf0 gf0Var2 = new gf0(context);
            this.h = gf0Var2;
            addView(gf0Var2, n0f.i(22.0f, 35.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
        }
        if (z) {
            View view = new View(context);
            this.s = view;
            view.setBackground(svb.M0(false));
            addView(view, n0f.c(-1.0f, -1));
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
            ofFloat.addUpdateListener(new n49(this, (byte) 3));
            this.H.addListener(new v7(this, f, (byte) 6));
            this.H.setInterpolator(n63.h);
            this.H.setDuration(420L);
            this.H.start();
            return;
        }
        this.G = f;
        invalidate();
    }

    public final void c(org.telegram.tgnet.TLRPC.User r20, org.telegram.tgnet.TLRPC.Chat r21, org.telegram.tgnet.TLRPC.Reaction r22, boolean r23, long r24, org.telegram.tgnet.tl.TL_stories.StoryItem r26, boolean r27, boolean r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fa9.c(org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$Reaction, boolean, long, org.telegram.tgnet.tl.TL_stories$StoryItem, boolean, boolean, boolean):void");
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
            float M = ul.M(f);
            boolean z2 = fg6.a0;
            nvb nvbVar = this.x;
            if (z2) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, svb.V0("paintDivider", nvbVar));
            } else {
                canvas.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, svb.V0("paintDivider", nvbVar));
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public float getAlphaInternal() {
        return this.G;
    }

    public nvb getResourcesProvider() {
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(i3), 1073741824));
    }

    public void setUserReaction(TLRPC.MessagePeerReaction messagePeerReaction) {
        TLRPC.Chat M0;
        TLRPC.User user;
        if (messagePeerReaction == null) {
            return;
        }
        long C1 = k97.C1(messagePeerReaction.peer_id);
        int i = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
        int i2 = this.b;
        if (i > 0) {
            user = qh7.s1(i2).X1(Long.valueOf(C1));
            M0 = null;
        } else {
            M0 = qh7.s1(i2).M0(Long.valueOf(-C1));
            user = null;
        }
        c(user, M0, messagePeerReaction.reaction, false, messagePeerReaction.date, null, false, messagePeerReaction.dateIsSeen, false);
    }

    @Override
    public final void updateColors() {
        boolean z;
        int i;
        r9b r9bVar = this.w;
        if (r9bVar != null) {
            try {
                hm hmVar = r9bVar.a;
                if (hmVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && hmVar.G != null) {
                    if (this.y) {
                        i = svb.G6;
                    } else {
                        i = svb.z9;
                    }
                    hmVar.k(Integer.valueOf(svb.w0(i, this.x)));
                    ig0 ig0Var = this.d;
                    if (ig0Var != null) {
                        ig0Var.invalidate();
                    }
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(long j) {
    }
}
