package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public class s69 extends FrameLayout implements qrb {
    public static final f87 I;
    public static final f87 J;
    public static final f87 K;
    public static final f87 L;
    public long E;
    public final h82 F;
    public float G;
    public ValueAnimator H;
    public boolean a;
    public final int b;
    public final r69 c;
    public final ff0 d;
    public final xpa e;
    public final de0 f;
    public final de0 h;
    public int n;
    public final rb0 r;
    public final View s;
    public final w5b w;
    public final trb x;
    public final boolean y;

    static {
        int i = xrb.y6;
        I = new f87(2131232242, i);
        f87 f87Var = new f87(2131232331, i);
        f87Var.g = 16;
        f87Var.h = 16;
        f87Var.i = 5.66f;
        J = f87Var;
        int i2 = xrb.Yk;
        K = new f87(2131231978, i2);
        L = new f87(2131231952, i2);
    }

    public s69(int i, int i2, trb trbVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        this.r = new rb0((trb) null);
        this.G = 1.0f;
        this.y = i;
        this.b = i2;
        this.x = trbVar;
        this.F = new h82(this, trbVar);
        setLayoutParams(new gb9(-1, hl.M(50.0f)));
        if (i == 1) {
            i3 = 48;
        } else {
            i3 = 34;
        }
        r69 r69Var = new r69(this, context, i);
        this.c = r69Var;
        float f5 = i3;
        r69Var.setRoundRadius(hl.M(f5));
        addView(r69Var, rwe.i(f5, f5, 8388627, 10.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            setClipChildren(false);
        }
        ff0 ff0Var = new ff0(context, (byte) 4);
        this.d = ff0Var;
        lq7.i(ff0Var);
        ff0Var.setTextSize(16);
        vsb.W(ff0Var, xrb.E8, trbVar);
        ff0Var.setEllipsizeByGradient(true);
        ff0Var.setImportantForAccessibility(2);
        ff0Var.setRightPadding(hl.M(30.0f));
        if (xd6.a0) {
            f = hl.M(30.0f);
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
        addView(ff0Var, rwe.i(-1.0f, -2.0f, 55, f6, f2, 12.0f, 0.0f));
        w5b w5bVar = new w5b(this);
        this.w = w5bVar;
        ff0Var.setDrawablePadding(hl.M(3.0f));
        ff0Var.i(w5bVar.a);
        xpa xpaVar = new xpa(context);
        this.e = xpaVar;
        xpaVar.setTextSize(13);
        vsb.W(xpaVar, xrb.y6, trbVar);
        xpaVar.setEllipsizeByGradient(true);
        xpaVar.setImportantForAccessibility(2);
        xpaVar.setTranslationX(xd6.a0 ? hl.M(30.0f) : 0.0f);
        if (i == 1) {
            f4 = 24.0f;
        } else {
            f4 = 19.0f;
        }
        addView(xpaVar, rwe.i(-1.0f, -2.0f, 55, f6, f4, 20.0f, 0.0f));
        if (z2) {
            de0 de0Var = new de0(context);
            this.f = de0Var;
            addView(de0Var, rwe.i(24.0f, 24.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
            de0 de0Var2 = new de0(context);
            this.h = de0Var2;
            addView(de0Var2, rwe.i(22.0f, 35.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
        }
        if (z) {
            View view = new View(context);
            this.s = view;
            view.setBackground(xrb.L0(false));
            addView(view, rwe.c(-1.0f, -1));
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
            ofFloat.addUpdateListener(new p18(this, (byte) 25));
            this.H.addListener(new t7(this, f, (byte) 6));
            this.H.setInterpolator(v43.h);
            this.H.setDuration(420L);
            this.H.start();
            return;
        }
        this.G = f;
        invalidate();
    }

    public final void c(org.telegram.tgnet.TLRPC.User r20, org.telegram.tgnet.TLRPC.Chat r21, org.telegram.tgnet.TLRPC.Reaction r22, boolean r23, long r24, org.telegram.tgnet.tl.TL_stories.StoryItem r26, boolean r27, boolean r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s69.c(org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$Reaction, boolean, long, org.telegram.tgnet.tl.TL_stories$StoryItem, boolean, boolean, boolean):void");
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
            float M = hl.M(f);
            boolean z2 = xd6.a0;
            trb trbVar = this.x;
            if (z2) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, xrb.U0("paintDivider", trbVar));
            } else {
                canvas.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, xrb.U0("paintDivider", trbVar));
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public float getAlphaInternal() {
        return this.G;
    }

    public trb getResourcesProvider() {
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hl.M(i3), 1073741824));
    }

    public void setUserReaction(TLRPC.MessagePeerReaction messagePeerReaction) {
        TLRPC.Chat M0;
        TLRPC.User user;
        if (messagePeerReaction == null) {
            return;
        }
        long B1 = a77.B1(messagePeerReaction.peer_id);
        int i = (B1 > 0L ? 1 : (B1 == 0L ? 0 : -1));
        int i2 = this.b;
        if (i > 0) {
            user = ef7.s1(i2).X1(Long.valueOf(B1));
            M0 = null;
        } else {
            M0 = ef7.s1(i2).M0(Long.valueOf(-B1));
            user = null;
        }
        c(user, M0, messagePeerReaction.reaction, false, messagePeerReaction.date, null, false, messagePeerReaction.dateIsSeen, false);
    }

    @Override
    public final void updateColors() {
        boolean z;
        int i;
        w5b w5bVar = this.w;
        if (w5bVar != null) {
            try {
                ul ulVar = w5bVar.a;
                if (ulVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && ulVar.G != null) {
                    if (this.y) {
                        i = xrb.G6;
                    } else {
                        i = xrb.z9;
                    }
                    ulVar.k(Integer.valueOf(xrb.v0(i, this.x)));
                    ff0 ff0Var = this.d;
                    if (ff0Var != null) {
                        ff0Var.invalidate();
                    }
                }
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(long j) {
    }
}
