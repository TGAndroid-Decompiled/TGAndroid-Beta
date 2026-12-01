package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public class v79 extends FrameLayout implements xsb {
    public static final f97 I;
    public static final f97 J;
    public static final f97 K;
    public static final f97 L;
    public long E;
    public final b92 F;
    public float G;
    public ValueAnimator H;
    public boolean a;
    public final int b;
    public final u79 c;
    public final pf0 d;
    public final era e;
    public final ne0 f;
    public final ne0 h;
    public int n;
    public final bc0 r;
    public final View s;
    public final c7b w;
    public final atb x;
    public final boolean y;

    static {
        int i = etb.y6;
        I = new f97(2131232242, i);
        f97 f97Var = new f97(2131232331, i);
        f97Var.g = 16;
        f97Var.h = 16;
        f97Var.i = 5.66f;
        J = f97Var;
        int i2 = etb.Yk;
        K = new f97(2131231978, i2);
        L = new f97(2131231952, i2);
    }

    public v79(int i, int i2, atb atbVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        this.r = new bc0((atb) null);
        this.G = 1.0f;
        this.y = i;
        this.b = i2;
        this.x = atbVar;
        this.F = new b92(this, atbVar);
        setLayoutParams(new lc9(-1, gl.M(50.0f)));
        if (i == 1) {
            i3 = 48;
        } else {
            i3 = 34;
        }
        u79 u79Var = new u79(this, context, i);
        this.c = u79Var;
        float f5 = i3;
        u79Var.setRoundRadius(gl.M(f5));
        addView(u79Var, vxe.i(f5, f5, 8388627, 10.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            setClipChildren(false);
        }
        pf0 pf0Var = new pf0(context, (byte) 4);
        this.d = pf0Var;
        or7.i(pf0Var);
        pf0Var.setTextSize(16);
        cub.W(pf0Var, etb.E8, atbVar);
        pf0Var.setEllipsizeByGradient(true);
        pf0Var.setImportantForAccessibility(2);
        pf0Var.setRightPadding(gl.M(30.0f));
        if (ue6.a0) {
            f = gl.M(30.0f);
        } else {
            f = 0.0f;
        }
        pf0Var.setTranslationX(f);
        pf0Var.setRightDrawableOutside(true);
        if (i == 1) {
            f2 = 7.66f;
            f3 = 73.0f;
        } else {
            f2 = 5.33f;
            f3 = 55.0f;
        }
        float f6 = f3;
        addView(pf0Var, vxe.i(-1.0f, -2.0f, 55, f6, f2, 12.0f, 0.0f));
        c7b c7bVar = new c7b(this);
        this.w = c7bVar;
        pf0Var.setDrawablePadding(gl.M(3.0f));
        pf0Var.i(c7bVar.a);
        era eraVar = new era(context);
        this.e = eraVar;
        eraVar.setTextSize(13);
        cub.W(eraVar, etb.y6, atbVar);
        eraVar.setEllipsizeByGradient(true);
        eraVar.setImportantForAccessibility(2);
        eraVar.setTranslationX(ue6.a0 ? gl.M(30.0f) : 0.0f);
        if (i == 1) {
            f4 = 24.0f;
        } else {
            f4 = 19.0f;
        }
        addView(eraVar, vxe.i(-1.0f, -2.0f, 55, f6, f4, 20.0f, 0.0f));
        if (z2) {
            ne0 ne0Var = new ne0(context);
            this.f = ne0Var;
            addView(ne0Var, vxe.i(24.0f, 24.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
            ne0 ne0Var2 = new ne0(context);
            this.h = ne0Var2;
            addView(ne0Var2, vxe.i(22.0f, 35.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
        }
        if (z) {
            View view = new View(context);
            this.s = view;
            view.setBackground(etb.L0(false));
            addView(view, vxe.c(-1.0f, -1));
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
            ofFloat.addUpdateListener(new ws7(this, (byte) 29));
            this.H.addListener(new t7(this, f, (byte) 6));
            this.H.setInterpolator(q53.h);
            this.H.setDuration(420L);
            this.H.start();
            return;
        }
        this.G = f;
        invalidate();
    }

    public final void c(org.telegram.tgnet.TLRPC.User r20, org.telegram.tgnet.TLRPC.Chat r21, org.telegram.tgnet.TLRPC.Reaction r22, boolean r23, long r24, org.telegram.tgnet.tl.TL_stories.StoryItem r26, boolean r27, boolean r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v79.c(org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$Reaction, boolean, long, org.telegram.tgnet.tl.TL_stories$StoryItem, boolean, boolean, boolean):void");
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
            boolean z2 = ue6.a0;
            atb atbVar = this.x;
            if (z2) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, etb.U0("paintDivider", atbVar));
            } else {
                canvas.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, etb.U0("paintDivider", atbVar));
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public float getAlphaInternal() {
        return this.G;
    }

    public atb getResourcesProvider() {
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
        long B1 = z77.B1(messagePeerReaction.peer_id);
        int i = (B1 > 0L ? 1 : (B1 == 0L ? 0 : -1));
        int i2 = this.b;
        if (i > 0) {
            user = fg7.s1(i2).X1(Long.valueOf(B1));
            M0 = null;
        } else {
            M0 = fg7.s1(i2).M0(Long.valueOf(-B1));
            user = null;
        }
        c(user, M0, messagePeerReaction.reaction, false, messagePeerReaction.date, null, false, messagePeerReaction.dateIsSeen, false);
    }

    @Override
    public final void updateColors() {
        boolean z;
        int i;
        c7b c7bVar = this.w;
        if (c7bVar != null) {
            try {
                tl tlVar = c7bVar.a;
                if (tlVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && tlVar.G != null) {
                    if (this.y) {
                        i = etb.G6;
                    } else {
                        i = etb.z9;
                    }
                    tlVar.k(Integer.valueOf(etb.v0(i, this.x)));
                    pf0 pf0Var = this.d;
                    if (pf0Var != null) {
                        pf0Var.invalidate();
                    }
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(long j) {
    }
}
