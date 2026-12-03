package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public class m89 extends FrameLayout implements otb {
    public static final y97 I;
    public static final y97 J;
    public static final y97 K;
    public static final y97 L;
    public long E;
    public final o92 F;
    public float G;
    public ValueAnimator H;
    public boolean a;
    public final int b;
    public final l89 c;
    public final cg0 d;
    public final tra e;
    public final af0 f;
    public final af0 h;
    public int n;
    public final oc0 r;
    public final View s;
    public final u7b w;
    public final rtb x;
    public final boolean y;

    static {
        int i = wtb.y6;
        I = new y97(2131232242, i);
        y97 y97Var = new y97(2131232331, i);
        y97Var.g = 16;
        y97Var.h = 16;
        y97Var.i = 5.66f;
        J = y97Var;
        int i2 = wtb.Yk;
        K = new y97(2131231978, i2);
        L = new y97(2131231952, i2);
    }

    public m89(int i, int i2, rtb rtbVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        this.r = new oc0((rtb) null);
        this.G = 1.0f;
        this.y = i;
        this.b = i2;
        this.x = rtbVar;
        this.F = new o92(this, rtbVar);
        setLayoutParams(new ad9(-1, ol.M(50.0f)));
        if (i == 1) {
            i3 = 48;
        } else {
            i3 = 34;
        }
        l89 l89Var = new l89(this, context, i);
        this.c = l89Var;
        float f5 = i3;
        l89Var.setRoundRadius(ol.M(f5));
        addView(l89Var, sye.i(f5, f5, 8388627, 10.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            setClipChildren(false);
        }
        cg0 cg0Var = new cg0(context, (byte) 4);
        this.d = cg0Var;
        ds7.i(cg0Var);
        cg0Var.setTextSize(16);
        uub.W(cg0Var, wtb.E8, rtbVar);
        cg0Var.setEllipsizeByGradient(true);
        cg0Var.setImportantForAccessibility(2);
        cg0Var.setRightPadding(ol.M(30.0f));
        if (of6.a0) {
            f = ol.M(30.0f);
        } else {
            f = 0.0f;
        }
        cg0Var.setTranslationX(f);
        cg0Var.setRightDrawableOutside(true);
        if (i == 1) {
            f2 = 7.66f;
            f3 = 73.0f;
        } else {
            f2 = 5.33f;
            f3 = 55.0f;
        }
        float f6 = f3;
        addView(cg0Var, sye.i(-1.0f, -2.0f, 55, f6, f2, 12.0f, 0.0f));
        u7b u7bVar = new u7b(this);
        this.w = u7bVar;
        cg0Var.setDrawablePadding(ol.M(3.0f));
        cg0Var.i(u7bVar.a);
        tra traVar = new tra(context);
        this.e = traVar;
        traVar.setTextSize(13);
        uub.W(traVar, wtb.y6, rtbVar);
        traVar.setEllipsizeByGradient(true);
        traVar.setImportantForAccessibility(2);
        traVar.setTranslationX(of6.a0 ? ol.M(30.0f) : 0.0f);
        if (i == 1) {
            f4 = 24.0f;
        } else {
            f4 = 19.0f;
        }
        addView(traVar, sye.i(-1.0f, -2.0f, 55, f6, f4, 20.0f, 0.0f));
        if (z2) {
            af0 af0Var = new af0(context);
            this.f = af0Var;
            addView(af0Var, sye.i(24.0f, 24.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
            af0 af0Var2 = new af0(context);
            this.h = af0Var2;
            addView(af0Var2, sye.i(22.0f, 35.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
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
            ofFloat.addUpdateListener(new lt7(this, (byte) 29));
            this.H.addListener(new t7(this, f, (byte) 6));
            this.H.setInterpolator(j63.h);
            this.H.setDuration(420L);
            this.H.start();
            return;
        }
        this.G = f;
        invalidate();
    }

    public final void c(org.telegram.tgnet.TLRPC.User r20, org.telegram.tgnet.TLRPC.Chat r21, org.telegram.tgnet.TLRPC.Reaction r22, boolean r23, long r24, org.telegram.tgnet.tl.TL_stories.StoryItem r26, boolean r27, boolean r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m89.c(org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$Reaction, boolean, long, org.telegram.tgnet.tl.TL_stories$StoryItem, boolean, boolean, boolean):void");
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
            float M = ol.M(f);
            boolean z2 = of6.a0;
            rtb rtbVar = this.x;
            if (z2) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, wtb.U0("paintDivider", rtbVar));
            } else {
                canvas.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, wtb.U0("paintDivider", rtbVar));
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public float getAlphaInternal() {
        return this.G;
    }

    public rtb getResourcesProvider() {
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ol.M(i3), 1073741824));
    }

    public void setUserReaction(TLRPC.MessagePeerReaction messagePeerReaction) {
        TLRPC.Chat M0;
        TLRPC.User user;
        if (messagePeerReaction == null) {
            return;
        }
        long B1 = s87.B1(messagePeerReaction.peer_id);
        int i = (B1 > 0L ? 1 : (B1 == 0L ? 0 : -1));
        int i2 = this.b;
        if (i > 0) {
            user = yg7.s1(i2).X1(Long.valueOf(B1));
            M0 = null;
        } else {
            M0 = yg7.s1(i2).M0(Long.valueOf(-B1));
            user = null;
        }
        c(user, M0, messagePeerReaction.reaction, false, messagePeerReaction.date, null, false, messagePeerReaction.dateIsSeen, false);
    }

    @Override
    public final void updateColors() {
        boolean z;
        int i;
        u7b u7bVar = this.w;
        if (u7bVar != null) {
            try {
                bm bmVar = u7bVar.a;
                if (bmVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && bmVar.G != null) {
                    if (this.y) {
                        i = wtb.G6;
                    } else {
                        i = wtb.z9;
                    }
                    bmVar.k(Integer.valueOf(wtb.v0(i, this.x)));
                    cg0 cg0Var = this.d;
                    if (cg0Var != null) {
                        cg0Var.invalidate();
                    }
                }
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(long j) {
    }
}
