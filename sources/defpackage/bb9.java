package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public class bb9 extends FrameLayout implements bwb {
    public static final jb7 I;
    public static final jb7 J;
    public static final jb7 K;
    public static final jb7 L;
    public long E;
    public final v92 F;
    public float G;
    public ValueAnimator H;
    public boolean a;
    public final int b;
    public final ab9 c;
    public final ng0 d;
    public final kua e;
    public final lf0 f;
    public final lf0 h;
    public int n;
    public final zc0 r;
    public final View s;
    public final iab w;
    public final ewb x;
    public final boolean y;

    static {
        int i = jwb.y6;
        I = new jb7(2131232244, i);
        jb7 jb7Var = new jb7(2131232333, i);
        jb7Var.g = 16;
        jb7Var.h = 16;
        jb7Var.i = 5.66f;
        J = jb7Var;
        int i2 = jwb.Wk;
        K = new jb7(2131231980, i2);
        L = new jb7(2131231953, i2);
    }

    public bb9(int i, int i2, ewb ewbVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        this.r = new zc0((ewb) null);
        this.G = 1.0f;
        this.y = i;
        this.b = i2;
        this.x = ewbVar;
        this.F = new v92(this, ewbVar);
        setLayoutParams(new lf9(-1, am.M(50.0f)));
        if (i == 1) {
            i3 = 48;
        } else {
            i3 = 34;
        }
        ab9 ab9Var = new ab9(this, context, i);
        this.c = ab9Var;
        float f5 = i3;
        ab9Var.setRoundRadius(am.M(f5));
        addView(ab9Var, b1f.i(f5, f5, 8388627, 10.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            setClipChildren(false);
        }
        ng0 ng0Var = new ng0(context, (byte) 4);
        this.d = ng0Var;
        ru7.i(ng0Var);
        ng0Var.setTextSize(16);
        hxb.W(ng0Var, jwb.E8, ewbVar);
        ng0Var.setEllipsizeByGradient(true);
        ng0Var.setImportantForAccessibility(2);
        ng0Var.setRightPadding(am.M(30.0f));
        if (jh6.a0) {
            f = am.M(30.0f);
        } else {
            f = 0.0f;
        }
        ng0Var.setTranslationX(f);
        ng0Var.setRightDrawableOutside(true);
        if (i == 1) {
            f2 = 7.66f;
            f3 = 73.0f;
        } else {
            f2 = 5.33f;
            f3 = 55.0f;
        }
        float f6 = f3;
        addView(ng0Var, b1f.i(-1.0f, -2.0f, 55, f6, f2, 12.0f, 0.0f));
        iab iabVar = new iab(this);
        this.w = iabVar;
        ng0Var.setDrawablePadding(am.M(3.0f));
        ng0Var.i(iabVar.a);
        kua kuaVar = new kua(context);
        this.e = kuaVar;
        kuaVar.setTextSize(13);
        hxb.W(kuaVar, jwb.y6, ewbVar);
        kuaVar.setEllipsizeByGradient(true);
        kuaVar.setImportantForAccessibility(2);
        kuaVar.setTranslationX(jh6.a0 ? am.M(30.0f) : 0.0f);
        if (i == 1) {
            f4 = 24.0f;
        } else {
            f4 = 19.0f;
        }
        addView(kuaVar, b1f.i(-1.0f, -2.0f, 55, f6, f4, 20.0f, 0.0f));
        if (z2) {
            lf0 lf0Var = new lf0(context);
            this.f = lf0Var;
            addView(lf0Var, b1f.i(24.0f, 24.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
            lf0 lf0Var2 = new lf0(context);
            this.h = lf0Var2;
            addView(lf0Var2, b1f.i(22.0f, 35.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
        }
        if (z) {
            View view = new View(context);
            this.s = view;
            view.setBackground(jwb.M0(false));
            addView(view, b1f.c(-1.0f, -1));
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
            ofFloat.addUpdateListener(new e39(this, (byte) 5));
            this.H.addListener(new v7(this, f, (byte) 6));
            this.H.setInterpolator(r63.h);
            this.H.setDuration(420L);
            this.H.start();
            return;
        }
        this.G = f;
        invalidate();
    }

    public final void c(org.telegram.tgnet.TLRPC.User r20, org.telegram.tgnet.TLRPC.Chat r21, org.telegram.tgnet.TLRPC.Reaction r22, boolean r23, long r24, org.telegram.tgnet.tl.TL_stories.StoryItem r26, boolean r27, boolean r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bb9.c(org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$Reaction, boolean, long, org.telegram.tgnet.tl.TL_stories$StoryItem, boolean, boolean, boolean):void");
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
            float M = am.M(f);
            boolean z2 = jh6.a0;
            ewb ewbVar = this.x;
            if (z2) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - M, getMeasuredHeight() - 1, jwb.V0("paintDivider", ewbVar));
            } else {
                canvas.drawLine(M, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, jwb.V0("paintDivider", ewbVar));
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public float getAlphaInternal() {
        return this.G;
    }

    public ewb getResourcesProvider() {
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(i3), 1073741824));
    }

    public void setUserReaction(TLRPC.MessagePeerReaction messagePeerReaction) {
        TLRPC.Chat M0;
        TLRPC.User user;
        if (messagePeerReaction == null) {
            return;
        }
        long C1 = ca7.C1(messagePeerReaction.peer_id);
        int i = (C1 > 0L ? 1 : (C1 == 0L ? 0 : -1));
        int i2 = this.b;
        if (i > 0) {
            user = li7.s1(i2).X1(Long.valueOf(C1));
            M0 = null;
        } else {
            M0 = li7.s1(i2).M0(Long.valueOf(-C1));
            user = null;
        }
        c(user, M0, messagePeerReaction.reaction, false, messagePeerReaction.date, null, false, messagePeerReaction.dateIsSeen, false);
    }

    @Override
    public final void updateColors() {
        boolean z;
        int i;
        iab iabVar = this.w;
        if (iabVar != null) {
            try {
                nm nmVar = iabVar.a;
                if (nmVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && nmVar.G != null) {
                    if (this.y) {
                        i = jwb.G6;
                    } else {
                        i = jwb.z9;
                    }
                    nmVar.k(Integer.valueOf(jwb.w0(i, this.x)));
                    ng0 ng0Var = this.d;
                    if (ng0Var != null) {
                        ng0Var.invalidate();
                    }
                }
            } catch (Exception e) {
                lf4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(long j) {
    }
}
