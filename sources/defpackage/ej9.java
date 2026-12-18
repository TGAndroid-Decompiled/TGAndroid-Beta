package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public class ej9 extends FrameLayout implements c6c {
    public static final zh7 L;
    public static final zh7 M;
    public static final zh7 N;
    public static final zh7 O;
    public long H;
    public final ya2 I;
    public float J;
    public ValueAnimator K;
    public boolean a;
    public final int b;
    public final dj9 c;
    public final zg0 d;
    public final t3b e;
    public final xf0 f;
    public final xf0 h;
    public int n;
    public final ld0 r;
    public final View s;
    public final tjb w;
    public final f6c x;
    public final boolean y;

    static {
        int i = j6c.s6;
        L = new zh7(2131232248, i);
        zh7 zh7Var = new zh7(2131232337, i);
        zh7Var.g = 16;
        zh7Var.h = 16;
        zh7Var.i = 5.66f;
        M = zh7Var;
        int i2 = j6c.Qk;
        N = new zh7(2131231984, i2);
        O = new zh7(2131231957, i2);
    }

    public ej9(int i, int i2, f6c f6cVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        this.r = new ld0((f6c) null);
        this.J = 1.0f;
        this.y = i;
        this.b = i2;
        this.x = f6cVar;
        this.I = new ya2(this, f6cVar);
        setLayoutParams(new on9(-1, cm.M(50.0f)));
        if (i == 1) {
            i3 = 48;
        } else {
            i3 = 34;
        }
        dj9 dj9Var = new dj9(this, context, i);
        this.c = dj9Var;
        float f5 = i3;
        dj9Var.setRoundRadius(cm.M(f5));
        addView(dj9Var, zdf.i(f5, f5, 8388627, 10.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            setClipChildren(false);
        }
        zg0 zg0Var = new zg0(context, (byte) 4);
        this.d = zg0Var;
        v18.i(zg0Var);
        zg0Var.setTextSize(16);
        m7c.W(zg0Var, j6c.y8, f6cVar);
        zg0Var.setEllipsizeByGradient(true);
        zg0Var.setImportantForAccessibility(2);
        zg0Var.setRightPadding(cm.M(30.0f));
        if (on6.a0) {
            f = cm.M(30.0f);
        } else {
            f = 0.0f;
        }
        zg0Var.setTranslationX(f);
        zg0Var.setRightDrawableOutside(true);
        if (i == 1) {
            f2 = 7.66f;
            f3 = 73.0f;
        } else {
            f2 = 5.33f;
            f3 = 55.0f;
        }
        float f6 = f3;
        addView(zg0Var, zdf.i(-1.0f, -2.0f, 55, f6, f2, 12.0f, 0.0f));
        tjb tjbVar = new tjb(this);
        this.w = tjbVar;
        zg0Var.setDrawablePadding(cm.M(3.0f));
        zg0Var.i(tjbVar.a);
        t3b t3bVar = new t3b(context);
        this.e = t3bVar;
        t3bVar.setTextSize(13);
        m7c.W(t3bVar, j6c.s6, f6cVar);
        t3bVar.setEllipsizeByGradient(true);
        t3bVar.setImportantForAccessibility(2);
        t3bVar.setTranslationX(on6.a0 ? cm.M(30.0f) : 0.0f);
        if (i == 1) {
            f4 = 24.0f;
        } else {
            f4 = 19.0f;
        }
        addView(t3bVar, zdf.i(-1.0f, -2.0f, 55, f6, f4, 20.0f, 0.0f));
        if (z2) {
            xf0 xf0Var = new xf0(context);
            this.f = xf0Var;
            addView(xf0Var, zdf.i(24.0f, 24.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
            xf0 xf0Var2 = new xf0(context);
            this.h = xf0Var2;
            addView(xf0Var2, zdf.i(22.0f, 35.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
        }
        if (z) {
            View view = new View(context);
            this.s = view;
            view.setBackground(j6c.K0(false));
            addView(view, zdf.c(-1.0f, -1));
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
            ofFloat.addUpdateListener(new v79(this, (byte) 7));
            this.K.addListener(new v7(this, f, (byte) 6));
            this.K.setInterpolator(i83.h);
            this.K.setDuration(420L);
            this.K.start();
            return;
        }
        this.J = f;
        invalidate();
    }

    public final void c(org.telegram.tgnet.TLRPC.User r20, org.telegram.tgnet.TLRPC.Chat r21, org.telegram.tgnet.TLRPC.Reaction r22, boolean r23, long r24, org.telegram.tgnet.tl.TL_stories.StoryItem r26, boolean r27, boolean r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ej9.c(org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$Reaction, boolean, long, org.telegram.tgnet.tl.TL_stories$StoryItem, boolean, boolean, boolean):void");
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
            float M2 = cm.M(f);
            boolean z2 = on6.a0;
            f6c f6cVar = this.x;
            if (z2) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M2, getMeasuredHeight() - 1, j6c.T0(f6cVar));
            } else {
                canvas.drawLine(M2, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, j6c.T0(f6cVar));
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public float getAlphaInternal() {
        return this.J;
    }

    public f6c getResourcesProvider() {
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(i3), 1073741824));
    }

    public void setUserReaction(TLRPC.MessagePeerReaction messagePeerReaction) {
        TLRPC.Chat M0;
        TLRPC.User user;
        if (messagePeerReaction == null) {
            return;
        }
        long C1 = ug7.C1(messagePeerReaction.peer_id);
        int i = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
        int i2 = this.b;
        if (i > 0) {
            user = ep7.s1(i2).X1(Long.valueOf(C1));
            M0 = null;
        } else {
            M0 = ep7.s1(i2).M0(Long.valueOf(-C1));
            user = null;
        }
        c(user, M0, messagePeerReaction.reaction, false, messagePeerReaction.date, null, false, messagePeerReaction.dateIsSeen, false);
    }

    @Override
    public final void updateColors() {
        boolean z;
        int i;
        tjb tjbVar = this.w;
        if (tjbVar != null) {
            try {
                pm pmVar = tjbVar.a;
                if (pmVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && pmVar.J != null) {
                    if (this.y) {
                        i = j6c.A6;
                    } else {
                        i = j6c.t9;
                    }
                    pmVar.k(Integer.valueOf(j6c.u0(i, this.x)));
                    zg0 zg0Var = this.d;
                    if (zg0Var != null) {
                        zg0Var.invalidate();
                    }
                }
            } catch (Exception e) {
                pj4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(long j) {
    }
}
