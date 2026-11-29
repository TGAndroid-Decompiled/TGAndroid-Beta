package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public class t59 extends FrameLayout implements tqb {
    public static final x77 I;
    public static final x77 J;
    public static final x77 K;
    public static final x77 L;
    public long E;
    public final d92 F;
    public float G;
    public ValueAnimator H;
    public boolean a;
    public final int b;
    public final s59 c;
    public final fg0 d;
    public final yoa e;
    public final df0 f;
    public final df0 h;
    public int n;
    public final rc0 r;
    public final View s;
    public final w4b w;
    public final wqb x;
    public final boolean y;

    static {
        int i = brb.y6;
        I = new x77(2131232240, i);
        x77 x77Var = new x77(2131232329, i);
        x77Var.g = 16;
        x77Var.h = 16;
        x77Var.i = 5.66f;
        J = x77Var;
        int i2 = brb.Yk;
        K = new x77(2131231976, i2);
        L = new x77(2131231950, i2);
    }

    public t59(int i, int i2, wqb wqbVar, Context context, boolean z, boolean z2) {
        super(context);
        int i3;
        float f;
        float f2;
        float f3;
        float f4;
        this.r = new rc0((wqb) null);
        this.G = 1.0f;
        this.y = i;
        this.b = i2;
        this.x = wqbVar;
        this.F = new d92(this, wqbVar);
        setLayoutParams(new ja9(-1, hm.L(50.0f)));
        if (i == 1) {
            i3 = 48;
        } else {
            i3 = 34;
        }
        s59 s59Var = new s59(this, context, i);
        this.c = s59Var;
        float f5 = i3;
        s59Var.setRoundRadius(hm.L(f5));
        addView(s59Var, dve.i(f5, f5, 8388627, 10.0f, 0.0f, 0.0f, 0.0f));
        if (i == 1) {
            setClipChildren(false);
        }
        fg0 fg0Var = new fg0(context, (byte) 4);
        this.d = fg0Var;
        op7.i(fg0Var);
        fg0Var.setTextSize(16);
        asb.W(fg0Var, brb.E8, wqbVar);
        fg0Var.setEllipsizeByGradient(true);
        fg0Var.setImportantForAccessibility(2);
        fg0Var.setRightPadding(hm.L(30.0f));
        if (nd6.a0) {
            f = hm.L(30.0f);
        } else {
            f = 0.0f;
        }
        fg0Var.setTranslationX(f);
        fg0Var.setRightDrawableOutside(true);
        if (i == 1) {
            f2 = 7.66f;
            f3 = 73.0f;
        } else {
            f2 = 5.33f;
            f3 = 55.0f;
        }
        float f6 = f3;
        addView(fg0Var, dve.i(-1.0f, -2.0f, 55, f6, f2, 12.0f, 0.0f));
        w4b w4bVar = new w4b(this);
        this.w = w4bVar;
        fg0Var.setDrawablePadding(hm.L(3.0f));
        fg0Var.i(w4bVar.a);
        yoa yoaVar = new yoa(context);
        this.e = yoaVar;
        yoaVar.setTextSize(13);
        asb.W(yoaVar, brb.y6, wqbVar);
        yoaVar.setEllipsizeByGradient(true);
        yoaVar.setImportantForAccessibility(2);
        yoaVar.setTranslationX(nd6.a0 ? hm.L(30.0f) : 0.0f);
        if (i == 1) {
            f4 = 24.0f;
        } else {
            f4 = 19.0f;
        }
        addView(yoaVar, dve.i(-1.0f, -2.0f, 55, f6, f4, 20.0f, 0.0f));
        if (z2) {
            df0 df0Var = new df0(context);
            this.f = df0Var;
            addView(df0Var, dve.i(24.0f, 24.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
            df0 df0Var2 = new df0(context);
            this.h = df0Var2;
            addView(df0Var2, dve.i(22.0f, 35.0f, 8388629, 0.0f, 0.0f, 12.0f, 0.0f));
        }
        if (z) {
            View view = new View(context);
            this.s = view;
            view.setBackground(brb.L0(false));
            addView(view, dve.c(-1.0f, -1));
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
            ofFloat.addUpdateListener(new fx7(this, (byte) 27));
            this.H.addListener(new t7(this, f, (byte) 6));
            this.H.setInterpolator(r53.h);
            this.H.setDuration(420L);
            this.H.start();
            return;
        }
        this.G = f;
        invalidate();
    }

    public final void c(org.telegram.tgnet.TLRPC.User r20, org.telegram.tgnet.TLRPC.Chat r21, org.telegram.tgnet.TLRPC.Reaction r22, boolean r23, long r24, org.telegram.tgnet.tl.TL_stories.StoryItem r26, boolean r27, boolean r28, boolean r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t59.c(org.telegram.tgnet.TLRPC$User, org.telegram.tgnet.TLRPC$Chat, org.telegram.tgnet.TLRPC$Reaction, boolean, long, org.telegram.tgnet.tl.TL_stories$StoryItem, boolean, boolean, boolean):void");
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
            float L2 = hm.L(f);
            boolean z2 = nd6.a0;
            wqb wqbVar = this.x;
            if (z2) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - L2, getMeasuredHeight() - 1, brb.U0("paintDivider", wqbVar));
            } else {
                canvas.drawLine(L2, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, brb.U0("paintDivider", wqbVar));
            }
        }
        if (z) {
            canvas.restore();
        }
    }

    public float getAlphaInternal() {
        return this.G;
    }

    public wqb getResourcesProvider() {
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
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(hm.L(i3), 1073741824));
    }

    public void setUserReaction(TLRPC.MessagePeerReaction messagePeerReaction) {
        TLRPC.Chat N0;
        TLRPC.User user;
        if (messagePeerReaction == null) {
            return;
        }
        long B1 = s67.B1(messagePeerReaction.peer_id);
        int i = (B1 > 0L ? 1 : (B1 == 0L ? 0 : -1));
        int i2 = this.b;
        if (i > 0) {
            user = ye7.t1(i2).Y1(Long.valueOf(B1));
            N0 = null;
        } else {
            N0 = ye7.t1(i2).N0(Long.valueOf(-B1));
            user = null;
        }
        c(user, N0, messagePeerReaction.reaction, false, messagePeerReaction.date, null, false, messagePeerReaction.dateIsSeen, false);
    }

    @Override
    public final void updateColors() {
        boolean z;
        int i;
        w4b w4bVar = this.w;
        if (w4bVar != null) {
            try {
                um umVar = w4bVar.a;
                if (umVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && umVar.G != null) {
                    if (this.y) {
                        i = brb.G6;
                    } else {
                        i = brb.z9;
                    }
                    umVar.k(Integer.valueOf(brb.v0(i, this.x)));
                    fg0 fg0Var = this.d;
                    if (fg0Var != null) {
                        fg0Var.invalidate();
                    }
                }
            } catch (Exception e) {
                fd4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(long j) {
    }
}
