package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public class n89 extends FrameLayout implements ptb {
    public static final aa7 I;
    public static final aa7 J;
    public static final aa7 K;
    public static final aa7 L;
    public long E;
    public final p92 F;
    public float G;
    public ValueAnimator H;
    public boolean a;
    public final int b;
    public final m89 c;
    public final dg0 d;
    public final ura e;
    public final bf0 f;
    public final bf0 h;
    public int n;
    public final pc0 r;
    public final View s;
    public final v7b w;
    public final stb x;
    public final boolean y;

    static {
        int i = wtb.y6;
        I = new aa7(2131232242, i);
        aa7 aa7Var = new aa7(2131232331, i);
        aa7Var.g = 16;
        aa7Var.h = 16;
        aa7Var.i = 5.66f;
        J = aa7Var;
        int i2 = wtb.Yk;
        K = new aa7(2131231978, i2);
        L = new aa7(2131231952, i2);
    }

    public n89(int i, int i2, stb stbVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        this.r = new pc0((stb) null);
        this.G = 1.0f;
        this.y = i;
        this.b = i2;
        this.x = stbVar;
        this.F = new p92(this, stbVar);
        setLayoutParams(new bd9(-1, pl.M(50.0f)));
        if (i == 1) {
            i3 = 48;
        } else {
            i3 = 34;
        }
        m89 m89Var = new m89(this, context, i);
        this.c = m89Var;
        float f5 = i3;
        m89Var.setRoundRadius(pl.M(f5));
        addView(m89Var, sye.i(f5, f5, 8388627, 10.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            setClipChildren(false);
        }
        dg0 dg0Var = new dg0(context, (byte) 4);
        this.d = dg0Var;
        es7.i(dg0Var);
        dg0Var.setTextSize(16);
        uub.W(dg0Var, wtb.E8, stbVar);
        dg0Var.setEllipsizeByGradient(true);
        dg0Var.setImportantForAccessibility(2);
        dg0Var.setRightPadding(pl.M(30.0f));
        if (qf6.a0) {
            f = pl.M(30.0f);
        } else {
            f = 0.0f;
        }
        dg0Var.setTranslationX(f);
        dg0Var.setRightDrawableOutside(true);
        if (i == 1) {
            f2 = 7.66f;
            f3 = 73.0f;
        } else {
            f2 = 5.33f;
            f3 = 55.0f;
        }
        float f6 = f3;
        addView(dg0Var, sye.i(-1.0f, -2.0f, 55, f6, f2, 12.0f, 0.0f));
        v7b v7bVar = new v7b(this);
        this.w = v7bVar;
        dg0Var.setDrawablePadding(pl.M(3.0f));
        dg0Var.i(v7bVar.a);
        ura uraVar = new ura(context);
        this.e = uraVar;
        uraVar.setTextSize(13);
        uub.W(uraVar, wtb.y6, stbVar);
        uraVar.setEllipsizeByGradient(true);
        uraVar.setImportantForAccessibility(2);
        uraVar.setTranslationX(qf6.a0 ? pl.M(30.0f) : 0.0f);
        if (i == 1) {
            f4 = 24.0f;
        } else {
            f4 = 19.0f;
        }
        addView(uraVar, sye.i(-1.0f, -2.0f, 55, f6, f4, 20.0f, 0.0f));
        if (z2) {
            bf0 bf0Var = new bf0(context);
            this.f = bf0Var;
            addView(bf0Var, sye.i(24.0f, 24.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
            bf0 bf0Var2 = new bf0(context);
            this.h = bf0Var2;
            addView(bf0Var2, sye.i(22.0f, 35.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
        }
        if (z) {
            View view = new View(context);
            this.s = view;
            view.setBackground(wtb.L0(false));
            addView(view, sye.c(-1.0f, -1));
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
            ofFloat.addUpdateListener(new mt7(this, (byte) 29));
            this.H.addListener(new t7(this, f, (byte) 6));
            this.H.setInterpolator(k63.h);
            this.H.setDuration(420L);
            this.H.start();
            return;
        }
        this.G = f;
        invalidate();
    }

    public final void c(org.telegram.tgnet.TLRPC.User r20, org.telegram.tgnet.TLRPC.Chat r21, org.telegram.tgnet.TLRPC.Reaction r22, boolean r23, long r24, org.telegram.tgnet.tl.TL_stories.StoryItem r26, boolean r27, boolean r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n89.c(org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$Reaction, boolean, long, org.telegram.tgnet.tl.TL_stories$StoryItem, boolean, boolean, boolean):void");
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
            float M = pl.M(f);
            boolean z2 = qf6.a0;
            stb stbVar = this.x;
            if (z2) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, wtb.U0("paintDivider", stbVar));
            } else {
                canvas.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, wtb.U0("paintDivider", stbVar));
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public float getAlphaInternal() {
        return this.G;
    }

    public stb getResourcesProvider() {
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(i3), 1073741824));
    }

    public void setUserReaction(TLRPC.MessagePeerReaction messagePeerReaction) {
        TLRPC.Chat M0;
        TLRPC.User user;
        if (messagePeerReaction == null) {
            return;
        }
        long C1 = u87.C1(messagePeerReaction.peer_id);
        int i = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
        int i2 = this.b;
        if (i > 0) {
            user = ah7.s1(i2).X1(Long.valueOf(C1));
            M0 = null;
        } else {
            M0 = ah7.s1(i2).M0(Long.valueOf(-C1));
            user = null;
        }
        c(user, M0, messagePeerReaction.reaction, false, messagePeerReaction.date, null, false, messagePeerReaction.dateIsSeen, false);
    }

    @Override
    public final void updateColors() {
        boolean z;
        int i;
        v7b v7bVar = this.w;
        if (v7bVar != null) {
            try {
                cm cmVar = v7bVar.a;
                if (cmVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && cmVar.G != null) {
                    if (this.y) {
                        i = wtb.G6;
                    } else {
                        i = wtb.z9;
                    }
                    cmVar.k(Integer.valueOf(wtb.v0(i, this.x)));
                    dg0 dg0Var = this.d;
                    if (dg0Var != null) {
                        dg0Var.invalidate();
                    }
                }
            } catch (Exception e) {
                ve4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(long j) {
    }
}
