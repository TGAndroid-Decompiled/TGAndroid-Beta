package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public class m59 extends FrameLayout implements hqb {
    public static final d77 I;
    public static final d77 J;
    public static final d77 K;
    public static final d77 L;
    public long E;
    public final g82 F;
    public float G;
    public ValueAnimator H;
    public boolean a;
    public final int b;
    public final l59 c;
    public final ff0 d;
    public final qoa e;
    public final de0 f;
    public final de0 h;
    public int n;
    public final rb0 r;
    public final View s;
    public final q4b w;
    public final kqb x;
    public final boolean y;

    static {
        int i = pqb.y6;
        I = new d77(2131232242, i);
        d77 d77Var = new d77(2131232331, i);
        d77Var.g = 16;
        d77Var.h = 16;
        d77Var.i = 5.66f;
        J = d77Var;
        int i2 = pqb.Yk;
        K = new d77(2131231978, i2);
        L = new d77(2131231952, i2);
    }

    public m59(int i, int i2, kqb kqbVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        this.r = new rb0((kqb) null);
        this.G = 1.0f;
        this.y = i;
        this.b = i2;
        this.x = kqbVar;
        this.F = new g82(this, kqbVar);
        setLayoutParams(new z99(-1, gl.M(50.0f)));
        if (i == 1) {
            i3 = 48;
        } else {
            i3 = 34;
        }
        l59 l59Var = new l59(this, context, i);
        this.c = l59Var;
        float f5 = i3;
        l59Var.setRoundRadius(gl.M(f5));
        addView(l59Var, que.i(f5, f5, 8388627, 10.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            setClipChildren(false);
        }
        ff0 ff0Var = new ff0(context, (byte) 4);
        this.d = ff0Var;
        ep7.i(ff0Var);
        ff0Var.setTextSize(16);
        nrb.W(ff0Var, pqb.E8, kqbVar);
        ff0Var.setEllipsizeByGradient(true);
        ff0Var.setImportantForAccessibility(2);
        ff0Var.setRightPadding(gl.M(30.0f));
        if (sc6.a0) {
            f = gl.M(30.0f);
        } else {
            f = 0.0f;
        }
        ff0Var.setTranslationX(f);
        ff0Var.setRightDrawableOutside(true);
        if (i == 1) {
            f2 = 7.66f;
            f3 = 73.0f;
        } else {
            f2 = 5.33f;
            f3 = 55.0f;
        }
        float f6 = f3;
        addView(ff0Var, que.i(-1.0f, -2.0f, 55, f6, f2, 12.0f, 0.0f));
        q4b q4bVar = new q4b(this);
        this.w = q4bVar;
        ff0Var.setDrawablePadding(gl.M(3.0f));
        ff0Var.i(q4bVar.a);
        qoa qoaVar = new qoa(context);
        this.e = qoaVar;
        qoaVar.setTextSize(13);
        nrb.W(qoaVar, pqb.y6, kqbVar);
        qoaVar.setEllipsizeByGradient(true);
        qoaVar.setImportantForAccessibility(2);
        qoaVar.setTranslationX(sc6.a0 ? gl.M(30.0f) : 0.0f);
        if (i == 1) {
            f4 = 24.0f;
        } else {
            f4 = 19.0f;
        }
        addView(qoaVar, que.i(-1.0f, -2.0f, 55, f6, f4, 20.0f, 0.0f));
        if (z2) {
            de0 de0Var = new de0(context);
            this.f = de0Var;
            addView(de0Var, que.i(24.0f, 24.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
            de0 de0Var2 = new de0(context);
            this.h = de0Var2;
            addView(de0Var2, que.i(22.0f, 35.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
        }
        if (z) {
            View view = new View(context);
            this.s = view;
            view.setBackground(pqb.L0(false));
            addView(view, que.c(-1.0f, -1));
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
            ofFloat.addUpdateListener(new i08(this, (byte) 25));
            this.H.addListener(new t7(this, f, (byte) 6));
            this.H.setInterpolator(t43.h);
            this.H.setDuration(420L);
            this.H.start();
            return;
        }
        this.G = f;
        invalidate();
    }

    public final void c(org.telegram.tgnet.TLRPC.User r20, org.telegram.tgnet.TLRPC.Chat r21, org.telegram.tgnet.TLRPC.Reaction r22, boolean r23, long r24, org.telegram.tgnet.tl.TL_stories.StoryItem r26, boolean r27, boolean r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m59.c(org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$Reaction, boolean, long, org.telegram.tgnet.tl.TL_stories$StoryItem, boolean, boolean, boolean):void");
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
            float M = gl.M(f);
            boolean z2 = sc6.a0;
            kqb kqbVar = this.x;
            if (z2) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, pqb.U0("paintDivider", kqbVar));
            } else {
                canvas.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, pqb.U0("paintDivider", kqbVar));
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public float getAlphaInternal() {
        return this.G;
    }

    public kqb getResourcesProvider() {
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(i3), 1073741824));
    }

    public void setUserReaction(TLRPC.MessagePeerReaction messagePeerReaction) {
        TLRPC.Chat M0;
        TLRPC.User user;
        if (messagePeerReaction == null) {
            return;
        }
        long B1 = y57.B1(messagePeerReaction.peer_id);
        int i = (B1 > 0L ? 1 : (B1 == 0L ? 0 : -1));
        int i2 = this.b;
        if (i > 0) {
            user = ce7.s1(i2).X1(Long.valueOf(B1));
            M0 = null;
        } else {
            M0 = ce7.s1(i2).M0(Long.valueOf(-B1));
            user = null;
        }
        c(user, M0, messagePeerReaction.reaction, false, messagePeerReaction.date, null, false, messagePeerReaction.dateIsSeen, false);
    }

    @Override
    public final void updateColors() {
        boolean z;
        int i;
        q4b q4bVar = this.w;
        if (q4bVar != null) {
            try {
                tl tlVar = q4bVar.a;
                if (tlVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && tlVar.G != null) {
                    if (this.y) {
                        i = pqb.G6;
                    } else {
                        i = pqb.z9;
                    }
                    tlVar.k(Integer.valueOf(pqb.v0(i, this.x)));
                    ff0 ff0Var = this.d;
                    if (ff0Var != null) {
                        ff0Var.invalidate();
                    }
                }
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(long j) {
    }
}
