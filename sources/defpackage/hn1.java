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
public class hn1 extends ch0 implements r18, tv5 {
    public final gn1 A0;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public boolean P;
    public vgc Q;
    public float R;
    public float S;
    public int T;
    public boolean U;
    public float V;
    public float W;
    public boolean a0;
    public boolean b0;
    public final xpa c0;
    public final wk9 d0;
    public final v61 e;
    public boolean e0;
    public final boolean f;
    public fn1 f0;
    public ug7 g0;
    public View h;
    public ug7 h0;
    public boolean i0;
    public int j0;
    public CharSequence k0;
    public int l0;
    public Paint m0;
    public URLSpan n;
    public boolean n0;
    public en1 o0;
    public final f6c p0;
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
    public final ypa x;
    public Runnable x0;
    public int y;
    public PorterDuffColorFilter y0;
    public int z0;

    public hn1(f6c f6cVar, Context context, boolean z) {
        super(context);
        this.e = new v61(this);
        this.w = ztc.w0;
        this.x = new ypa(this);
        this.P = true;
        xpa xpaVar = new xpa(null);
        this.c0 = xpaVar;
        this.d0 = new wk9(this, xpaVar);
        this.l0 = -1;
        this.n0 = false;
        this.r0 = new Paint(1);
        this.A0 = new gn1(this);
        this.f = z;
        this.p0 = f6cVar;
        xpaVar.b = f6cVar;
    }

    public static hn1 A(Context context, ed2 ed2Var, boolean z, f6c f6cVar) {
        switch (ed2Var.ordinal()) {
            case 13:
                return new hb2(f6cVar, context, z);
            case 14:
                return new hb2(f6cVar, context, z);
            case 15:
                return new hb2(f6cVar, context, z);
            case 16:
                return new ib2(f6cVar, context, z);
            case 17:
                ?? ib2Var = new ib2(f6cVar, context, z);
                ib2Var.I0 = -1;
                return ib2Var;
            case 18:
                return new ib2(f6cVar, context, z);
            case 19:
                return new fg2(f6cVar, context, z);
            case 20:
                return new gg2(f6cVar, context, z);
            default:
                return new hn1(f6cVar, context, z);
        }
    }

    private ColorFilter getTextEmojiColorFilter() {
        StaticLayout staticLayout = this.x.b;
        if (staticLayout != null) {
            return N(staticLayout.getPaint().getColor());
        }
        return null;
    }

    public final void B(int r18, java.lang.CharSequence r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hn1.B(int, java.lang.CharSequence):void");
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
        ypa ypaVar = this.x;
        if (ypaVar.a(getWidth(), getMeasuredWidth() / 2) && (O = O(cm.M(4.0f))) != null) {
            ypaVar.c(O, cm.M(15.0f));
        }
        if (!this.U) {
            this.T = ((ViewGroup) getParent()).getMeasuredHeight();
        }
        e0(0.0f, 0.0f);
        boolean z2 = this instanceof ft1;
        f6c f6cVar = this.p0;
        float f2 = 1.0f;
        if (z2 && !j6c.g1(f6cVar)) {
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
            int u0 = j6c.u0(i, f6cVar);
            Paint paint2 = this.m0;
            if (paint2 == null) {
                paint2 = new Paint(1);
                this.m0 = paint2;
            }
            paint2.setColor(u0);
            this.m0.setAlpha(nk4.f(f2, Color.alpha(u0)));
            Q = this.m0;
        } else {
            Q = Q(f2, 1);
        }
        ug7 ug7Var = this.g0;
        if (ug7Var == null || !ug7Var.j2) {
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
            ypaVar.b(canvas, Q, paint);
            paint3.setAlpha(alpha);
        }
        H(canvas, Q, z);
    }

    public void J(Canvas canvas) {
        canvas.save();
        canvas.translate(this.M / 2.0f, getPaddingTop());
        ColorFilter textEmojiColorFilter = getTextEmojiColorFilter();
        ypa ypaVar = this.x;
        ypaVar.getClass();
        canvas.save();
        canvas.translate(ypaVar.g, ypaVar.f);
        cn.drawAnimatedEmojis(canvas, ypaVar.b, ypaVar.k, 0.0f, ypaVar.h, 0.0f, 0.0f, 0.0f, 1.0f, textEmojiColorFilter);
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

    public final void K(Canvas canvas, boolean z) {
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
            e0(0.0f, 0.0f);
            ug7 ug7Var = this.g0;
            if (ug7Var != null && ug7Var.V5()) {
                wk9 wk9Var = this.d0;
                wk9Var.getClass();
                wk9Var.a = 1.0f;
                int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i < 0) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                gn1 gn1Var = this.A0;
                if (gn1Var.b) {
                    f2 = gn1Var.c;
                }
                if (z2) {
                    wk9Var.e(canvas2, f2);
                } else {
                    wk9Var.d(canvas2, f2, num);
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

    public CharSequence P(ug7 ug7Var) {
        return null;
    }

    public final Paint Q(float f, int i) {
        Paint paint;
        float f2;
        float f3;
        fn1 fn1Var = this.f0;
        if (fn1Var != null) {
            re3 re3Var = (re3) fn1Var;
            if (i == 1) {
                zb8 zb8Var = ((zf7) re3Var.d).h;
                zb8Var.A0 = true;
                xn0 xn0Var = (xn0) re3Var.c;
                boolean z = zb8Var.G0;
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
                        cm.o2(colorMatrix, f2);
                        if (xn0Var.r) {
                            f3 = 0.12f;
                        } else {
                            f3 = -0.06f;
                        }
                        cm.h(colorMatrix, f3);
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

    public final Paint T(String str) {
        TextPaint textPaint;
        fn1 fn1Var = this.f0;
        Paint paint = null;
        if (fn1Var != null) {
            re3 re3Var = (re3) fn1Var;
            if (!"paintChatActionText".equals(str) && !"paintChatActionText2".equals(str)) {
                textPaint = null;
            } else {
                textPaint = (TextPaint) re3Var.b;
            }
            if (textPaint != null) {
                return textPaint;
            }
        }
        f6c f6cVar = this.p0;
        if (f6cVar != null) {
            paint = f6cVar.c(str);
        }
        if (paint != null) {
            return paint;
        }
        return j6c.U0(str);
    }

    public boolean U() {
        return false;
    }

    public final boolean V() {
        if (this.l0 < 0) {
            f6c f6cVar = this.p0;
            if (f6cVar != null) {
                if (f6cVar.g()) {
                    return true;
                }
                return false;
            } else if (j6c.X.e()) {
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
        en1 en1Var = this.o0;
        if (en1Var != null && en1Var.i()) {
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

    public final void a0(CharacterStyle characterStyle) {
        if (this.o0 != null && (characterStyle instanceof URLSpan)) {
            String url = ((URLSpan) characterStyle).getURL();
            if (url.startsWith("task")) {
                this.o0.o(this, this.g0.O1(), Integer.parseInt(url.substring(5)));
                return;
            }
            if (url.startsWith("topic")) {
                URLSpan uRLSpan = this.n;
                if (uRLSpan instanceof drc) {
                    TLObject tLObject = ((drc) uRLSpan).c;
                    if (tLObject instanceof TLRPC.TL_forumTopic) {
                        lw4.m(this.o0.B(), -this.o0.a(), (TLRPC.TL_forumTopic) tLObject, 0);
                        return;
                    }
                    return;
                }
            }
            if (url.startsWith("invite")) {
                URLSpan uRLSpan2 = this.n;
                if (uRLSpan2 instanceof drc) {
                    TLObject tLObject2 = ((drc) uRLSpan2).c;
                    if (tLObject2 instanceof TLRPC.TL_chatInviteExported) {
                        this.o0.C((TLRPC.TL_chatInviteExported) tLObject2);
                        return;
                    }
                    return;
                }
            }
            if (url.startsWith("game")) {
                this.o0.L(this, this.g0.O1());
            } else if (url.startsWith("http")) {
                l21.u(getContext(), url);
            } else {
                this.o0.r0(Long.parseLong(url));
            }
        }
    }

    @Override
    public final void c(TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        en1 en1Var = this.o0;
        if (en1Var != null) {
            en1Var.F(this, reactionCount, z, f, f2);
        }
    }

    public final void c0(int i, boolean z, boolean z2) {
        String u;
        int i2 = this.j0;
        if (i2 != i && i2 / 3600 != i / 3600) {
            if (z) {
                if (i == 2147483646) {
                    u = on6.M0(2131748174, "MessageScheduledUntilOnline");
                } else {
                    u = on6.a0("MessageScheduledOn", null, 2131748210, on6.u(i, false));
                }
            } else {
                u = on6.u(i, false);
            }
            this.j0 = i;
            CharSequence charSequence = this.k0;
            if (charSequence == null || !TextUtils.equals(u, charSequence)) {
                this.k0 = u;
                this.v0 = null;
                i0(z2);
            }
        }
    }

    public void d0(ug7 ug7Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        TLRPC.TL_messageReactions tL_messageReactions;
        hn1 hn1Var;
        StaticLayout staticLayout;
        if (ug7Var != null) {
            if (this.g0 == ug7Var && (((staticLayout = this.x.b) == null || TextUtils.equals(staticLayout.getText(), ug7Var.v)) && ((this.b0 || ug7Var.C == null) && !z && !ug7Var.M1))) {
                return;
            }
            boolean z5 = g31.a;
            this.v0 = null;
            ug7 ug7Var2 = this.g0;
            boolean z6 = true;
            if (ug7Var2 != null && ug7Var2.m1 == ug7Var.m1) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                ug7Var.o1 = ug7Var2.o1;
            }
            this.g0 = ug7Var;
            ug7Var.M1 = false;
            if (ug7Var.C != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.b0 = z3;
            this.y = 0;
            if (z2 || ug7Var.H) {
                ug7Var.H = false;
                TLRPC.Message message = ug7Var.k;
                if (message != null && (tL_messageReactions = message.reactions) != null && tL_messageReactions.reactions_as_tags) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean V5 = ug7Var.V5();
                f6c f6cVar = this.p0;
                wk9 wk9Var = this.d0;
                if (V5) {
                    wk9Var.r(ug7Var, z4, f6cVar);
                } else {
                    wk9Var.r(null, false, f6cVar);
                }
            }
            if (ug7Var.J0 != -1) {
                nkf.b(this, 0.02f, 1.2f);
                this.u0 = Math.max(cm.M(250.0f), pr5.a(ug7Var.v, (TextPaint) T("paintChatActionText")));
                f89 X0 = ci1.X0(ug7Var.v);
                if (X0 != null) {
                    X0.g = this;
                }
            } else {
                setStateListAnimator(null);
                this.u0 = 0;
            }
            ed2 ed2Var = ug7Var.U;
            ed2 ed2Var2 = ed2.b;
            if (ed2Var == ed2Var2) {
                ed2Var2 = ed2.a(ug7Var);
            }
            if (ed2Var2 != getItemType()) {
                z6 = false;
            }
            this.i0 = z6;
            if (z6) {
                this.h0 = null;
            } else if (this.h0 != ug7Var && this.o0 != null) {
                this.h0 = ug7Var;
                post(new bl1(this, ug7Var, (byte) 3));
            }
            v(ug7Var, this.i0, z2);
            if (this.N && this.H && this.L && (this.I || this.J || this.K)) {
                this.O = cm.M(33.0f);
                vgc vgcVar = this.Q;
                if (vgcVar == null) {
                    hn1Var = this;
                    vgc vgcVar2 = new vgc(this.w, hn1Var, this.p0, this.c0, true);
                    hn1Var.Q = vgcVar2;
                    vgcVar2.t = new dn1(hn1Var, (byte) 0);
                    vgcVar = vgcVar2;
                } else {
                    hn1Var = this;
                }
                if (!vgcVar.e(hn1Var.g0)) {
                    hn1Var.Q.b();
                    hn1Var.Q = null;
                    hn1Var.O = 0;
                } else if (hn1Var.s0) {
                    hn1Var.Q.a();
                }
            } else {
                hn1Var = this;
                vgc vgcVar3 = hn1Var.Q;
                if (vgcVar3 != null) {
                    vgcVar3.b();
                    hn1Var.Q = null;
                }
                hn1Var.O = 0;
            }
            int paddingTop = hn1Var.getPaddingTop();
            int i = hn1Var.O;
            if (paddingTop != i) {
                hn1Var.setPadding(0, i, 0, 0);
            }
            lw4.b(ug7Var);
            hn1Var.requestLayout();
        }
    }

    @Override
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.o1) {
            setSpoilersSuppressed(false);
        } else if (i == v18.n4) {
            invalidate();
        } else if (i == v18.n1) {
            setSpoilersSuppressed(true);
        }
    }

    public final void e0(float f, float f2) {
        float f3 = this.S;
        this.c0.c(getMeasuredWidth(), this.T, (this.M / 2.0f) + f3 + f, this.R + getPaddingTop() + f2);
    }

    public final void f0(float f, float f2, float f3, int i) {
        this.U = true;
        this.T = i;
        this.R = f;
        this.S = f2;
        this.q0 = f3;
        this.r0.setColor(lq2.o(-16777216, (int) (f3 * 255.0f)));
        invalidate();
    }

    public final void g0(float f, int i) {
        this.U = true;
        this.T = i;
        this.R = f;
        this.S = 0.0f;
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

    public mg7 getCurrentPosition() {
        return null;
    }

    public int getCustomDate() {
        return this.j0;
    }

    public en1 getDelegate() {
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

    public ed2 getItemType() {
        return ed2.b;
    }

    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    public int getLayoutWidth() {
        return this.y;
    }

    @Override
    public ug7 getMessageObject() {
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

    public wk9 getReactionsLayout() {
        return this.d0;
    }

    public f6c getResourcesProvider() {
        return this.p0;
    }

    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public int getTextBottom() {
        ypa ypaVar = this.x;
        return ypaVar.f + ypaVar.d;
    }

    public int getTextHeight() {
        return this.x.d;
    }

    public TextPaint getTextLayoutPaint() {
        ug7 ug7Var = this.g0;
        if (ug7Var != null && ug7Var.s2) {
            return (TextPaint) T("paintChatActionText2");
        }
        return (TextPaint) T("paintChatActionText");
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

    public gn1 getTransitionParams() {
        return this.A0;
    }

    @Override
    public final boolean h() {
        return false;
    }

    public boolean h0() {
        return false;
    }

    public final void i0(boolean z) {
        if (getMeasuredWidth() != 0) {
            B(getMeasuredWidth(), this.k0);
            invalidate();
        }
        if (!this.a0) {
            if (z) {
                cm.f3(new dn1(this, (byte) 1));
                return;
            } else {
                requestLayout();
                return;
            }
        }
        x();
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

    @Override
    public final boolean k() {
        return false;
    }

    @Override
    public final boolean m() {
        return false;
    }

    @Override
    public void onAttachedToWindow() {
        boolean z;
        en1 en1Var;
        super.onAttachedToWindow();
        this.s0 = true;
        if (this.f && (en1Var = this.o0) != null && !en1Var.i()) {
            z = true;
        } else {
            z = false;
        }
        ypa ypaVar = this.x;
        ypaVar.k = cn.update(0, ypaVar.a, z, ypaVar.k, ypaVar.b);
        v18.e().b(this, v18.n4);
        wk9 wk9Var = this.d0;
        ArrayList arrayList = wk9Var.s;
        wk9Var.D = true;
        for (int i = 0; i < arrayList.size(); i++) {
            ((tk9) arrayList.get(i)).a();
        }
        vgc vgcVar = this.Q;
        if (vgcVar != null) {
            vgcVar.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.s0 = false;
        this.a0 = false;
        ypa ypaVar = this.x;
        cn.release(ypaVar.a, ypaVar.k);
        v18.e().n(this, v18.n4);
        this.A0.a = false;
        this.d0.p();
        vgc vgcVar = this.Q;
        if (vgcVar != null) {
            vgcVar.b();
        }
    }

    @Override
    public void onDraw(Canvas canvas) {
        boolean z;
        Canvas canvas2;
        canvas.save();
        canvas.translate(this.M / 2.0f, getPaddingTop());
        D(canvas, false);
        G(canvas);
        ypa ypaVar = this.x;
        StaticLayout staticLayout = ypaVar.b;
        if (staticLayout != null && staticLayout.getPaint() != getTextLayoutPaint()) {
            x();
        }
        en1 en1Var = this.o0;
        if (en1Var != null && !en1Var.i()) {
            z = false;
        } else {
            z = true;
        }
        ColorFilter textEmojiColorFilter = getTextEmojiColorFilter();
        ArrayList arrayList = ypaVar.h;
        if (ypaVar.b == null) {
            canvas2 = canvas;
        } else {
            canvas.save();
            canvas.translate(ypaVar.g, ypaVar.f);
            canvas.save();
            b7b.d(canvas, arrayList);
            ypaVar.b.draw(canvas);
            if (z) {
                canvas2 = canvas;
                cn.drawAnimatedEmojis(canvas2, ypaVar.b, ypaVar.k, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, textEmojiColorFilter);
            } else {
                canvas2 = canvas;
            }
            canvas2.restore();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                b7b b7bVar = (b7b) obj;
                b7bVar.h(ypaVar.b.getPaint().getColor());
                b7bVar.draw(canvas2);
            }
            canvas2.restore();
        }
        K(canvas2, false);
        gn1 gn1Var = this.A0;
        gn1Var.a = true;
        gn1Var.d.d0.q();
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
        ug7 ug7Var = this.g0;
        if (TextUtils.isEmpty(this.k0) && ug7Var == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = this.v0;
        if (spannableStringBuilder == null) {
            if (!TextUtils.isEmpty(this.k0)) {
                charSequence = this.k0;
            } else {
                charSequence = ug7Var.v;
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
        ug7 ug7Var = this.g0;
        ypa ypaVar = this.x;
        if (ug7Var == null && this.k0 == null) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), cm.M(14.0f) + this.O + ypaVar.d);
            return;
        }
        b0();
        int max = Math.max(cm.M(30.0f), View.MeasureSpec.getSize(i));
        if (this.y != max) {
            this.a0 = true;
            this.y = max;
            x();
        }
        if (ug7Var != null) {
            i3 = getCardExtraHeight();
        } else {
            i3 = 0;
        }
        int Y = Y();
        wk9 wk9Var = this.d0;
        if (Y >= 0 && !wk9Var.p) {
            int M = cm.M(8.0f) + wk9Var.m;
            wk9Var.n = M;
            Y += M;
        }
        if (this.g0 != null && !wk9Var.p) {
            int M2 = cm.M(8.0f) + wk9Var.m;
            wk9Var.n = M2;
            i3 += M2;
        }
        int i4 = this.O;
        if (Y >= 0) {
            setMeasuredDimension(max, i4 + Y);
        } else {
            setMeasuredDimension(max, cm.M(14.0f) + i4 + ypaVar.d + i3);
        }
        wk9Var.c = (getMeasuredHeight() - getPaddingTop()) - wk9Var.n;
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        TLRPC.Message message;
        boolean z;
        int i;
        int i2;
        TLRPC.Message message2;
        ug7 ug7Var = this.g0;
        this.V = motionEvent.getX() - (this.M / 2.0f);
        this.W = motionEvent.getY();
        float f = this.V;
        float y = motionEvent.getY() - getPaddingTop();
        ypa ypaVar = this.x;
        boolean z2 = true;
        if (ug7Var == null) {
            if (this.t0 != null) {
                if (motionEvent.getAction() == 0) {
                    if (f >= ypaVar.n && f <= ypaVar.o) {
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
        vgc vgcVar = this.Q;
        if ((vgcVar != null && vgcVar.d(motionEvent, false)) || Z(motionEvent, false) || this.d0.c(motionEvent) || Z(motionEvent, true)) {
            return true;
        }
        if (motionEvent.getAction() == 0) {
            if (this.o0 != null && (message2 = ug7Var.k) != null && vbc.g(message2.action, TLRPC.TL_messageActionSuggestedPostApproval.class, TLRPC.TL_messageActionSuggestedPostRefund.class, TLRPC.TL_messageActionSuggestedPostSuccess.class)) {
                this.r = true;
                t();
                z = true;
            }
            z = false;
        } else {
            if (motionEvent.getAction() != 2) {
                o();
            }
            if (this.s) {
                if (motionEvent.getAction() == 2) {
                    if (f < ypaVar.n || f > ypaVar.o) {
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
                v61 v61Var = this.e;
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3) {
                            this.r = false;
                            v61Var.c(false);
                        }
                    } else {
                        this.r = false;
                        z = true;
                    }
                } else {
                    this.r = false;
                    v61Var.c(false);
                    if (this.o0 != null && ug7Var.C != null && (message = ug7Var.k) != null && vbc.g(message.action, TLRPC.TL_messageActionTodoAppendTasks.class, TLRPC.TL_messageActionTodoCompletions.class, TLRPC.TL_messageActionSuggestedPostApproval.class, TLRPC.TL_messageActionSuggestedPostRefund.class, TLRPC.TL_messageActionSuggestedPostSuccess.class)) {
                        this.o0.L(this, this.g0.O1());
                    }
                }
            }
            z = false;
        }
        if (!z && (motionEvent.getAction() == 0 || (this.n != null && motionEvent.getAction() == 1))) {
            StaticLayout staticLayout = ypaVar.b;
            int i3 = -1;
            if (staticLayout != null) {
                if (f >= ypaVar.e) {
                    float f2 = ypaVar.f;
                    if (y >= f2 && f <= i + ypaVar.c && y <= i2 + ypaVar.d) {
                        float f3 = f - ypaVar.g;
                        int lineForVertical = staticLayout.getLineForVertical((int) (y - f2));
                        float lineLeft = ypaVar.b.getLineLeft(lineForVertical);
                        if (f3 >= lineLeft && f3 <= ypaVar.b.getLineWidth(lineForVertical) + lineLeft) {
                            i3 = ypaVar.b.getOffsetForHorizontal(lineForVertical, f3);
                        }
                    }
                }
            }
            if (i3 >= 0) {
                CharSequence charSequence = ug7Var.v;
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
                                a0(uRLSpan2);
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

    @Override
    public final boolean p() {
        en1 en1Var = this.o0;
        if (en1Var == null) {
            return false;
        }
        if (en1Var.e1(this, this.V, this.W)) {
            return true;
        }
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        onTouchEvent(obtain);
        obtain.recycle();
        return false;
    }

    public void setAlwaysVisibleToUser(boolean z) {
        this.e0 = z;
    }

    public void setCustomText(CharSequence charSequence) {
        this.k0 = charSequence;
        if (charSequence != null) {
            i0(false);
        }
    }

    public void setDelegate(en1 en1Var) {
        this.o0 = en1Var;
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

    public void setMessageObject(ug7 ug7Var) {
        d0(ug7Var, false);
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

    public void setPaintsOverride(fn1 fn1Var) {
        this.f0 = fn1Var;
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
        ypa ypaVar = this.x;
        ypaVar.j = z;
        ArrayList arrayList = ypaVar.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((b7b) obj).invalidateSelf();
        }
    }

    public final void x() {
        CharSequence charSequence;
        TLRPC.Message message;
        TLRPC.MessageAction messageAction;
        int i;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Chat M0;
        TLRPC.User user;
        String str;
        int i2;
        int i3;
        ug7 ug7Var = this.g0;
        SpannableStringBuilder spannableStringBuilder = "";
        if (ug7Var != null) {
            charSequence = P(ug7Var);
            if (charSequence == null) {
                boolean l3 = ug7Var.l3();
                int i4 = this.w;
                if (l3) {
                    charSequence = ug7Var.k.media.user_id != ztc.h(i4).e() ? mob.e(new Object[0], 2131750832, true) : mob.e(new Object[]{ep7.s1(i4).X1(Long.valueOf(ug7.B0(ug7Var.k))).first_name}, 2131750831, true);
                } else {
                    en1 en1Var = this.o0;
                    if (en1Var != null && en1Var.c() == 0 && ug7.I4(ug7Var)) {
                        TLRPC.TL_forumTopic f = ep7.s1(i4).m4.f(-ug7.B0(ug7Var.k), ug7.e2(i4, ug7Var.k, true, false));
                        int i5 = lw4.a;
                        if (f != null) {
                            TLRPC.MessageAction messageAction2 = ug7Var.k.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionTopicCreate) {
                                charSequence = cm.J2(on6.M0(2131743523, null), lw4.j(f, null, null), "%s");
                            } else if (messageAction2 instanceof TLRPC.TL_messageActionTopicEdit) {
                                TLRPC.TL_messageActionTopicEdit tL_messageActionTopicEdit = (TLRPC.TL_messageActionTopicEdit) messageAction2;
                                long a1 = ug7Var.a1();
                                boolean D = gl3.D(a1);
                                int i6 = ug7Var.K1;
                                if (D) {
                                    user = ep7.s1(i6).X1(Long.valueOf(a1));
                                    M0 = null;
                                } else {
                                    M0 = ep7.s1(i6).M0(Long.valueOf(-a1));
                                    user = null;
                                }
                                if (user != null) {
                                    str = gz2.m(0, user.first_name, user.last_name);
                                } else if (M0 != null) {
                                    str = M0.title;
                                } else {
                                    str = null;
                                }
                                int i7 = tL_messageActionTopicEdit.flags;
                                if ((i7 & 8) != 0) {
                                    if (tL_messageActionTopicEdit.hidden) {
                                        i3 = 2131743541;
                                    } else {
                                        i3 = 2131743527;
                                    }
                                    charSequence = cm.J2(on6.M0(i3, null), str, "%s");
                                } else if ((i7 & 4) != 0) {
                                    if (tL_messageActionTopicEdit.closed) {
                                        i2 = 2131743524;
                                    } else {
                                        i2 = 2131743519;
                                    }
                                    charSequence = cm.J2(cm.J2(on6.M0(i2, null), lw4.j(f, null, null), "%2$s"), str, "%1$s");
                                } else {
                                    int i8 = i7 & 1;
                                    int i9 = i7 & 2;
                                    if (i8 != 0) {
                                        if (i9 != 0) {
                                            TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                                            tL_forumTopic.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                                            tL_forumTopic.title = tL_messageActionTopicEdit.title;
                                            charSequence = cm.J2(cm.J2(on6.M0(2131743520, null), lw4.j(tL_forumTopic, null, null), "%2$s"), str, "%1$s");
                                        } else {
                                            charSequence = cm.J2(cm.J2(on6.M0(2131743521, null), tL_messageActionTopicEdit.title, "%2$s"), str, "%1$s");
                                        }
                                    } else if (i9 != 0) {
                                        TLRPC.TL_forumTopic tL_forumTopic2 = new TLRPC.TL_forumTopic();
                                        tL_forumTopic2.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                                        tL_forumTopic2.title = "";
                                        charSequence = cm.J2(cm.J2(on6.M0(2131743522, null), lw4.j(tL_forumTopic2, null, null), "%2$s"), str, "%1$s");
                                    }
                                }
                            }
                        }
                        charSequence = null;
                    }
                }
            }
            if (charSequence == null) {
                TLRPC.Message message2 = ug7Var.k;
                if (message2 != null && (messageMedia = message2.media) != null && messageMedia.ttl_seconds != 0) {
                    if (messageMedia.photo != null) {
                        charSequence = on6.M0(2131753932, null);
                    } else {
                        TLRPC.Document document = messageMedia.document;
                        if (!(document instanceof TLRPC.TL_documentEmpty) && (!(messageMedia instanceof TLRPC.TL_messageMediaDocument) || document != null)) {
                            charSequence = cn.cloneSpans(ug7Var.v);
                        } else if (messageMedia.voice) {
                            charSequence = on6.M0(2131753914, null);
                        } else if (messageMedia.round) {
                            charSequence = on6.M0(2131753925, null);
                        } else {
                            charSequence = on6.M0(2131753917, null);
                        }
                    }
                } else {
                    charSequence = cn.cloneSpans(ug7Var.v);
                }
            }
        } else {
            charSequence = this.k0;
        }
        ug7 ug7Var2 = this.g0;
        if (ug7Var2 == null || !ug7Var2.j2) {
            spannableStringBuilder = charSequence;
        }
        if (ug7Var2 != null && (message = ug7Var2.k) != null && (messageAction = message.action) != null) {
            if (messageAction instanceof TLRPC.TL_messageActionTodoAppendTasks) {
                i = 2131231949;
            } else if (messageAction instanceof TLRPC.TL_messageActionTodoCompletions) {
                TLRPC.TL_messageActionTodoCompletions tL_messageActionTodoCompletions = (TLRPC.TL_messageActionTodoCompletions) messageAction;
                if (tL_messageActionTodoCompletions.incompleted.size() > tL_messageActionTodoCompletions.completed.size()) {
                    i = 2131231952;
                } else {
                    i = 2131231950;
                }
            } else {
                i = 0;
            }
            if (i != 0) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                spannableStringBuilder2.insert(0, (CharSequence) "i ");
                spannableStringBuilder2.setSpan(new mq2(i, 0), 0, 1, 33);
                spannableStringBuilder = spannableStringBuilder2;
            }
        }
        B(this.y, spannableStringBuilder);
        if (y()) {
            ypa ypaVar = this.x;
            ypaVar.b = null;
            ypaVar.c = 0;
            ypaVar.d = 0;
            ypaVar.f = 0;
            ypaVar.m = true;
            Stack stack = ypaVar.i;
            ArrayList arrayList = ypaVar.h;
            stack.addAll(arrayList);
            arrayList.clear();
            cn.release(ypaVar.a, ypaVar.k);
            ypaVar.k = null;
        }
        if (ug7Var != null) {
            w(spannableStringBuilder);
        }
        int M = cm.M(12.0f);
        wk9 wk9Var = this.d0;
        wk9Var.b = M;
        wk9Var.o(this.y - cm.M(24.0f), 1);
    }

    public boolean y() {
        return false;
    }

    public final boolean z(float f, int i) {
        wk9 wk9Var = this.d0;
        if (!wk9Var.H) {
            return false;
        }
        float y = getY() + wk9Var.c;
        if (y <= f || (y + wk9Var.m) - cm.M(16.0f) >= i) {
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

    public void b0() {
    }

    public void G(Canvas canvas) {
    }

    public void I(Canvas canvas) {
    }

    public int R(int i) {
        return i;
    }

    public void w(CharSequence charSequence) {
    }

    @Override
    public final void b(boolean z, boolean z2) {
    }

    public hn1(Context context) {
        this(null, context, false);
    }

    public void H(Canvas canvas, Paint paint, boolean z) {
    }

    public void v(ug7 ug7Var, boolean z, boolean z2) {
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
