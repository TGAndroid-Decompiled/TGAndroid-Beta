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
public class om1 extends hh0 implements uv7, cr5 {
    public final nm1 A0;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public boolean P;
    public ete Q;
    public float R;
    public float S;
    public int T;
    public boolean U;
    public float V;
    public float W;
    public boolean a0;
    public boolean b0;
    public final dha c0;
    public final jd9 d0;
    public final l61 e;
    public boolean e0;
    public final boolean f;
    public mm1 f0;
    public xa7 g0;
    public View h;
    public xa7 h0;
    public boolean i0;
    public int j0;
    public CharSequence k0;
    public int l0;
    public Paint m0;
    public URLSpan n;
    public boolean n0;
    public lm1 o0;
    public final wie p0;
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
    public final eha x;
    public Runnable x0;
    public int y;
    public PorterDuffColorFilter y0;
    public int z0;

    public om1(wie wieVar, Context context, boolean z) {
        super(context);
        this.e = new l61(this);
        this.w = b6f.w0;
        this.x = new eha(this);
        this.P = true;
        dha dhaVar = new dha(null);
        this.c0 = dhaVar;
        this.d0 = new jd9(this, dhaVar);
        this.l0 = -1;
        this.n0 = false;
        this.r0 = new Paint(1);
        this.A0 = new nm1(this);
        this.f = z;
        this.p0 = wieVar;
        dhaVar.b = wieVar;
    }

    private ColorFilter getTextEmojiColorFilter() {
        StaticLayout staticLayout = this.x.b;
        if (staticLayout != null) {
            return N(staticLayout.getPaint().getColor());
        }
        return null;
    }

    public static om1 z(Context context, ub2 ub2Var, boolean z, wie wieVar) {
        switch (ub2Var.ordinal()) {
            case 13:
                return new y92(wieVar, context, z);
            case 14:
                return new y92(wieVar, context, z);
            case 15:
                return new y92(wieVar, context, z);
            case 16:
                return new z92(wieVar, context, z);
            case 17:
                ?? z92Var = new z92(wieVar, context, z);
                z92Var.I0 = -1;
                return z92Var;
            case 18:
                return new z92(wieVar, context, z);
            case 19:
                return new re2(wieVar, context, z);
            case 20:
                return new se2(wieVar, context, z);
            default:
                return new om1(wieVar, context, z);
        }
    }

    public final void B(int r18, java.lang.CharSequence r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.om1.B(int, java.lang.CharSequence):void");
    }

    public StaticLayout C(int i, TextPaint textPaint, CharSequence charSequence) {
        return new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
    }

    public final void D(Canvas canvas, boolean z) {
        float f;
        Paint Q;
        Paint paint;
        RectF O;
        if (this.f) {
            if (!V() || z) {
                if (!V() && z) {
                    return;
                }
            } else {
                return;
            }
        }
        eha ehaVar = this.x;
        if (ehaVar.a(getWidth(), getMeasuredWidth() / 2) && (O = O(nm.M(4.0f))) != null) {
            ehaVar.c(O, nm.M(15.0f));
        }
        if (!this.U) {
            this.T = ((ViewGroup) getParent()).getMeasuredHeight();
        }
        f0(0.0f, 0.0f);
        boolean z2 = this instanceof is1;
        wie wieVar = this.p0;
        float f2 = 1.0f;
        if (z2 && !aje.h1(wieVar)) {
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
            int u0 = aje.u0(i, wieVar);
            Paint paint2 = this.m0;
            if (paint2 == null) {
                paint2 = new Paint(1);
                this.m0 = paint2;
            }
            paint2.setColor(u0);
            this.m0.setAlpha(rh4.f(f2, Color.alpha(u0)));
            Q = this.m0;
        } else {
            Q = Q(f2, 1);
        }
        xa7 xa7Var = this.g0;
        if (xa7Var == null || !xa7Var.k2) {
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
            ehaVar.b(canvas, Q, paint);
            paint3.setAlpha(alpha);
        }
        F(canvas, Q, z);
    }

    public void K(Canvas canvas) {
        canvas.save();
        canvas.translate(this.M / 2.0f, getPaddingTop());
        ColorFilter textEmojiColorFilter = getTextEmojiColorFilter();
        eha ehaVar = this.x;
        ehaVar.getClass();
        canvas.save();
        canvas.translate(ehaVar.g, ehaVar.f);
        nn.drawAnimatedEmojis(canvas, ehaVar.b, ehaVar.k, 0.0f, ehaVar.h, 0.0f, 0.0f, 0.0f, 1.0f, textEmojiColorFilter);
        canvas.restore();
        I(canvas);
        canvas.restore();
        if (this.Q != null) {
            float f = this.S;
            float f2 = this.R;
            this.c0.c(getMeasuredWidth(), this.T, f, f2);
            this.Q.c(canvas, getWidth(), this.M, 0.0f, 1.0f, getAlpha(), this.P);
        }
    }

    public final void L(Canvas canvas, boolean z) {
        if (this.f) {
            if (!V() || z) {
                if (!V() && z) {
                    return;
                }
            } else {
                return;
            }
        }
        M(canvas, z, false, null);
    }

    public final void M(Canvas canvas, boolean z, boolean z2, Integer num) {
        float f;
        Canvas canvas2;
        float f2 = 1.0f;
        if (z) {
            f = getAlpha();
        } else {
            f = 1.0f;
        }
        if (f > 0.0f) {
            f0(0.0f, 0.0f);
            xa7 xa7Var = this.g0;
            if (xa7Var != null && xa7Var.d6()) {
                jd9 jd9Var = this.d0;
                jd9Var.getClass();
                jd9Var.a = 1.0f;
                int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i < 0) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                nm1 nm1Var = this.A0;
                if (nm1Var.b) {
                    f2 = nm1Var.c;
                }
                if (z2) {
                    jd9Var.e(canvas2, f2);
                } else {
                    jd9Var.d(canvas2, f2, num);
                }
                if (i < 0) {
                    canvas2.restore();
                }
            }
        }
    }

    public final ColorFilter N(int i) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (i == this.z0 && (porterDuffColorFilter = this.y0) != null) {
            return porterDuffColorFilter;
        }
        this.z0 = i;
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        this.y0 = porterDuffColorFilter2;
        return porterDuffColorFilter2;
    }

    public RectF O(int i) {
        return null;
    }

    public CharSequence P(xa7 xa7Var) {
        return null;
    }

    public final Paint Q(float f, int i) {
        Paint paint;
        float f2;
        float f3;
        mm1 mm1Var = this.f0;
        if (mm1Var != null) {
            bl2 bl2Var = (bl2) mm1Var;
            if (i == 1) {
                q58 q58Var = ((da7) bl2Var.d).h;
                q58Var.A0 = true;
                xn0 xn0Var = (xn0) bl2Var.c;
                boolean z = q58Var.G0;
                if (xn0Var.r != z) {
                    xn0Var.r = z;
                    if (xn0Var.i == 10) {
                        ColorMatrix colorMatrix = new ColorMatrix();
                        colorMatrix.setSaturation(1.6f);
                        if (xn0Var.r) {
                            f2 = 0.97f;
                        } else {
                            f2 = 0.92f;
                        }
                        nm.p2(colorMatrix, f2);
                        if (xn0Var.r) {
                            f3 = 0.12f;
                        } else {
                            f3 = -0.06f;
                        }
                        nm.h(colorMatrix, f3);
                        xn0Var.h.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                        xn0Var.g.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    }
                }
                paint = xn0Var.c(f);
            } else {
                paint = null;
            }
            if (paint != null) {
                return paint;
            }
        }
        return this.c0.b(f, i);
    }

    public final Paint S(String str) {
        TextPaint textPaint;
        mm1 mm1Var = this.f0;
        Paint paint = null;
        if (mm1Var != null) {
            bl2 bl2Var = (bl2) mm1Var;
            if (!"paintChatActionText".equals(str) && !"paintChatActionText2".equals(str)) {
                textPaint = null;
            } else {
                textPaint = (TextPaint) bl2Var.b;
            }
            if (textPaint != null) {
                return textPaint;
            }
        }
        wie wieVar = this.p0;
        if (wieVar != null) {
            paint = wieVar.c(str);
        }
        if (paint != null) {
            return paint;
        }
        return aje.W0(str);
    }

    public boolean U() {
        return false;
    }

    public final boolean V() {
        if (this.l0 < 0) {
            wie wieVar = this.p0;
            if (wieVar != null) {
                if (wieVar.g()) {
                    return true;
                }
                return false;
            } else if (aje.X.e()) {
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public final void W() {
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

    public final void X() {
        lm1 lm1Var = this.o0;
        if (lm1Var != null && lm1Var.j()) {
            super.invalidate();
        } else if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public int Y() {
        return -1;
    }

    public boolean Z(MotionEvent motionEvent, boolean z) {
        return false;
    }

    @Override
    public final boolean a() {
        return false;
    }

    public final void b0(CharacterStyle characterStyle) {
        if (this.o0 != null && (characterStyle instanceof URLSpan)) {
            String url = ((URLSpan) characterStyle).getURL();
            if (url.startsWith("task")) {
                this.o0.o(this, this.g0.S1(), Integer.parseInt(url.substring(5)));
                return;
            }
            if (url.startsWith("topic")) {
                URLSpan uRLSpan = this.n;
                if (uRLSpan instanceof h3f) {
                    TLObject tLObject = ((h3f) uRLSpan).c;
                    if (tLObject instanceof TLRPC.TL_forumTopic) {
                        kt4.m(this.o0.B(), -this.o0.a(), (TLRPC.TL_forumTopic) tLObject, 0);
                        return;
                    }
                    return;
                }
            }
            if (url.startsWith("invite")) {
                URLSpan uRLSpan2 = this.n;
                if (uRLSpan2 instanceof h3f) {
                    TLObject tLObject2 = ((h3f) uRLSpan2).c;
                    if (tLObject2 instanceof xzb) {
                        this.o0.W((xzb) tLObject2);
                        return;
                    }
                    return;
                }
            }
            if (url.startsWith("game")) {
                this.o0.M(this, this.g0.S1());
            } else if (url.startsWith("http")) {
                e21.u(getContext(), url);
            } else {
                this.o0.V(Long.parseLong(url));
            }
        }
    }

    @Override
    public final void c(TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        lm1 lm1Var = this.o0;
        if (lm1Var != null) {
            lm1Var.D(this, reactionCount, z, f, f2);
        }
    }

    public final void d0(int i, boolean z, boolean z2) {
        String u;
        int i2 = this.j0;
        if (i2 != i && i2 / 3600 != i / 3600) {
            if (z) {
                if (i == 2147483646) {
                    u = ki6.M0(2131748131, "MessageScheduledUntilOnline");
                } else {
                    u = ki6.a0("MessageScheduledOn", null, 2131748167, ki6.u(i, false));
                }
            } else {
                u = ki6.u(i, false);
            }
            this.j0 = i;
            CharSequence charSequence = this.k0;
            if (charSequence == null || !TextUtils.equals(u, charSequence)) {
                this.k0 = u;
                this.v0 = null;
                j0(z2);
            }
        }
    }

    @Override
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.o1) {
            setSpoilersSuppressed(false);
        } else if (i == yv7.r4) {
            invalidate();
        } else if (i == yv7.n1) {
            setSpoilersSuppressed(true);
        }
    }

    public void e0(xa7 xa7Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        qfc qfcVar;
        om1 om1Var;
        StaticLayout staticLayout;
        if (xa7Var != null) {
            if (this.g0 == xa7Var && (((staticLayout = this.x.b) == null || TextUtils.equals(staticLayout.getText(), xa7Var.v)) && ((this.b0 || xa7Var.C == null) && !z && !xa7Var.M1))) {
                return;
            }
            boolean z5 = y21.a;
            this.v0 = null;
            xa7 xa7Var2 = this.g0;
            boolean z6 = true;
            if (xa7Var2 != null && xa7Var2.m1 == xa7Var.m1) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                xa7Var.o1 = xa7Var2.o1;
            }
            this.g0 = xa7Var;
            xa7Var.M1 = false;
            if (xa7Var.C != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.b0 = z3;
            this.y = 0;
            if (z2 || xa7Var.H) {
                xa7Var.H = false;
                TLRPC.Message message = xa7Var.k;
                if (message != null && (qfcVar = message.reactions) != null && qfcVar.reactions_as_tags) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean d6 = xa7Var.d6();
                wie wieVar = this.p0;
                jd9 jd9Var = this.d0;
                if (d6) {
                    jd9Var.r(xa7Var, z4, wieVar);
                } else {
                    jd9Var.r(null, false, wieVar);
                }
            }
            if (xa7Var.J0 != -1) {
                cxh.b(this, 0.02f, 1.2f);
                this.u0 = Math.max(nm.M(250.0f), ym5.a(xa7Var.v, (TextPaint) S("paintChatActionText")));
                t09 X0 = jh1.X0(xa7Var.v);
                if (X0 != null) {
                    X0.g = this;
                }
            } else {
                setStateListAnimator(null);
                this.u0 = 0;
            }
            ub2 ub2Var = xa7Var.U;
            ub2 ub2Var2 = ub2.b;
            if (ub2Var == ub2Var2) {
                ub2Var2 = ub2.a(xa7Var);
            }
            if (ub2Var2 != getItemType()) {
                z6 = false;
            }
            this.i0 = z6;
            if (z6) {
                this.h0 = null;
            } else if (this.h0 != xa7Var && this.o0 != null) {
                this.h0 = xa7Var;
                post(new nj1(this, xa7Var, (byte) 4));
            }
            u(xa7Var, this.i0, z2);
            if (this.N && this.H && this.L && (this.I || this.J || this.K)) {
                this.O = nm.M(33.0f);
                ete eteVar = this.Q;
                if (eteVar == null) {
                    om1Var = this;
                    ete eteVar2 = new ete(this.w, om1Var, this.p0, this.c0, true);
                    om1Var.Q = eteVar2;
                    eteVar2.t = new km1(om1Var, (byte) 0);
                    eteVar = eteVar2;
                } else {
                    om1Var = this;
                }
                if (!eteVar.e(om1Var.g0)) {
                    om1Var.Q.b();
                    om1Var.Q = null;
                    om1Var.O = 0;
                } else if (om1Var.s0) {
                    om1Var.Q.a();
                }
            } else {
                om1Var = this;
                ete eteVar3 = om1Var.Q;
                if (eteVar3 != null) {
                    eteVar3.b();
                    om1Var.Q = null;
                }
                om1Var.O = 0;
            }
            int paddingTop = om1Var.getPaddingTop();
            int i = om1Var.O;
            if (paddingTop != i) {
                om1Var.setPadding(0, i, 0, 0);
            }
            kt4.b(xa7Var);
            om1Var.requestLayout();
        }
    }

    @Override
    public final boolean f() {
        return false;
    }

    public final void f0(float f, float f2) {
        float f3 = this.S;
        this.c0.c(getMeasuredWidth(), this.T, (this.M / 2.0f) + f3 + f, this.R + getPaddingTop() + f2);
    }

    public final void g0(float f, float f2, float f3, int i) {
        this.U = true;
        this.T = i;
        this.R = f;
        this.S = f2;
        this.q0 = f3;
        this.r0.setColor(ro2.p(-16777216, (int) (f3 * 255.0f)));
        invalidate();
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

    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    public int getCurrentAccount() {
        return this.w;
    }

    public oa7 getCurrentPosition() {
        return null;
    }

    public int getCustomDate() {
        return this.j0;
    }

    public lm1 getDelegate() {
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

    public ub2 getItemType() {
        return ub2.b;
    }

    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    public int getLayoutWidth() {
        return this.y;
    }

    @Override
    public xa7 getMessageObject() {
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

    public jd9 getReactionsLayout() {
        return this.d0;
    }

    public wie getResourcesProvider() {
        return this.p0;
    }

    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public int getTextBottom() {
        eha ehaVar = this.x;
        return ehaVar.f + ehaVar.d;
    }

    public int getTextHeight() {
        return this.x.d;
    }

    public TextPaint getTextLayoutPaint() {
        xa7 xa7Var = this.g0;
        if (xa7Var != null && xa7Var.t2) {
            return (TextPaint) S("paintChatActionText2");
        }
        return (TextPaint) S("paintChatActionText");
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

    public nm1 getTransitionParams() {
        return this.A0;
    }

    public final void h0(float f, int i) {
        this.U = true;
        this.T = i;
        this.R = f;
        this.S = 0.0f;
    }

    public boolean i0() {
        return false;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        W();
        Runnable runnable = this.x0;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void j0(boolean z) {
        if (getMeasuredWidth() != 0) {
            B(getMeasuredWidth(), this.k0);
            invalidate();
        }
        if (!this.a0) {
            if (z) {
                nm.h3(new km1(this, (byte) 1));
                return;
            } else {
                requestLayout();
                return;
            }
        }
        w();
    }

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean l() {
        return false;
    }

    @Override
    public final boolean o() {
        lm1 lm1Var = this.o0;
        if (lm1Var == null) {
            return false;
        }
        if (lm1Var.K0(this, this.V, this.W)) {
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
        lm1 lm1Var;
        super.onAttachedToWindow();
        this.s0 = true;
        if (this.f && (lm1Var = this.o0) != null && !lm1Var.j()) {
            z = true;
        } else {
            z = false;
        }
        eha ehaVar = this.x;
        ehaVar.k = nn.update(0, ehaVar.a, z, ehaVar.k, ehaVar.b);
        yv7.e().b(this, yv7.r4);
        jd9 jd9Var = this.d0;
        ArrayList arrayList = jd9Var.s;
        jd9Var.D = true;
        for (int i = 0; i < arrayList.size(); i++) {
            ((gd9) arrayList.get(i)).a();
        }
        ete eteVar = this.Q;
        if (eteVar != null) {
            eteVar.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.s0 = false;
        this.a0 = false;
        eha ehaVar = this.x;
        nn.release(ehaVar.a, ehaVar.k);
        yv7.e().n(this, yv7.r4);
        this.A0.a = false;
        this.d0.p();
        ete eteVar = this.Q;
        if (eteVar != null) {
            eteVar.b();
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
        eha ehaVar = this.x;
        StaticLayout staticLayout = ehaVar.b;
        if (staticLayout != null && staticLayout.getPaint() != getTextLayoutPaint()) {
            w();
        }
        lm1 lm1Var = this.o0;
        if (lm1Var != null && !lm1Var.j()) {
            z = false;
        } else {
            z = true;
        }
        ColorFilter textEmojiColorFilter = getTextEmojiColorFilter();
        ArrayList arrayList = ehaVar.h;
        if (ehaVar.b == null) {
            canvas2 = canvas;
        } else {
            canvas.save();
            canvas.translate(ehaVar.g, ehaVar.f);
            canvas.save();
            pxa.d(canvas, arrayList);
            ehaVar.b.draw(canvas);
            if (z) {
                canvas2 = canvas;
                nn.drawAnimatedEmojis(canvas2, ehaVar.b, ehaVar.k, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, textEmojiColorFilter);
            } else {
                canvas2 = canvas;
            }
            canvas2.restore();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                pxa pxaVar = (pxa) obj;
                pxaVar.h(ehaVar.b.getPaint().getColor());
                pxaVar.draw(canvas2);
            }
            canvas2.restore();
        }
        L(canvas2, false);
        nm1 nm1Var = this.A0;
        nm1Var.a = true;
        nm1Var.d.d0.q();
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
        xa7 xa7Var = this.g0;
        if (TextUtils.isEmpty(this.k0) && xa7Var == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = this.v0;
        if (spannableStringBuilder == null) {
            if (!TextUtils.isEmpty(this.k0)) {
                charSequence = this.k0;
            } else {
                charSequence = xa7Var.v;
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
        xa7 xa7Var = this.g0;
        eha ehaVar = this.x;
        if (xa7Var == null && this.k0 == null) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), nm.M(14.0f) + this.O + ehaVar.d);
            return;
        }
        c0();
        int max = Math.max(nm.M(30.0f), View.MeasureSpec.getSize(i));
        if (this.y != max) {
            this.a0 = true;
            this.y = max;
            w();
        }
        if (xa7Var != null) {
            i3 = getCardExtraHeight();
        } else {
            i3 = 0;
        }
        int Y = Y();
        jd9 jd9Var = this.d0;
        if (Y >= 0 && !jd9Var.p) {
            int M = nm.M(8.0f) + jd9Var.m;
            jd9Var.n = M;
            Y += M;
        }
        if (this.g0 != null && !jd9Var.p) {
            int M2 = nm.M(8.0f) + jd9Var.m;
            jd9Var.n = M2;
            i3 += M2;
        }
        int i4 = this.O;
        if (Y >= 0) {
            setMeasuredDimension(max, i4 + Y);
        } else {
            setMeasuredDimension(max, nm.M(14.0f) + i4 + ehaVar.d + i3);
        }
        jd9Var.c = (getMeasuredHeight() - getPaddingTop()) - jd9Var.n;
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        TLRPC.Message message;
        boolean z;
        int i;
        int i2;
        TLRPC.Message message2;
        xa7 xa7Var = this.g0;
        this.V = motionEvent.getX() - (this.M / 2.0f);
        this.W = motionEvent.getY();
        float f = this.V;
        float y = motionEvent.getY() - getPaddingTop();
        eha ehaVar = this.x;
        boolean z2 = true;
        if (xa7Var == null) {
            if (this.t0 != null) {
                if (motionEvent.getAction() == 0) {
                    if (f >= ehaVar.n && f <= ehaVar.o) {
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
        ete eteVar = this.Q;
        if ((eteVar != null && eteVar.d(motionEvent, false)) || Z(motionEvent, false) || this.d0.c(motionEvent) || Z(motionEvent, true)) {
            return true;
        }
        if (motionEvent.getAction() == 0) {
            if (this.o0 != null && (message2 = xa7Var.k) != null && goe.g(message2.action, tec.class, uec.class, vec.class)) {
                this.r = true;
                t();
                z = true;
            }
            z = false;
        } else {
            if (motionEvent.getAction() != 2) {
                m();
            }
            if (this.s) {
                if (motionEvent.getAction() == 2) {
                    if (f < ehaVar.n || f > ehaVar.o) {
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
                l61 l61Var = this.e;
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3) {
                            this.r = false;
                            l61Var.c(false);
                        }
                    } else {
                        this.r = false;
                        z = true;
                    }
                } else {
                    this.r = false;
                    l61Var.c(false);
                    if (this.o0 != null && xa7Var.C != null && (message = xa7Var.k) != null && goe.g(message.action, wec.class, xec.class, tec.class, uec.class, vec.class)) {
                        this.o0.M(this, this.g0.S1());
                    }
                }
            }
            z = false;
        }
        if (!z && (motionEvent.getAction() == 0 || (this.n != null && motionEvent.getAction() == 1))) {
            StaticLayout staticLayout = ehaVar.b;
            int i3 = -1;
            if (staticLayout != null) {
                if (f >= ehaVar.e) {
                    float f2 = ehaVar.f;
                    if (y >= f2 && f <= i + ehaVar.c && y <= i2 + ehaVar.d) {
                        float f3 = f - ehaVar.g;
                        int lineForVertical = staticLayout.getLineForVertical((int) (y - f2));
                        float lineLeft = ehaVar.b.getLineLeft(lineForVertical);
                        if (f3 >= lineLeft && f3 <= ehaVar.b.getLineWidth(lineForVertical) + lineLeft) {
                            i3 = ehaVar.b.getOffsetForHorizontal(lineForVertical, f3);
                        }
                    }
                }
            }
            if (i3 >= 0) {
                CharSequence charSequence = xa7Var.v;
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
                                b0(uRLSpan2);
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
            j0(false);
        }
    }

    public void setDelegate(lm1 lm1Var) {
        this.o0 = lm1Var;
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

    public void setMessageObject(xa7 xa7Var) {
        e0(xa7Var, false);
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

    public void setPaintsOverride(mm1 mm1Var) {
        this.f0 = mm1Var;
    }

    public void setScrimReaction(Integer num) {
        this.d0.z = num;
    }

    public void setShowTopic(boolean z) {
        if (this.P != z) {
            this.P = z;
            X();
            invalidate();
        }
    }

    public void setSpoilersSuppressed(boolean z) {
        eha ehaVar = this.x;
        ehaVar.j = z;
        ArrayList arrayList = ehaVar.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((pxa) obj).invalidateSelf();
        }
    }

    public final void w() {
        CharSequence charSequence;
        TLRPC.Message message;
        ibc ibcVar;
        int i;
        TLRPC.MessageMedia messageMedia;
        tub O0;
        qzc qzcVar;
        String str;
        int i2;
        int i3;
        xa7 xa7Var = this.g0;
        SpannableStringBuilder spannableStringBuilder = "";
        if (xa7Var != null) {
            charSequence = P(xa7Var);
            if (charSequence == null) {
                boolean t3 = xa7Var.t3();
                int i4 = this.w;
                if (t3) {
                    charSequence = xa7Var.k.media.user_id != b6f.h(i4).e() ? teb.e(new Object[0], 2131750796, true) : teb.e(new Object[]{gj7.w1(i4).b2(Long.valueOf(xa7.E0(xa7Var.k))).first_name}, 2131750795, true);
                } else {
                    lm1 lm1Var = this.o0;
                    if (lm1Var != null && lm1Var.b() == 0 && xa7.Q4(xa7Var)) {
                        TLRPC.TL_forumTopic g = gj7.w1(i4).m4.g(-xa7.E0(xa7Var.k), xa7.j2(i4, xa7Var.k, true, false));
                        int i5 = kt4.a;
                        if (g != null) {
                            ibc ibcVar2 = xa7Var.k.action;
                            if (ibcVar2 instanceof yec) {
                                charSequence = nm.L2(ki6.M0(2131743450, null), kt4.j(g, null, null), "%s");
                            } else if (ibcVar2 instanceof zec) {
                                zec zecVar = (zec) ibcVar2;
                                long d1 = xa7Var.d1();
                                boolean D = fj3.D(d1);
                                int i6 = xa7Var.K1;
                                if (D) {
                                    qzcVar = gj7.w1(i6).b2(Long.valueOf(d1));
                                    O0 = null;
                                } else {
                                    O0 = gj7.w1(i6).O0(Long.valueOf(-d1));
                                    qzcVar = null;
                                }
                                if (qzcVar != null) {
                                    str = hx2.m(0, qzcVar.first_name, qzcVar.last_name);
                                } else if (O0 != null) {
                                    str = O0.title;
                                } else {
                                    str = null;
                                }
                                int i7 = zecVar.flags;
                                if ((i7 & 8) != 0) {
                                    if (zecVar.hidden) {
                                        i3 = 2131743468;
                                    } else {
                                        i3 = 2131743454;
                                    }
                                    charSequence = nm.L2(ki6.M0(i3, null), str, "%s");
                                } else if ((i7 & 4) != 0) {
                                    if (zecVar.closed) {
                                        i2 = 2131743451;
                                    } else {
                                        i2 = 2131743446;
                                    }
                                    charSequence = nm.L2(nm.L2(ki6.M0(i2, null), kt4.j(g, null, null), "%2$s"), str, "%1$s");
                                } else {
                                    int i8 = i7 & 1;
                                    int i9 = i7 & 2;
                                    if (i8 != 0) {
                                        if (i9 != 0) {
                                            TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                                            tL_forumTopic.icon_emoji_id = zecVar.icon_emoji_id;
                                            tL_forumTopic.title = zecVar.title;
                                            charSequence = nm.L2(nm.L2(ki6.M0(2131743447, null), kt4.j(tL_forumTopic, null, null), "%2$s"), str, "%1$s");
                                        } else {
                                            charSequence = nm.L2(nm.L2(ki6.M0(2131743448, null), zecVar.title, "%2$s"), str, "%1$s");
                                        }
                                    } else if (i9 != 0) {
                                        TLRPC.TL_forumTopic tL_forumTopic2 = new TLRPC.TL_forumTopic();
                                        tL_forumTopic2.icon_emoji_id = zecVar.icon_emoji_id;
                                        tL_forumTopic2.title = "";
                                        charSequence = nm.L2(nm.L2(ki6.M0(2131743449, null), kt4.j(tL_forumTopic2, null, null), "%2$s"), str, "%1$s");
                                    }
                                }
                            }
                        }
                        charSequence = null;
                    }
                }
            }
            if (charSequence == null) {
                TLRPC.Message message2 = xa7Var.k;
                if (message2 != null && (messageMedia = message2.media) != null && messageMedia.ttl_seconds != 0) {
                    if (messageMedia.photo != null) {
                        charSequence = ki6.M0(2131753900, null);
                    } else {
                        TLRPC.Document document = messageMedia.document;
                        if (!(document instanceof TLRPC.TL_documentEmpty) && (!(messageMedia instanceof TLRPC.TL_messageMediaDocument) || document != null)) {
                            charSequence = nn.cloneSpans(xa7Var.v);
                        } else if (messageMedia.voice) {
                            charSequence = ki6.M0(2131753882, null);
                        } else if (messageMedia.round) {
                            charSequence = ki6.M0(2131753893, null);
                        } else {
                            charSequence = ki6.M0(2131753885, null);
                        }
                    }
                } else {
                    charSequence = nn.cloneSpans(xa7Var.v);
                }
            }
        } else {
            charSequence = this.k0;
        }
        xa7 xa7Var2 = this.g0;
        if (xa7Var2 == null || !xa7Var2.k2) {
            spannableStringBuilder = charSequence;
        }
        if (xa7Var2 != null && (message = xa7Var2.k) != null && (ibcVar = message.action) != null) {
            if (ibcVar instanceof wec) {
                i = 2131231950;
            } else if (ibcVar instanceof xec) {
                xec xecVar = (xec) ibcVar;
                if (xecVar.incompleted.size() > xecVar.completed.size()) {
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
                spannableStringBuilder2.setSpan(new so2(i, 0), 0, 1, 33);
                spannableStringBuilder = spannableStringBuilder2;
            }
        }
        B(this.y, spannableStringBuilder);
        if (x()) {
            eha ehaVar = this.x;
            ehaVar.b = null;
            ehaVar.c = 0;
            ehaVar.d = 0;
            ehaVar.f = 0;
            ehaVar.m = true;
            Stack stack = ehaVar.i;
            ArrayList arrayList = ehaVar.h;
            stack.addAll(arrayList);
            arrayList.clear();
            nn.release(ehaVar.a, ehaVar.k);
            ehaVar.k = null;
        }
        if (xa7Var != null) {
            v(spannableStringBuilder);
        }
        int M = nm.M(12.0f);
        jd9 jd9Var = this.d0;
        jd9Var.b = M;
        jd9Var.o(this.y - nm.M(24.0f), 1);
    }

    public boolean x() {
        return false;
    }

    public final boolean y(float f, int i) {
        jd9 jd9Var = this.d0;
        if (!jd9Var.H) {
            return false;
        }
        float y = getY() + jd9Var.c;
        if (y <= f || (y + jd9Var.m) - nm.M(16.0f) >= i) {
            return false;
        }
        return true;
    }

    @Override
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        W();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        W();
    }

    public void c0() {
    }

    public void E(Canvas canvas) {
    }

    public void I(Canvas canvas) {
    }

    public int R(int i) {
        return i;
    }

    public void v(CharSequence charSequence) {
    }

    @Override
    public final void b(boolean z, boolean z2) {
    }

    public om1(Context context) {
        this(null, context, false);
    }

    public void F(Canvas canvas, Paint paint, boolean z) {
    }

    public void u(xa7 xa7Var, boolean z, boolean z2) {
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
