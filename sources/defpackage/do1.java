package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import java.util.Stack;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public class do1 extends di0 implements r28, ww5 {
    public final co1 A0;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public boolean P;
    public rhc Q;
    public float R;
    public float S;
    public int T;
    public boolean U;
    public float V;
    public float W;
    public boolean a0;
    public boolean b0;
    public final oqa c0;
    public final ql9 d0;
    public final t71 e;
    public boolean e0;
    public final boolean f;
    public bo1 f0;
    public qh7 g0;
    public View h;
    public qh7 h0;
    public boolean i0;
    public int j0;
    public CharSequence k0;
    public int l0;
    public Paint m0;
    public URLSpan n;
    public boolean n0;
    public ao1 o0;
    public final z6c p0;
    public float q0;
    public boolean r;
    public final Paint r0;
    public boolean s;
    public boolean s0;
    public View.OnClickListener t0;
    public int u0;
    public SpannableStringBuilder v0;
    public final int w;
    public boolean w0;
    public final pqa x;
    public Runnable x0;
    public int y;
    public PorterDuffColorFilter y0;
    public int z0;

    public do1(z6c z6cVar, Context context, boolean z) {
        super(context);
        this.e = new t71(this);
        this.w = yuc.w0;
        this.x = new pqa(this);
        this.P = true;
        oqa oqaVar = new oqa(null);
        this.c0 = oqaVar;
        this.d0 = new ql9(this, oqaVar);
        this.l0 = -1;
        this.n0 = false;
        this.r0 = new Paint(1);
        this.A0 = new co1(this);
        this.f = z;
        this.p0 = z6cVar;
        oqaVar.b = z6cVar;
    }

    private ColorFilter getTextEmojiColorFilter() {
        StaticLayout staticLayout = this.x.b;
        if (staticLayout != null) {
            return L(staticLayout.getPaint().getColor());
        }
        return null;
    }

    public static do1 z(Context context, ee2 ee2Var, boolean z, z6c z6cVar) {
        switch (ee2Var.ordinal()) {
            case 13:
                return new gc2(z6cVar, context, z);
            case 14:
                return new gc2(z6cVar, context, z);
            case 15:
                return new gc2(z6cVar, context, z);
            case 16:
                return new hc2(z6cVar, context, z);
            case 17:
                ?? hc2Var = new hc2(z6cVar, context, z);
                hc2Var.I0 = -1;
                return hc2Var;
            case 18:
                return new hc2(z6cVar, context, z);
            case 19:
                return new hh2(z6cVar, context, z);
            case 20:
                return new ih2(z6cVar, context, z);
            default:
                return new do1(z6cVar, context, z);
        }
    }

    public final void B(int r18, java.lang.CharSequence r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.do1.B(int, java.lang.CharSequence):void");
    }

    public StaticLayout C(int i, TextPaint textPaint, CharSequence charSequence) {
        return new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
    }

    public final void D(Canvas canvas, boolean z) {
        float f;
        Paint O;
        Paint paint;
        RectF M;
        if (this.f) {
            if (!T() || z) {
                if (!T() && z) {
                    return;
                }
            } else {
                return;
            }
        }
        pqa pqaVar = this.x;
        if (pqaVar.a(getWidth(), getMeasuredWidth() / 2) && (M = M(cn.M(4.0f))) != null) {
            pqaVar.c(M, cn.M(15.0f));
        }
        if (!this.U) {
            this.T = ((ViewGroup) getParent()).getMeasuredHeight();
        }
        d0(0.0f, 0.0f);
        boolean z2 = this instanceof au1;
        z6c z6cVar = this.p0;
        float f2 = 1.0f;
        if (z2 && !d7c.h1(z6cVar)) {
            f = 0.75f;
        } else {
            f = 1.0f;
        }
        if (z && (getAlpha() != 1.0f || z2)) {
            f2 = getAlpha() * f;
        } else if (z2) {
            f2 = f;
        }
        int i = this.l0;
        if (i >= 0) {
            int u0 = d7c.u0(i, z6cVar);
            Paint paint2 = this.m0;
            if (paint2 == null) {
                paint2 = new Paint(1);
                this.m0 = paint2;
            }
            paint2.setColor(u0);
            this.m0.setAlpha(pl4.f(f2, Color.alpha(u0)));
            O = this.m0;
        } else {
            O = O(f2, 1);
        }
        qh7 qh7Var = this.g0;
        if (qh7Var == null || !qh7Var.k2) {
            Paint paint3 = this.r0;
            int alpha = paint3.getAlpha();
            if (this.q0 > 0.0f && z) {
                paint3.setAlpha((int) (getAlpha() * alpha));
            }
            if (this.q0 > 0.0f) {
                paint = paint3;
            } else {
                paint = null;
            }
            pqaVar.b(canvas, O, paint);
            paint3.setAlpha(alpha);
        }
        F(canvas, O, z);
    }

    public void I(Canvas canvas) {
        canvas.save();
        canvas.translate(this.M / 2.0f, getPaddingTop());
        ColorFilter textEmojiColorFilter = getTextEmojiColorFilter();
        pqa pqaVar = this.x;
        pqaVar.getClass();
        canvas.save();
        canvas.translate(pqaVar.g, pqaVar.f);
        co.drawAnimatedEmojis(canvas, pqaVar.b, pqaVar.k, 0.0f, pqaVar.h, 0.0f, 0.0f, 0.0f, 1.0f, textEmojiColorFilter);
        canvas.restore();
        H(canvas);
        canvas.restore();
        if (this.Q != null) {
            float f = this.S;
            float f2 = this.R;
            this.c0.c(getMeasuredWidth(), this.T, f, f2);
            this.Q.c(canvas, getWidth(), this.M, 0.0f, 1.0f, getAlpha(), this.P);
        }
    }

    public final void J(Canvas canvas, boolean z) {
        if (this.f) {
            if (!T() || z) {
                if (!T() && z) {
                    return;
                }
            } else {
                return;
            }
        }
        K(canvas, z, false, null);
    }

    public final void K(Canvas canvas, boolean z, boolean z2, Integer num) {
        float f;
        Canvas canvas2;
        float f2 = 1.0f;
        if (z) {
            f = getAlpha();
        } else {
            f = 1.0f;
        }
        if (f > 0.0f) {
            d0(0.0f, 0.0f);
            qh7 qh7Var = this.g0;
            if (qh7Var != null && qh7Var.c6()) {
                ql9 ql9Var = this.d0;
                ql9Var.getClass();
                ql9Var.a = 1.0f;
                int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i < 0) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                co1 co1Var = this.A0;
                if (co1Var.b) {
                    f2 = co1Var.c;
                }
                if (z2) {
                    ql9Var.e(canvas2, f2);
                } else {
                    ql9Var.d(canvas2, f2, num);
                }
                if (i < 0) {
                    canvas2.restore();
                }
            }
        }
    }

    public final ColorFilter L(int i) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (i == this.z0 && (porterDuffColorFilter = this.y0) != null) {
            return porterDuffColorFilter;
        }
        this.z0 = i;
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        this.y0 = porterDuffColorFilter2;
        return porterDuffColorFilter2;
    }

    public RectF M(int i) {
        return null;
    }

    public CharSequence N(qh7 qh7Var) {
        return null;
    }

    public final Paint O(float f, int i) {
        Paint paint;
        float f2;
        float f3;
        bo1 bo1Var = this.f0;
        if (bo1Var != null) {
            z63 z63Var = (z63) bo1Var;
            if (i == 1) {
                pc8 pc8Var = ((wg7) z63Var.d).h;
                pc8Var.A0 = true;
                wo0 wo0Var = (wo0) z63Var.c;
                boolean z = pc8Var.G0;
                if (wo0Var.r != z) {
                    wo0Var.r = z;
                    if (wo0Var.i == 10) {
                        ColorMatrix colorMatrix = new ColorMatrix();
                        colorMatrix.setSaturation(1.6f);
                        if (wo0Var.r) {
                            f2 = 0.97f;
                        } else {
                            f2 = 0.92f;
                        }
                        cn.p2(colorMatrix, f2);
                        if (wo0Var.r) {
                            f3 = 0.12f;
                        } else {
                            f3 = -0.06f;
                        }
                        cn.h(colorMatrix, f3);
                        wo0Var.h.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                        wo0Var.g.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    }
                }
                paint = wo0Var.c(f);
            } else {
                paint = null;
            }
            if (paint != null) {
                return paint;
            }
        }
        return this.c0.b(f, i);
    }

    public final Paint Q(String str) {
        TextPaint textPaint;
        bo1 bo1Var = this.f0;
        Paint paint = null;
        if (bo1Var != null) {
            z63 z63Var = (z63) bo1Var;
            if (!"paintChatActionText".equals(str) && !"paintChatActionText2".equals(str)) {
                textPaint = null;
            } else {
                textPaint = (TextPaint) z63Var.b;
            }
            if (textPaint != null) {
                return textPaint;
            }
        }
        z6c z6cVar = this.p0;
        if (z6cVar != null) {
            paint = z6cVar.c(str);
        }
        if (paint != null) {
            return paint;
        }
        return d7c.W0(str);
    }

    public boolean R() {
        return false;
    }

    public final boolean T() {
        if (this.l0 < 0) {
            z6c z6cVar = this.p0;
            if (z6cVar != null) {
                if (z6cVar.g()) {
                    return true;
                }
                return false;
            } else if (d7c.X.e()) {
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public final void U() {
        View view = this.h;
        if (view != null) {
            view.invalidate();
        }
        if (this.w0 && getParent() != null) {
            View view2 = (View) getParent();
            if (view2.getParent() != null) {
                view2.invalidate();
                ((View) view2.getParent()).invalidate();
            }
        }
    }

    public final void V() {
        ao1 ao1Var = this.o0;
        if (ao1Var != null && ao1Var.f()) {
            super.invalidate();
        } else if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public int W() {
        return -1;
    }

    public boolean X(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public final void Z(CharacterStyle characterStyle) {
        if (this.o0 != null && (characterStyle instanceof URLSpan)) {
            String url = ((URLSpan) characterStyle).getURL();
            if (url.startsWith("task")) {
                this.o0.p(this, this.g0.R1(), Integer.parseInt(url.substring(5)));
                return;
            }
            if (url.startsWith("topic")) {
                URLSpan uRLSpan = this.n;
                if (uRLSpan instanceof csc) {
                    TLObject tLObject = ((csc) uRLSpan).c;
                    if (tLObject instanceof TLRPC.TL_forumTopic) {
                        nx4.m(this.o0.x(), -this.o0.a(), (TLRPC.TL_forumTopic) tLObject, 0);
                        return;
                    }
                    return;
                }
            }
            if (url.startsWith("invite")) {
                URLSpan uRLSpan2 = this.n;
                if (uRLSpan2 instanceof csc) {
                    TLObject tLObject2 = ((csc) uRLSpan2).c;
                    if (tLObject2 instanceof TLRPC.TL_chatInviteExported) {
                        this.o0.C((TLRPC.TL_chatInviteExported) tLObject2);
                        return;
                    }
                    return;
                }
            }
            if (url.startsWith("game")) {
                this.o0.L(this, this.g0.R1());
            } else if (url.startsWith("http")) {
                k31.u(getContext(), url);
            } else {
                this.o0.p0(Long.parseLong(url));
            }
        }
    }

    @Override
    public final boolean a() {
        return false;
    }

    public final void b0(int i, boolean z, boolean z2) {
        String u;
        int i2 = this.j0;
        if (i2 != i && i2 / 3600 != i / 3600) {
            if (z) {
                if (i == 2147483646) {
                    u = uo6.M0(2131748131, "MessageScheduledUntilOnline");
                } else {
                    u = uo6.a0("MessageScheduledOn", null, 2131748167, uo6.u(i, false));
                }
            } else {
                u = uo6.u(i, false);
            }
            this.j0 = i;
            CharSequence charSequence = this.k0;
            if (charSequence == null || !TextUtils.equals(u, charSequence)) {
                this.k0 = u;
                this.v0 = null;
                h0(z2);
            }
        }
    }

    @Override
    public final void c(TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        ao1 ao1Var = this.o0;
        if (ao1Var != null) {
            ao1Var.K(this, reactionCount, z, f, f2);
        }
    }

    public void c0(qh7 qh7Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        TLRPC.TL_messageReactions tL_messageReactions;
        do1 do1Var;
        StaticLayout staticLayout;
        if (qh7Var != null) {
            if (this.g0 == qh7Var && (((staticLayout = this.x.b) == null || TextUtils.equals(staticLayout.getText(), qh7Var.v)) && ((this.b0 || qh7Var.C == null) && !z && !qh7Var.M1))) {
                return;
            }
            boolean z5 = e41.a;
            this.v0 = null;
            qh7 qh7Var2 = this.g0;
            boolean z6 = true;
            if (qh7Var2 != null && qh7Var2.m1 == qh7Var.m1) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                qh7Var.o1 = qh7Var2.o1;
            }
            this.g0 = qh7Var;
            qh7Var.M1 = false;
            if (qh7Var.C != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.b0 = z3;
            this.y = 0;
            if (z2 || qh7Var.H) {
                qh7Var.H = false;
                TLRPC.Message message = qh7Var.k;
                if (message != null && (tL_messageReactions = message.reactions) != null && tL_messageReactions.reactions_as_tags) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean c6 = qh7Var.c6();
                z6c z6cVar = this.p0;
                ql9 ql9Var = this.d0;
                if (c6) {
                    ql9Var.r(qh7Var, z4, z6cVar);
                } else {
                    ql9Var.r(null, false, z6cVar);
                }
            }
            if (qh7Var.J0 != -1) {
                slf.b(this, 0.02f, 1.2f);
                this.u0 = Math.max(cn.M(250.0f), ss5.a(qh7Var.v, (TextPaint) Q("paintChatActionText")));
                s89 X0 = yi1.X0(qh7Var.v);
                if (X0 != null) {
                    X0.g = this;
                }
            } else {
                setStateListAnimator(null);
                this.u0 = 0;
            }
            ee2 ee2Var = qh7Var.U;
            ee2 ee2Var2 = ee2.b;
            if (ee2Var == ee2Var2) {
                ee2Var2 = ee2.a(qh7Var);
            }
            if (ee2Var2 != getItemType()) {
                z6 = false;
            }
            this.i0 = z6;
            if (z6) {
                this.h0 = null;
            } else if (this.h0 != qh7Var && this.o0 != null) {
                this.h0 = qh7Var;
                post(new bl1(this, qh7Var, (byte) 4));
            }
            t(qh7Var, this.i0, z2);
            if (this.N && this.H && this.L && (this.I || this.J || this.K)) {
                this.O = cn.M(33.0f);
                rhc rhcVar = this.Q;
                if (rhcVar == null) {
                    do1Var = this;
                    rhc rhcVar2 = new rhc(this.w, do1Var, this.p0, this.c0, true);
                    do1Var.Q = rhcVar2;
                    rhcVar2.t = new zn1(do1Var, (byte) 0);
                    rhcVar = rhcVar2;
                } else {
                    do1Var = this;
                }
                if (!rhcVar.e(do1Var.g0)) {
                    do1Var.Q.b();
                    do1Var.Q = null;
                    do1Var.O = 0;
                } else if (do1Var.s0) {
                    do1Var.Q.a();
                }
            } else {
                do1Var = this;
                rhc rhcVar3 = do1Var.Q;
                if (rhcVar3 != null) {
                    rhcVar3.b();
                    do1Var.Q = null;
                }
                do1Var.O = 0;
            }
            int paddingTop = do1Var.getPaddingTop();
            int i = do1Var.O;
            if (paddingTop != i) {
                do1Var.setPadding(0, i, 0, 0);
            }
            nx4.b(qh7Var);
            do1Var.requestLayout();
        }
    }

    public final void d0(float f, float f2) {
        float f3 = this.S;
        this.c0.c(getMeasuredWidth(), this.T, (this.M / 2.0f) + f3 + f, this.R + getPaddingTop() + f2);
    }

    @Override
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.o1) {
            setSpoilersSuppressed(false);
        } else if (i == v28.r4) {
            invalidate();
        } else if (i == v28.n1) {
            setSpoilersSuppressed(true);
        }
    }

    public final void e0(float f, float f2, float f3, int i) {
        this.U = true;
        this.T = i;
        this.R = f;
        this.S = f2;
        this.q0 = f3;
        this.r0.setColor(mr2.p(-16777216, (int) (f3 * 255.0f)));
        invalidate();
    }

    @Override
    public final boolean f() {
        return false;
    }

    public final void f0(float f, int i) {
        this.U = true;
        this.T = i;
        this.R = f;
        this.S = 0.0f;
    }

    public boolean g0() {
        return false;
    }

    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public int getBoundsLeft() {
        return (this.M / 2) + this.x.n;
    }

    @Override
    public int getBoundsRight() {
        return (this.M / 2) + this.x.o;
    }

    public int getCardExtraHeight() {
        return 0;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    public int getCurrentAccount() {
        return this.w;
    }

    public ih7 getCurrentPosition() {
        return null;
    }

    public int getCustomDate() {
        return this.j0;
    }

    public ao1 getDelegate() {
        return this.o0;
    }

    @Override
    public float getDeltaBottom() {
        return 0.0f;
    }

    public float getDeltaLeft() {
        return 0.0f;
    }

    public float getDeltaRight() {
        return 0.0f;
    }

    public float getDeltaTop() {
        return 0.0f;
    }

    public ee2 getItemType() {
        return ee2.b;
    }

    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    public int getLayoutWidth() {
        return this.y;
    }

    @Override
    public qh7 getMessageObject() {
        return this.g0;
    }

    public ImageReceiver getPhotoImage() {
        return null;
    }

    public int getPillLeft() {
        return this.x.n;
    }

    public int getPillRight() {
        return this.x.o;
    }

    public ql9 getReactionsLayout() {
        return this.d0;
    }

    public z6c getResourcesProvider() {
        return this.p0;
    }

    @Override
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public int getTextBottom() {
        pqa pqaVar = this.x;
        return pqaVar.f + pqaVar.d;
    }

    public int getTextHeight() {
        return this.x.d;
    }

    public TextPaint getTextLayoutPaint() {
        qh7 qh7Var = this.g0;
        if (qh7Var != null && qh7Var.t2) {
            return (TextPaint) Q("paintChatActionText2");
        }
        return (TextPaint) Q("paintChatActionText");
    }

    public int getTextTopOffset() {
        return 0;
    }

    public int getTextWidth() {
        return this.x.c;
    }

    public int getTextY() {
        return this.x.f;
    }

    public co1 getTransitionParams() {
        return this.A0;
    }

    @Override
    public final boolean h() {
        return false;
    }

    public final void h0(boolean z) {
        if (getMeasuredWidth() != 0) {
            B(getMeasuredWidth(), this.k0);
            invalidate();
        }
        if (!this.a0) {
            if (z) {
                cn.g3(new zn1(this, (byte) 1));
                return;
            } else {
                requestLayout();
                return;
            }
        }
        v();
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        U();
        Runnable runnable = this.x0;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override
    public final boolean j() {
        return false;
    }

    @Override
    public final boolean l() {
        ao1 ao1Var = this.o0;
        if (ao1Var == null) {
            return false;
        }
        if (ao1Var.X0(this, this.V, this.W)) {
            return true;
        }
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        onTouchEvent(obtain);
        obtain.recycle();
        return false;
    }

    @Override
    public void onAttachedToWindow() {
        boolean z;
        ao1 ao1Var;
        super.onAttachedToWindow();
        this.s0 = true;
        if (this.f && (ao1Var = this.o0) != null && !ao1Var.f()) {
            z = true;
        } else {
            z = false;
        }
        pqa pqaVar = this.x;
        pqaVar.k = co.update(0, pqaVar.a, z, pqaVar.k, pqaVar.b);
        v28.e().b(this, v28.r4);
        ql9 ql9Var = this.d0;
        ArrayList arrayList = ql9Var.s;
        ql9Var.D = true;
        for (int i = 0; i < arrayList.size(); i++) {
            ((nl9) arrayList.get(i)).a();
        }
        rhc rhcVar = this.Q;
        if (rhcVar != null) {
            rhcVar.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.s0 = false;
        this.a0 = false;
        pqa pqaVar = this.x;
        co.release(pqaVar.a, pqaVar.k);
        v28.e().n(this, v28.r4);
        this.A0.a = false;
        this.d0.p();
        rhc rhcVar = this.Q;
        if (rhcVar != null) {
            rhcVar.b();
        }
    }

    @Override
    public void onDraw(Canvas canvas) {
        boolean z;
        Canvas canvas2;
        canvas.save();
        canvas.translate(this.M / 2.0f, getPaddingTop());
        D(canvas, false);
        E(canvas);
        pqa pqaVar = this.x;
        StaticLayout staticLayout = pqaVar.b;
        if (staticLayout != null && staticLayout.getPaint() != getTextLayoutPaint()) {
            v();
        }
        ao1 ao1Var = this.o0;
        if (ao1Var != null && !ao1Var.f()) {
            z = false;
        } else {
            z = true;
        }
        ColorFilter textEmojiColorFilter = getTextEmojiColorFilter();
        ArrayList arrayList = pqaVar.h;
        if (pqaVar.b == null) {
            canvas2 = canvas;
        } else {
            canvas.save();
            canvas.translate(pqaVar.g, pqaVar.f);
            canvas.save();
            z7b.d(canvas, arrayList);
            pqaVar.b.draw(canvas);
            if (z) {
                canvas2 = canvas;
                co.drawAnimatedEmojis(canvas2, pqaVar.b, pqaVar.k, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, textEmojiColorFilter);
            } else {
                canvas2 = canvas;
            }
            canvas2.restore();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                z7b z7bVar = (z7b) obj;
                z7bVar.h(pqaVar.b.getPaint().getColor());
                z7bVar.draw(canvas2);
            }
            canvas2.restore();
        }
        J(canvas2, false);
        co1 co1Var = this.A0;
        co1Var.a = true;
        co1Var.d.d0.q();
        canvas2.restore();
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        CharacterStyle[] characterStyleArr;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.e0) {
            accessibilityNodeInfo.setVisibleToUser(true);
        }
        qh7 qh7Var = this.g0;
        if (TextUtils.isEmpty(this.k0) && qh7Var == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = this.v0;
        if (spannableStringBuilder == null) {
            if (!TextUtils.isEmpty(this.k0)) {
                charSequence = this.k0;
            } else {
                charSequence = qh7Var.v;
            }
            spannableStringBuilder = new SpannableStringBuilder(charSequence);
            for (CharacterStyle characterStyle : (CharacterStyle[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ClickableSpan.class)) {
                int spanStart = spannableStringBuilder.getSpanStart(characterStyle);
                int spanEnd = spannableStringBuilder.getSpanEnd(characterStyle);
                spannableStringBuilder.removeSpan(characterStyle);
                spannableStringBuilder.setSpan(new q1(this, characterStyle, (byte) 3), spanStart, spanEnd, 33);
            }
            this.v0 = spannableStringBuilder;
        }
        if (Build.VERSION.SDK_INT < 24) {
            accessibilityNodeInfo.setContentDescription(spannableStringBuilder.toString());
        } else {
            accessibilityNodeInfo.setText(spannableStringBuilder);
        }
        accessibilityNodeInfo.setEnabled(true);
    }

    @Override
    public void onMeasure(int i, int i2) {
        int i3;
        qh7 qh7Var = this.g0;
        pqa pqaVar = this.x;
        if (qh7Var == null && this.k0 == null) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), cn.M(14.0f) + this.O + pqaVar.d);
            return;
        }
        a0();
        int max = Math.max(cn.M(30.0f), View.MeasureSpec.getSize(i));
        if (this.y != max) {
            this.a0 = true;
            this.y = max;
            v();
        }
        if (qh7Var != null) {
            i3 = getCardExtraHeight();
        } else {
            i3 = 0;
        }
        int W = W();
        ql9 ql9Var = this.d0;
        if (W >= 0 && !ql9Var.p) {
            int M = cn.M(8.0f) + ql9Var.m;
            ql9Var.n = M;
            W += M;
        }
        if (this.g0 != null && !ql9Var.p) {
            int M2 = cn.M(8.0f) + ql9Var.m;
            ql9Var.n = M2;
            i3 += M2;
        }
        int i4 = this.O;
        if (W >= 0) {
            setMeasuredDimension(max, i4 + W);
        } else {
            setMeasuredDimension(max, cn.M(14.0f) + i4 + pqaVar.d + i3);
        }
        ql9Var.c = (getMeasuredHeight() - getPaddingTop()) - ql9Var.n;
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        TLRPC.Message message;
        boolean z;
        int i;
        int i2;
        TLRPC.Message message2;
        qh7 qh7Var = this.g0;
        this.V = motionEvent.getX() - (this.M / 2.0f);
        this.W = motionEvent.getY();
        float f = this.V;
        float y = motionEvent.getY() - getPaddingTop();
        pqa pqaVar = this.x;
        boolean z2 = true;
        if (qh7Var == null) {
            if (this.t0 != null) {
                if (motionEvent.getAction() == 0) {
                    if (f >= pqaVar.n && f <= pqaVar.o) {
                        this.s = true;
                        return true;
                    }
                } else if (this.s) {
                    if (motionEvent.getAction() == 1) {
                        this.t0.onClick(this);
                        this.s = false;
                    } else if (motionEvent.getAction() == 3) {
                        this.s = false;
                    }
                }
            }
            return super.onTouchEvent(motionEvent);
        }
        rhc rhcVar = this.Q;
        if ((rhcVar != null && rhcVar.d(motionEvent, false)) || X(motionEvent, false) || this.d0.c(motionEvent) || X(motionEvent, true)) {
            return true;
        }
        if (motionEvent.getAction() == 0) {
            if (this.o0 != null && (message2 = qh7Var.k) != null && qcc.g(message2.action, TLRPC.TL_messageActionSuggestedPostApproval.class, TLRPC.TL_messageActionSuggestedPostRefund.class, TLRPC.TL_messageActionSuggestedPostSuccess.class)) {
                this.r = true;
                q();
                z = true;
            }
            z = false;
        } else {
            if (motionEvent.getAction() != 2) {
                k();
            }
            if (this.s) {
                if (motionEvent.getAction() == 2) {
                    if (f < pqaVar.n || f > pqaVar.o) {
                        this.s = false;
                    }
                } else if (motionEvent.getAction() == 1) {
                    View.OnClickListener onClickListener = this.t0;
                    if (onClickListener != null) {
                        onClickListener.onClick(this);
                    }
                    this.s = false;
                } else if (motionEvent.getAction() == 3) {
                    this.s = false;
                }
            } else if (this.r) {
                int action = motionEvent.getAction();
                t71 t71Var = this.e;
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3) {
                            this.r = false;
                            t71Var.c(false);
                        }
                    } else {
                        this.r = false;
                        z = true;
                    }
                } else {
                    this.r = false;
                    t71Var.c(false);
                    if (this.o0 != null && qh7Var.C != null && (message = qh7Var.k) != null && qcc.g(message.action, TLRPC.TL_messageActionTodoAppendTasks.class, TLRPC.TL_messageActionTodoCompletions.class, TLRPC.TL_messageActionSuggestedPostApproval.class, TLRPC.TL_messageActionSuggestedPostRefund.class, TLRPC.TL_messageActionSuggestedPostSuccess.class)) {
                        this.o0.L(this, this.g0.R1());
                    }
                }
            }
            z = false;
        }
        if (!z && (motionEvent.getAction() == 0 || (this.n != null && motionEvent.getAction() == 1))) {
            StaticLayout staticLayout = pqaVar.b;
            int i3 = -1;
            if (staticLayout != null) {
                if (f >= pqaVar.e) {
                    float f2 = pqaVar.f;
                    if (y >= f2 && f <= i + pqaVar.c && y <= i2 + pqaVar.d) {
                        float f3 = f - pqaVar.g;
                        int lineForVertical = staticLayout.getLineForVertical((int) (y - f2));
                        float lineLeft = pqaVar.b.getLineLeft(lineForVertical);
                        if (f3 >= lineLeft && f3 <= pqaVar.b.getLineWidth(lineForVertical) + lineLeft) {
                            i3 = pqaVar.b.getOffsetForHorizontal(lineForVertical, f3);
                        }
                    }
                }
            }
            if (i3 >= 0) {
                CharSequence charSequence = qh7Var.v;
                if (charSequence instanceof Spannable) {
                    URLSpan[] uRLSpanArr = (URLSpan[]) ((Spannable) charSequence).getSpans(i3, i3, URLSpan.class);
                    if (uRLSpanArr.length == 0) {
                        this.n = null;
                    } else {
                        if (motionEvent.getAction() == 0) {
                            this.n = uRLSpanArr[0];
                        } else {
                            URLSpan uRLSpan = uRLSpanArr[0];
                            URLSpan uRLSpan2 = this.n;
                            if (uRLSpan == uRLSpan2) {
                                Z(uRLSpan2);
                            }
                        }
                        z = z2;
                    }
                    z2 = z;
                    z = z2;
                }
            }
            this.n = null;
        }
        if (!z) {
            return super.onTouchEvent(motionEvent);
        }
        return z;
    }

    public void setAlwaysVisibleToUser(boolean z) {
        this.e0 = z;
    }

    public void setCustomText(CharSequence charSequence) {
        this.k0 = charSequence;
        if (charSequence != null) {
            h0(false);
        }
    }

    public void setDelegate(ao1 ao1Var) {
        this.o0 = ao1Var;
    }

    public void setInvalidateColors(boolean z) {
        if (this.n0 == z) {
            return;
        }
        this.n0 = z;
        invalidate();
    }

    public void setInvalidateListener(Runnable runnable) {
        this.x0 = runnable;
    }

    public void setInvalidateWithParent(View view) {
        this.h = view;
    }

    public void setInvalidatesParent(boolean z) {
        this.w0 = z;
    }

    public void setMessageObject(qh7 qh7Var) {
        c0(qh7Var, false);
    }

    public void setOnActionClickListener(View.OnClickListener onClickListener) {
        this.t0 = onClickListener;
    }

    public void setOverrideBackgroundColor(int i) {
        this.l0 = i;
    }

    public void setOverrideTextMaxWidth(int i) {
        this.u0 = i;
    }

    public void setPaintsOverride(bo1 bo1Var) {
        this.f0 = bo1Var;
    }

    public void setScrimReaction(Integer num) {
        this.d0.z = num;
    }

    public void setShowTopic(boolean z) {
        if (this.P != z) {
            this.P = z;
            V();
            invalidate();
        }
    }

    public void setSpoilersSuppressed(boolean z) {
        pqa pqaVar = this.x;
        pqaVar.j = z;
        ArrayList arrayList = pqaVar.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((z7b) obj).invalidateSelf();
        }
    }

    public final void v() {
        CharSequence charSequence;
        TLRPC.Message message;
        TLRPC.MessageAction messageAction;
        int i;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Chat O0;
        TLRPC.User user;
        String str;
        int i2;
        int i3;
        qh7 qh7Var = this.g0;
        SpannableStringBuilder spannableStringBuilder = "";
        if (qh7Var != null) {
            charSequence = N(qh7Var);
            if (charSequence == null) {
                boolean s3 = qh7Var.s3();
                int i4 = this.w;
                if (s3) {
                    charSequence = qh7Var.k.media.user_id != yuc.h(i4).e() ? lpb.e(new Object[0], 2131750796, true) : lpb.e(new Object[]{cq7.w1(i4).b2(Long.valueOf(qh7.E0(qh7Var.k))).first_name}, 2131750795, true);
                } else {
                    ao1 ao1Var = this.o0;
                    if (ao1Var != null && ao1Var.c() == 0 && qh7.P4(qh7Var)) {
                        TLRPC.TL_forumTopic g = cq7.w1(i4).m4.g(-qh7.E0(qh7Var.k), qh7.i2(i4, qh7Var.k, true, false));
                        int i5 = nx4.a;
                        if (g != null) {
                            TLRPC.MessageAction messageAction2 = qh7Var.k.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionTopicCreate) {
                                charSequence = cn.K2(uo6.M0(2131743450, null), nx4.j(g, null, null), "%s");
                            } else if (messageAction2 instanceof TLRPC.TL_messageActionTopicEdit) {
                                TLRPC.TL_messageActionTopicEdit tL_messageActionTopicEdit = (TLRPC.TL_messageActionTopicEdit) messageAction2;
                                long d1 = qh7Var.d1();
                                boolean D = im3.D(d1);
                                int i6 = qh7Var.K1;
                                if (D) {
                                    user = cq7.w1(i6).b2(Long.valueOf(d1));
                                    O0 = null;
                                } else {
                                    O0 = cq7.w1(i6).O0(Long.valueOf(-d1));
                                    user = null;
                                }
                                if (user != null) {
                                    str = h03.m(0, user.first_name, user.last_name);
                                } else if (O0 != null) {
                                    str = O0.title;
                                } else {
                                    str = null;
                                }
                                int i7 = tL_messageActionTopicEdit.flags;
                                if ((i7 & 8) != 0) {
                                    if (tL_messageActionTopicEdit.hidden) {
                                        i3 = 2131743468;
                                    } else {
                                        i3 = 2131743454;
                                    }
                                    charSequence = cn.K2(uo6.M0(i3, null), str, "%s");
                                } else if ((i7 & 4) != 0) {
                                    if (tL_messageActionTopicEdit.closed) {
                                        i2 = 2131743451;
                                    } else {
                                        i2 = 2131743446;
                                    }
                                    charSequence = cn.K2(cn.K2(uo6.M0(i2, null), nx4.j(g, null, null), "%2$s"), str, "%1$s");
                                } else {
                                    int i8 = i7 & 1;
                                    int i9 = i7 & 2;
                                    if (i8 != 0) {
                                        if (i9 != 0) {
                                            TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                                            tL_forumTopic.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                                            tL_forumTopic.title = tL_messageActionTopicEdit.title;
                                            charSequence = cn.K2(cn.K2(uo6.M0(2131743447, null), nx4.j(tL_forumTopic, null, null), "%2$s"), str, "%1$s");
                                        } else {
                                            charSequence = cn.K2(cn.K2(uo6.M0(2131743448, null), tL_messageActionTopicEdit.title, "%2$s"), str, "%1$s");
                                        }
                                    } else if (i9 != 0) {
                                        TLRPC.TL_forumTopic tL_forumTopic2 = new TLRPC.TL_forumTopic();
                                        tL_forumTopic2.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                                        tL_forumTopic2.title = "";
                                        charSequence = cn.K2(cn.K2(uo6.M0(2131743449, null), nx4.j(tL_forumTopic2, null, null), "%2$s"), str, "%1$s");
                                    }
                                }
                            }
                        }
                        charSequence = null;
                    }
                }
            }
            if (charSequence == null) {
                TLRPC.Message message2 = qh7Var.k;
                if (message2 != null && (messageMedia = message2.media) != null && messageMedia.ttl_seconds != 0) {
                    if (messageMedia.photo != null) {
                        charSequence = uo6.M0(2131753900, null);
                    } else {
                        TLRPC.Document document = messageMedia.document;
                        if (!(document instanceof TLRPC.TL_documentEmpty) && (!(messageMedia instanceof TLRPC.TL_messageMediaDocument) || document != null)) {
                            charSequence = co.cloneSpans(qh7Var.v);
                        } else if (messageMedia.voice) {
                            charSequence = uo6.M0(2131753882, null);
                        } else if (messageMedia.round) {
                            charSequence = uo6.M0(2131753893, null);
                        } else {
                            charSequence = uo6.M0(2131753885, null);
                        }
                    }
                } else {
                    charSequence = co.cloneSpans(qh7Var.v);
                }
            }
        } else {
            charSequence = this.k0;
        }
        qh7 qh7Var2 = this.g0;
        if (qh7Var2 == null || !qh7Var2.k2) {
            spannableStringBuilder = charSequence;
        }
        if (qh7Var2 != null && (message = qh7Var2.k) != null && (messageAction = message.action) != null) {
            if (messageAction instanceof TLRPC.TL_messageActionTodoAppendTasks) {
                i = 2131231950;
            } else if (messageAction instanceof TLRPC.TL_messageActionTodoCompletions) {
                TLRPC.TL_messageActionTodoCompletions tL_messageActionTodoCompletions = (TLRPC.TL_messageActionTodoCompletions) messageAction;
                if (tL_messageActionTodoCompletions.incompleted.size() > tL_messageActionTodoCompletions.completed.size()) {
                    i = 2131231953;
                } else {
                    i = 2131231951;
                }
            } else {
                i = 0;
            }
            if (i != 0) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                spannableStringBuilder2.insert(0, (CharSequence) "i ");
                spannableStringBuilder2.setSpan(new nr2(i, 0), 0, 1, 33);
                spannableStringBuilder = spannableStringBuilder2;
            }
        }
        B(this.y, spannableStringBuilder);
        if (x()) {
            pqa pqaVar = this.x;
            pqaVar.b = null;
            pqaVar.c = 0;
            pqaVar.d = 0;
            pqaVar.f = 0;
            pqaVar.m = true;
            Stack stack = pqaVar.i;
            ArrayList arrayList = pqaVar.h;
            stack.addAll(arrayList);
            arrayList.clear();
            co.release(pqaVar.a, pqaVar.k);
            pqaVar.k = null;
        }
        if (qh7Var != null) {
            u(spannableStringBuilder);
        }
        int M = cn.M(12.0f);
        ql9 ql9Var = this.d0;
        ql9Var.b = M;
        ql9Var.o(this.y - cn.M(24.0f), 1);
    }

    public boolean x() {
        return false;
    }

    public final boolean y(float f, int i) {
        ql9 ql9Var = this.d0;
        if (!ql9Var.H) {
            return false;
        }
        float y = getY() + ql9Var.c;
        if (y <= f || (y + ql9Var.m) - cn.M(16.0f) >= i) {
            return false;
        }
        return true;
    }

    @Override
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        U();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        U();
    }

    public void a0() {
    }

    public void E(Canvas canvas) {
    }

    public void H(Canvas canvas) {
    }

    public int P(int i) {
        return i;
    }

    public void u(CharSequence charSequence) {
    }

    @Override
    public final void b(boolean z, boolean z2) {
    }

    public do1(Context context) {
        this(null, context, false);
    }

    public void F(Canvas canvas, Paint paint, boolean z) {
    }

    public void t(qh7 qh7Var, boolean z, boolean z2) {
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
