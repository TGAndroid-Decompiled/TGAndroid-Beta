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
public class lm1 extends rg0 implements ov7, zq5 {
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public int J;
    public boolean K;
    public int L;
    public boolean M;
    public m8c N;
    public float O;
    public float P;
    public int Q;
    public boolean R;
    public float S;
    public float T;
    public boolean U;
    public boolean V;
    public final yha W;
    public final zd9 a0;
    public boolean b0;
    public jm1 c0;
    public bb7 d0;
    public final e61 e;
    public bb7 e0;
    public final boolean f;
    public boolean f0;
    public int g0;
    public View h;
    public CharSequence h0;
    public int i0;
    public Paint j0;
    public boolean k0;
    public im1 l0;
    public final ayb m0;
    public URLSpan n;
    public float n0;
    public final Paint o0;
    public boolean p0;
    public View.OnClickListener q0;
    public boolean r;
    public int r0;
    public boolean s;
    public SpannableStringBuilder s0;
    public boolean t0;
    public Runnable u0;
    public PorterDuffColorFilter v0;
    public final int w;
    public int w0;
    public final zha x;
    public final km1 x0;
    public int y;

    public lm1(ayb aybVar, Context context, boolean z) {
        super(context);
        this.e = new e61(this);
        this.w = glc.t0;
        this.x = new zha(this);
        this.M = true;
        yha yhaVar = new yha(null);
        this.W = yhaVar;
        this.a0 = new zd9(this, yhaVar);
        this.i0 = -1;
        this.k0 = false;
        this.o0 = new Paint(1);
        this.x0 = new km1(this);
        this.f = z;
        this.m0 = aybVar;
        yhaVar.b = aybVar;
    }

    public static lm1 D(Context context, bc2 bc2Var, boolean z, ayb aybVar) {
        switch (bc2Var.ordinal()) {
            case 13:
                return new ea2(aybVar, context, z);
            case 14:
                return new ea2(aybVar, context, z);
            case 15:
                return new ea2(aybVar, context, z);
            case 16:
                return new fa2(aybVar, context, z);
            case 17:
                ?? fa2Var = new fa2(aybVar, context, z);
                fa2Var.F0 = -1;
                return fa2Var;
            case 18:
                return new fa2(aybVar, context, z);
            case 19:
                return new df2(aybVar, context, z);
            case 20:
                return new ef2(aybVar, context, z);
            default:
                return new lm1(aybVar, context, z);
        }
    }

    private ColorFilter getTextEmojiColorFilter() {
        StaticLayout staticLayout = this.x.b;
        if (staticLayout != null) {
            return P(staticLayout.getPaint().getColor());
        }
        return null;
    }

    public boolean A() {
        return false;
    }

    public final boolean B(float f, int i) {
        zd9 zd9Var = this.a0;
        if (!zd9Var.H) {
            return false;
        }
        float y = getY() + zd9Var.c;
        if (y <= f || (y + zd9Var.m) - bm.M(16.0f) >= i) {
            return false;
        }
        return true;
    }

    public final void F(int r18, java.lang.CharSequence r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lm1.F(int, java.lang.CharSequence):void");
    }

    public StaticLayout G(int i, TextPaint textPaint, CharSequence charSequence) {
        return new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
    }

    public final void H(Canvas canvas, boolean z) {
        float f;
        Paint S;
        Paint paint;
        RectF Q;
        if (this.f) {
            if (!W() || z) {
                if (!W() && z) {
                    return;
                }
            } else {
                return;
            }
        }
        zha zhaVar = this.x;
        if (zhaVar.a(getWidth(), getMeasuredWidth() / 2) && (Q = Q(bm.M(4.0f))) != null) {
            zhaVar.c(Q, bm.M(15.0f));
        }
        if (!this.R) {
            this.Q = ((ViewGroup) getParent()).getMeasuredHeight();
        }
        f0(0.0f, 0.0f);
        boolean z2 = this instanceof ns1;
        ayb aybVar = this.m0;
        float f2 = 1.0f;
        if (z2 && !eyb.g1(aybVar)) {
            f = 0.75f;
        } else {
            f = 1.0f;
        }
        if (z && (getAlpha() != 1.0f || z2)) {
            f2 = getAlpha() * f;
        } else if (z2) {
            f2 = f;
        }
        int i = this.i0;
        if (i >= 0) {
            int u0 = eyb.u0(i, aybVar);
            Paint paint2 = this.j0;
            if (paint2 == null) {
                paint2 = new Paint(1);
                this.j0 = paint2;
            }
            paint2.setColor(u0);
            this.j0.setAlpha(jo4.d(f2, Color.alpha(u0)));
            S = this.j0;
        } else {
            S = S(f2, 1);
        }
        bb7 bb7Var = this.d0;
        if (bb7Var == null || !bb7Var.j2) {
            Paint paint3 = this.o0;
            int alpha = paint3.getAlpha();
            if (this.n0 > 0.0f && z) {
                paint3.setAlpha((int) (getAlpha() * alpha));
            }
            if (this.n0 > 0.0f) {
                paint = paint3;
            } else {
                paint = null;
            }
            zhaVar.b(canvas, S, paint);
            paint3.setAlpha(alpha);
        }
        J(canvas, S, z);
    }

    public void L(Canvas canvas) {
        canvas.save();
        canvas.translate(this.J / 2.0f, getPaddingTop());
        ColorFilter textEmojiColorFilter = getTextEmojiColorFilter();
        zha zhaVar = this.x;
        zhaVar.getClass();
        canvas.save();
        canvas.translate(zhaVar.g, zhaVar.f);
        bn.drawAnimatedEmojis(canvas, zhaVar.b, zhaVar.k, 0.0f, zhaVar.h, 0.0f, 0.0f, 0.0f, 1.0f, textEmojiColorFilter);
        canvas.restore();
        K(canvas);
        canvas.restore();
        if (this.N != null) {
            float f = this.P;
            float f2 = this.O;
            this.W.c(getMeasuredWidth(), this.Q, f, f2);
            this.N.c(canvas, getWidth(), this.J, 0.0f, 1.0f, getAlpha(), this.M);
        }
    }

    public final void M(Canvas canvas, boolean z) {
        if (this.f) {
            if (!W() || z) {
                if (!W() && z) {
                    return;
                }
            } else {
                return;
            }
        }
        N(canvas, z, false, null);
    }

    public final void N(Canvas canvas, boolean z, boolean z2, Integer num) {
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
            bb7 bb7Var = this.d0;
            if (bb7Var != null && bb7Var.S5()) {
                zd9 zd9Var = this.a0;
                zd9Var.getClass();
                zd9Var.a = 1.0f;
                int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i < 0) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                km1 km1Var = this.x0;
                if (km1Var.b) {
                    f2 = km1Var.c;
                }
                if (z2) {
                    zd9Var.e(canvas2, f2);
                } else {
                    zd9Var.d(canvas2, f2, num);
                }
                if (i < 0) {
                    canvas2.restore();
                }
            }
        }
    }

    public final ColorFilter P(int i) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (i == this.w0 && (porterDuffColorFilter = this.v0) != null) {
            return porterDuffColorFilter;
        }
        this.w0 = i;
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        this.v0 = porterDuffColorFilter2;
        return porterDuffColorFilter2;
    }

    public RectF Q(int i) {
        return null;
    }

    public CharSequence R(bb7 bb7Var) {
        return null;
    }

    public final Paint S(float f, int i) {
        Paint paint;
        float f2;
        float f3;
        jm1 jm1Var = this.c0;
        if (jm1Var != null) {
            lp3 lp3Var = (lp3) jm1Var;
            if (i == 1) {
                j58 j58Var = ((ha7) lp3Var.d).h;
                j58Var.x0 = true;
                gn0 gn0Var = (gn0) lp3Var.c;
                boolean z = j58Var.D0;
                if (gn0Var.r != z) {
                    gn0Var.r = z;
                    if (gn0Var.i == 10) {
                        ColorMatrix colorMatrix = new ColorMatrix();
                        colorMatrix.setSaturation(1.6f);
                        if (gn0Var.r) {
                            f2 = 0.97f;
                        } else {
                            f2 = 0.92f;
                        }
                        bm.o2(colorMatrix, f2);
                        if (gn0Var.r) {
                            f3 = 0.12f;
                        } else {
                            f3 = -0.06f;
                        }
                        bm.h(colorMatrix, f3);
                        gn0Var.h.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                        gn0Var.g.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    }
                }
                paint = gn0Var.c(f);
            } else {
                paint = null;
            }
            if (paint != null) {
                return paint;
            }
        }
        return this.W.b(f, i);
    }

    public final Paint U(String str) {
        TextPaint textPaint;
        jm1 jm1Var = this.c0;
        Paint paint = null;
        if (jm1Var != null) {
            lp3 lp3Var = (lp3) jm1Var;
            if (!"paintChatActionText".equals(str) && !"paintChatActionText2".equals(str)) {
                textPaint = null;
            } else {
                textPaint = (TextPaint) lp3Var.b;
            }
            if (textPaint != null) {
                return textPaint;
            }
        }
        ayb aybVar = this.m0;
        if (aybVar != null) {
            paint = aybVar.c(str);
        }
        if (paint != null) {
            return paint;
        }
        return eyb.U0(str);
    }

    public boolean V() {
        return false;
    }

    public final boolean W() {
        if (this.i0 < 0) {
            ayb aybVar = this.m0;
            if (aybVar != null) {
                if (aybVar.g()) {
                    return true;
                }
                return false;
            } else if (eyb.X.e()) {
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public final void X() {
        View view = this.h;
        if (view != null) {
            view.invalidate();
        }
        if (this.t0 && getParent() != null) {
            View view2 = (View) getParent();
            if (view2.getParent() != null) {
                view2.invalidate();
                ((View) view2.getParent()).invalidate();
            }
        }
    }

    public final void Y() {
        im1 im1Var = this.l0;
        if (im1Var != null && im1Var.m()) {
            super.invalidate();
        } else if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    public int Z() {
        return -1;
    }

    @Override
    public final boolean a() {
        return false;
    }

    public boolean a0(MotionEvent motionEvent, boolean z) {
        return false;
    }

    public final void b0(CharacterStyle characterStyle) {
        if (this.l0 != null && (characterStyle instanceof URLSpan)) {
            String url = ((URLSpan) characterStyle).getURL();
            if (url.startsWith("task")) {
                this.l0.p(this, this.d0.O1(), Integer.parseInt(url.substring(5)));
                return;
            }
            if (url.startsWith("topic")) {
                URLSpan uRLSpan = this.n;
                if (uRLSpan instanceof mic) {
                    TLObject tLObject = ((mic) uRLSpan).c;
                    if (tLObject instanceof TLRPC.TL_forumTopic) {
                        ps4.m(this.l0.v(), -this.l0.a(), (TLRPC.TL_forumTopic) tLObject, 0);
                        return;
                    }
                    return;
                }
            }
            if (url.startsWith("invite")) {
                URLSpan uRLSpan2 = this.n;
                if (uRLSpan2 instanceof mic) {
                    TLObject tLObject2 = ((mic) uRLSpan2).c;
                    if (tLObject2 instanceof TLRPC.TL_chatInviteExported) {
                        this.l0.w((TLRPC.TL_chatInviteExported) tLObject2);
                        return;
                    }
                    return;
                }
            }
            if (url.startsWith("game")) {
                this.l0.z(this, this.d0.O1());
            } else if (url.startsWith("http")) {
                v11.u(getContext(), url);
            } else {
                this.l0.A(Long.parseLong(url));
            }
        }
    }

    @Override
    public final void c(TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        im1 im1Var = this.l0;
        if (im1Var != null) {
            im1Var.y(this, reactionCount, z, f, f2);
        }
    }

    public final void d0(int i, boolean z, boolean z2) {
        String u;
        int i2 = this.g0;
        if (i2 != i && i2 / 3600 != i / 3600) {
            if (z) {
                if (i == 2147483646) {
                    u = ii6.M0(2131748210, "MessageScheduledUntilOnline");
                } else {
                    u = ii6.a0("MessageScheduledOn", null, 2131748246, ii6.u(i, false));
                }
            } else {
                u = ii6.u(i, false);
            }
            this.g0 = i;
            CharSequence charSequence = this.h0;
            if (charSequence == null || !TextUtils.equals(u, charSequence)) {
                this.h0 = u;
                this.s0 = null;
                i0(z2);
            }
        }
    }

    public void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.o1) {
            setSpoilersSuppressed(false);
        } else if (i == sv7.n4) {
            invalidate();
        } else if (i == sv7.n1) {
            setSpoilersSuppressed(true);
        }
    }

    public void e0(bb7 bb7Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        TLRPC.TL_messageReactions tL_messageReactions;
        lm1 lm1Var;
        StaticLayout staticLayout;
        if (bb7Var != null) {
            if (this.d0 == bb7Var && (((staticLayout = this.x.b) == null || TextUtils.equals(staticLayout.getText(), bb7Var.v)) && ((this.V || bb7Var.C == null) && !z && !bb7Var.M1))) {
                return;
            }
            boolean z5 = o21.a;
            this.s0 = null;
            bb7 bb7Var2 = this.d0;
            boolean z6 = true;
            if (bb7Var2 != null && bb7Var2.m1 == bb7Var.m1) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                bb7Var.o1 = bb7Var2.o1;
            }
            this.d0 = bb7Var;
            bb7Var.M1 = false;
            if (bb7Var.C != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.V = z3;
            this.y = 0;
            if (z2 || bb7Var.H) {
                bb7Var.H = false;
                TLRPC.Message message = bb7Var.k;
                if (message != null && (tL_messageReactions = message.reactions) != null && tL_messageReactions.reactions_as_tags) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean S5 = bb7Var.S5();
                ayb aybVar = this.m0;
                zd9 zd9Var = this.a0;
                if (S5) {
                    zd9Var.r(bb7Var, z4, aybVar);
                } else {
                    zd9Var.r(null, false, aybVar);
                }
            }
            if (bb7Var.J0 != -1) {
                t9f.b(this, 0.02f, 1.2f);
                this.r0 = Math.max(bm.M(250.0f), vm5.a(bb7Var.v, (TextPaint) U("paintChatActionText")));
                l19 Q0 = ih1.Q0(bb7Var.v);
                if (Q0 != null) {
                    Q0.g = this;
                }
            } else {
                setStateListAnimator(null);
                this.r0 = 0;
            }
            bc2 bc2Var = bb7Var.U;
            bc2 bc2Var2 = bc2.b;
            if (bc2Var == bc2Var2) {
                bc2Var2 = bc2.a(bb7Var);
            }
            if (bc2Var2 != getItemType()) {
                z6 = false;
            }
            this.f0 = z6;
            if (z6) {
                this.e0 = null;
            } else if (this.e0 != bb7Var && this.l0 != null) {
                this.e0 = bb7Var;
                post(new hk1(this, bb7Var, (byte) 2));
            }
            w(bb7Var, this.f0, z2);
            if (this.K && this.E && this.I && (this.F || this.G || this.H)) {
                this.L = bm.M(33.0f);
                m8c m8cVar = this.N;
                if (m8cVar == null) {
                    lm1Var = this;
                    m8c m8cVar2 = new m8c(this.w, lm1Var, this.m0, this.W, true);
                    lm1Var.N = m8cVar2;
                    m8cVar2.t = new hm1(lm1Var, (byte) 0);
                    m8cVar = m8cVar2;
                } else {
                    lm1Var = this;
                }
                if (!m8cVar.e(lm1Var.d0)) {
                    lm1Var.N.b();
                    lm1Var.N = null;
                    lm1Var.L = 0;
                } else if (lm1Var.p0) {
                    lm1Var.N.a();
                }
            } else {
                lm1Var = this;
                m8c m8cVar3 = lm1Var.N;
                if (m8cVar3 != null) {
                    m8cVar3.b();
                    lm1Var.N = null;
                }
                lm1Var.L = 0;
            }
            int paddingTop = lm1Var.getPaddingTop();
            int i = lm1Var.L;
            if (paddingTop != i) {
                lm1Var.setPadding(0, i, 0, 0);
            }
            ps4.b(bb7Var);
            lm1Var.requestLayout();
        }
    }

    public final void f0(float f, float f2) {
        float f3 = this.P;
        this.W.c(getMeasuredWidth(), this.Q, (this.J / 2.0f) + f3 + f, this.O + getPaddingTop() + f2);
    }

    @Override
    public final boolean g() {
        return false;
    }

    public final void g0(float f, int i) {
        this.R = true;
        this.Q = i;
        this.O = f;
        this.P = 0.0f;
    }

    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public int getBoundsLeft() {
        return (this.J / 2) + this.x.n;
    }

    @Override
    public int getBoundsRight() {
        return (this.J / 2) + this.x.o;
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

    public ta7 getCurrentPosition() {
        return null;
    }

    public int getCustomDate() {
        return this.g0;
    }

    public im1 getDelegate() {
        return this.l0;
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

    public bc2 getItemType() {
        return bc2.b;
    }

    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    public int getLayoutWidth() {
        return this.y;
    }

    @Override
    public bb7 getMessageObject() {
        return this.d0;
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

    public zd9 getReactionsLayout() {
        return this.a0;
    }

    public ayb getResourcesProvider() {
        return this.m0;
    }

    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public int getTextBottom() {
        zha zhaVar = this.x;
        return zhaVar.f + zhaVar.d;
    }

    public int getTextHeight() {
        return this.x.d;
    }

    public TextPaint getTextLayoutPaint() {
        bb7 bb7Var = this.d0;
        if (bb7Var != null && bb7Var.s2) {
            return (TextPaint) U("paintChatActionText2");
        }
        return (TextPaint) U("paintChatActionText");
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

    public km1 getTransitionParams() {
        return this.x0;
    }

    public boolean h0() {
        return false;
    }

    public final void i0(boolean z) {
        if (getMeasuredWidth() != 0) {
            F(getMeasuredWidth(), this.h0);
            invalidate();
        }
        if (!this.U) {
            if (z) {
                bm.f3(new hm1(this, (byte) 1));
                return;
            } else {
                requestLayout();
                return;
            }
        }
        z();
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        X();
        Runnable runnable = this.u0;
        if (runnable != null) {
            runnable.run();
        }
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
        im1 im1Var = this.l0;
        if (im1Var == null) {
            return false;
        }
        if (im1Var.S(this, this.S, this.T)) {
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
        im1 im1Var;
        super.onAttachedToWindow();
        this.p0 = true;
        if (this.f && (im1Var = this.l0) != null && !im1Var.m()) {
            z = true;
        } else {
            z = false;
        }
        zha zhaVar = this.x;
        zhaVar.k = bn.update(0, zhaVar.a, z, zhaVar.k, zhaVar.b);
        sv7.e().b(this, sv7.n4);
        zd9 zd9Var = this.a0;
        ArrayList arrayList = zd9Var.s;
        zd9Var.D = true;
        for (int i = 0; i < arrayList.size(); i++) {
            ((wd9) arrayList.get(i)).a();
        }
        m8c m8cVar = this.N;
        if (m8cVar != null) {
            m8cVar.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.p0 = false;
        this.U = false;
        zha zhaVar = this.x;
        bn.release(zhaVar.a, zhaVar.k);
        sv7.e().n(this, sv7.n4);
        this.x0.a = false;
        this.a0.p();
        m8c m8cVar = this.N;
        if (m8cVar != null) {
            m8cVar.b();
        }
    }

    @Override
    public void onDraw(Canvas canvas) {
        boolean z;
        Canvas canvas2;
        canvas.save();
        canvas.translate(this.J / 2.0f, getPaddingTop());
        H(canvas, false);
        I(canvas);
        zha zhaVar = this.x;
        StaticLayout staticLayout = zhaVar.b;
        if (staticLayout != null && staticLayout.getPaint() != getTextLayoutPaint()) {
            z();
        }
        im1 im1Var = this.l0;
        if (im1Var != null && !im1Var.m()) {
            z = false;
        } else {
            z = true;
        }
        ColorFilter textEmojiColorFilter = getTextEmojiColorFilter();
        ArrayList arrayList = zhaVar.h;
        if (zhaVar.b == null) {
            canvas2 = canvas;
        } else {
            canvas.save();
            canvas.translate(zhaVar.g, zhaVar.f);
            canvas.save();
            dza.d(canvas, arrayList);
            zhaVar.b.draw(canvas);
            if (z) {
                canvas2 = canvas;
                bn.drawAnimatedEmojis(canvas2, zhaVar.b, zhaVar.k, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, textEmojiColorFilter);
            } else {
                canvas2 = canvas;
            }
            canvas2.restore();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                dza dzaVar = (dza) obj;
                dzaVar.h(zhaVar.b.getPaint().getColor());
                dzaVar.draw(canvas2);
            }
            canvas2.restore();
        }
        M(canvas2, false);
        km1 km1Var = this.x0;
        km1Var.a = true;
        km1Var.d.a0.q();
        canvas2.restore();
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        CharSequence charSequence;
        CharacterStyle[] characterStyleArr;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (this.b0) {
            accessibilityNodeInfo.setVisibleToUser(true);
        }
        bb7 bb7Var = this.d0;
        if (TextUtils.isEmpty(this.h0) && bb7Var == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = this.s0;
        if (spannableStringBuilder == null) {
            if (!TextUtils.isEmpty(this.h0)) {
                charSequence = this.h0;
            } else {
                charSequence = bb7Var.v;
            }
            spannableStringBuilder = new SpannableStringBuilder(charSequence);
            for (CharacterStyle characterStyle : (CharacterStyle[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ClickableSpan.class)) {
                int spanStart = spannableStringBuilder.getSpanStart(characterStyle);
                int spanEnd = spannableStringBuilder.getSpanEnd(characterStyle);
                spannableStringBuilder.removeSpan(characterStyle);
                spannableStringBuilder.setSpan(new r1(this, characterStyle, (byte) 3), spanStart, spanEnd, 33);
            }
            this.s0 = spannableStringBuilder;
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
        bb7 bb7Var = this.d0;
        zha zhaVar = this.x;
        if (bb7Var == null && this.h0 == null) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(14.0f) + this.L + zhaVar.d);
            return;
        }
        c0();
        int max = Math.max(bm.M(30.0f), View.MeasureSpec.getSize(i));
        if (this.y != max) {
            this.U = true;
            this.y = max;
            z();
        }
        if (bb7Var != null) {
            i3 = getCardExtraHeight();
        } else {
            i3 = 0;
        }
        int Z = Z();
        zd9 zd9Var = this.a0;
        if (Z >= 0 && !zd9Var.p) {
            int M = bm.M(8.0f) + zd9Var.m;
            zd9Var.n = M;
            Z += M;
        }
        if (this.d0 != null && !zd9Var.p) {
            int M2 = bm.M(8.0f) + zd9Var.m;
            zd9Var.n = M2;
            i3 += M2;
        }
        int i4 = this.L;
        if (Z >= 0) {
            setMeasuredDimension(max, i4 + Z);
        } else {
            setMeasuredDimension(max, bm.M(14.0f) + i4 + zhaVar.d + i3);
        }
        zd9Var.c = (getMeasuredHeight() - getPaddingTop()) - zd9Var.n;
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        TLRPC.Message message;
        boolean z;
        int i;
        int i2;
        TLRPC.Message message2;
        bb7 bb7Var = this.d0;
        this.S = motionEvent.getX() - (this.J / 2.0f);
        this.T = motionEvent.getY();
        float f = this.S;
        float y = motionEvent.getY() - getPaddingTop();
        zha zhaVar = this.x;
        boolean z2 = true;
        if (bb7Var == null) {
            if (this.q0 != null) {
                if (motionEvent.getAction() == 0) {
                    if (f >= zhaVar.n && f <= zhaVar.o) {
                        this.s = true;
                        return true;
                    }
                } else if (this.s) {
                    if (motionEvent.getAction() == 1) {
                        this.q0.onClick(this);
                        this.s = false;
                    } else if (motionEvent.getAction() == 3) {
                        this.s = false;
                    }
                }
            }
            return super.onTouchEvent(motionEvent);
        }
        m8c m8cVar = this.N;
        if ((m8cVar != null && m8cVar.d(motionEvent, false)) || a0(motionEvent, false) || this.a0.c(motionEvent) || a0(motionEvent, true)) {
            return true;
        }
        if (motionEvent.getAction() == 0) {
            if (this.l0 != null && (message2 = bb7Var.k) != null && l3c.g(message2.action, TLRPC.TL_messageActionSuggestedPostApproval.class, TLRPC.TL_messageActionSuggestedPostRefund.class, TLRPC.TL_messageActionSuggestedPostSuccess.class)) {
                this.r = true;
                v();
                z = true;
            }
            z = false;
        } else {
            if (motionEvent.getAction() != 2) {
                n();
            }
            if (this.s) {
                if (motionEvent.getAction() == 2) {
                    if (f < zhaVar.n || f > zhaVar.o) {
                        this.s = false;
                    }
                } else if (motionEvent.getAction() == 1) {
                    View.OnClickListener onClickListener = this.q0;
                    if (onClickListener != null) {
                        onClickListener.onClick(this);
                    }
                    this.s = false;
                } else if (motionEvent.getAction() == 3) {
                    this.s = false;
                }
            } else if (this.r) {
                int action = motionEvent.getAction();
                e61 e61Var = this.e;
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3) {
                            this.r = false;
                            e61Var.c(false);
                        }
                    } else {
                        this.r = false;
                        z = true;
                    }
                } else {
                    this.r = false;
                    e61Var.c(false);
                    if (this.l0 != null && bb7Var.C != null && (message = bb7Var.k) != null && l3c.g(message.action, TLRPC.TL_messageActionTodoAppendTasks.class, TLRPC.TL_messageActionTodoCompletions.class, TLRPC.TL_messageActionSuggestedPostApproval.class, TLRPC.TL_messageActionSuggestedPostRefund.class, TLRPC.TL_messageActionSuggestedPostSuccess.class)) {
                        this.l0.z(this, this.d0.O1());
                    }
                }
            }
            z = false;
        }
        if (!z && (motionEvent.getAction() == 0 || (this.n != null && motionEvent.getAction() == 1))) {
            StaticLayout staticLayout = zhaVar.b;
            int i3 = -1;
            if (staticLayout != null) {
                if (f >= zhaVar.e) {
                    float f2 = zhaVar.f;
                    if (y >= f2 && f <= i + zhaVar.c && y <= i2 + zhaVar.d) {
                        float f3 = f - zhaVar.g;
                        int lineForVertical = staticLayout.getLineForVertical((int) (y - f2));
                        float lineLeft = zhaVar.b.getLineLeft(lineForVertical);
                        if (f3 >= lineLeft && f3 <= zhaVar.b.getLineWidth(lineForVertical) + lineLeft) {
                            i3 = zhaVar.b.getOffsetForHorizontal(lineForVertical, f3);
                        }
                    }
                }
            }
            if (i3 >= 0) {
                CharSequence charSequence = bb7Var.v;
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
        this.b0 = z;
    }

    public void setCustomText(CharSequence charSequence) {
        this.h0 = charSequence;
        if (charSequence != null) {
            i0(false);
        }
    }

    public void setDelegate(im1 im1Var) {
        this.l0 = im1Var;
    }

    public void setInvalidateColors(boolean z) {
        if (this.k0 == z) {
            return;
        }
        this.k0 = z;
        invalidate();
    }

    public void setInvalidateListener(Runnable runnable) {
        this.u0 = runnable;
    }

    public void setInvalidateWithParent(View view) {
        this.h = view;
    }

    public void setInvalidatesParent(boolean z) {
        this.t0 = z;
    }

    public void setMessageObject(bb7 bb7Var) {
        e0(bb7Var, false);
    }

    public void setOnActionClickListener(View.OnClickListener onClickListener) {
        this.q0 = onClickListener;
    }

    public void setOverrideBackgroundColor(int i) {
        this.i0 = i;
    }

    public void setOverrideTextMaxWidth(int i) {
        this.r0 = i;
    }

    public void setPaintsOverride(jm1 jm1Var) {
        this.c0 = jm1Var;
    }

    public void setScrimReaction(Integer num) {
        this.a0.z = num;
    }

    public void setShowTopic(boolean z) {
        if (this.M != z) {
            this.M = z;
            Y();
            invalidate();
        }
    }

    public void setSpoilersSuppressed(boolean z) {
        zha zhaVar = this.x;
        zhaVar.j = z;
        ArrayList arrayList = zhaVar.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((dza) obj).invalidateSelf();
        }
    }

    public final void z() {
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
        bb7 bb7Var = this.d0;
        SpannableStringBuilder spannableStringBuilder = "";
        if (bb7Var != null) {
            charSequence = R(bb7Var);
            if (charSequence == null) {
                boolean i32 = bb7Var.i3();
                int i4 = this.w;
                if (i32) {
                    charSequence = bb7Var.k.media.user_id != glc.h(i4).e() ? sgb.e(new Object[0], 2131750832, true) : sgb.e(new Object[]{mj7.s1(i4).X1(Long.valueOf(bb7.B0(bb7Var.k))).first_name}, 2131750831, true);
                } else {
                    im1 im1Var = this.l0;
                    if (im1Var != null && im1Var.c() == 0 && bb7.F4(bb7Var)) {
                        TLRPC.TL_forumTopic f = mj7.s1(i4).j4.f(-bb7.B0(bb7Var.k), bb7.c2(i4, bb7Var.k, true, false));
                        int i5 = ps4.a;
                        if (f != null) {
                            TLRPC.MessageAction messageAction2 = bb7Var.k.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionTopicCreate) {
                                charSequence = bm.J2(ii6.M0(2131743559, null), ps4.j(f, null, null), "%s");
                            } else if (messageAction2 instanceof TLRPC.TL_messageActionTopicEdit) {
                                TLRPC.TL_messageActionTopicEdit tL_messageActionTopicEdit = (TLRPC.TL_messageActionTopicEdit) messageAction2;
                                long a1 = bb7Var.a1();
                                boolean D = si3.D(a1);
                                int i6 = bb7Var.K1;
                                if (D) {
                                    user = mj7.s1(i6).X1(Long.valueOf(a1));
                                    M0 = null;
                                } else {
                                    M0 = mj7.s1(i6).M0(Long.valueOf(-a1));
                                    user = null;
                                }
                                if (user != null) {
                                    str = by2.m(0, user.first_name, user.last_name);
                                } else if (M0 != null) {
                                    str = M0.title;
                                } else {
                                    str = null;
                                }
                                int i7 = tL_messageActionTopicEdit.flags;
                                if ((i7 & 8) != 0) {
                                    if (tL_messageActionTopicEdit.hidden) {
                                        i3 = 2131743577;
                                    } else {
                                        i3 = 2131743563;
                                    }
                                    charSequence = bm.J2(ii6.M0(i3, null), str, "%s");
                                } else if ((i7 & 4) != 0) {
                                    if (tL_messageActionTopicEdit.closed) {
                                        i2 = 2131743560;
                                    } else {
                                        i2 = 2131743555;
                                    }
                                    charSequence = bm.J2(bm.J2(ii6.M0(i2, null), ps4.j(f, null, null), "%2$s"), str, "%1$s");
                                } else {
                                    int i8 = i7 & 1;
                                    int i9 = i7 & 2;
                                    if (i8 != 0) {
                                        if (i9 != 0) {
                                            TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                                            tL_forumTopic.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                                            tL_forumTopic.title = tL_messageActionTopicEdit.title;
                                            charSequence = bm.J2(bm.J2(ii6.M0(2131743556, null), ps4.j(tL_forumTopic, null, null), "%2$s"), str, "%1$s");
                                        } else {
                                            charSequence = bm.J2(bm.J2(ii6.M0(2131743557, null), tL_messageActionTopicEdit.title, "%2$s"), str, "%1$s");
                                        }
                                    } else if (i9 != 0) {
                                        TLRPC.TL_forumTopic tL_forumTopic2 = new TLRPC.TL_forumTopic();
                                        tL_forumTopic2.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                                        tL_forumTopic2.title = "";
                                        charSequence = bm.J2(bm.J2(ii6.M0(2131743558, null), ps4.j(tL_forumTopic2, null, null), "%2$s"), str, "%1$s");
                                    }
                                }
                            }
                        }
                        charSequence = null;
                    }
                }
            }
            if (charSequence == null) {
                TLRPC.Message message2 = bb7Var.k;
                if (message2 != null && (messageMedia = message2.media) != null && messageMedia.ttl_seconds != 0) {
                    if (messageMedia.photo != null) {
                        charSequence = ii6.M0(2131753932, null);
                    } else {
                        TLRPC.Document document = messageMedia.document;
                        if (!(document instanceof TLRPC.TL_documentEmpty) && (!(messageMedia instanceof TLRPC.TL_messageMediaDocument) || document != null)) {
                            charSequence = bn.cloneSpans(bb7Var.v);
                        } else if (messageMedia.voice) {
                            charSequence = ii6.M0(2131753914, null);
                        } else if (messageMedia.round) {
                            charSequence = ii6.M0(2131753925, null);
                        } else {
                            charSequence = ii6.M0(2131753917, null);
                        }
                    }
                } else {
                    charSequence = bn.cloneSpans(bb7Var.v);
                }
            }
        } else {
            charSequence = this.h0;
        }
        bb7 bb7Var2 = this.d0;
        if (bb7Var2 == null || !bb7Var2.j2) {
            spannableStringBuilder = charSequence;
        }
        if (bb7Var2 != null && (message = bb7Var2.k) != null && (messageAction = message.action) != null) {
            if (messageAction instanceof TLRPC.TL_messageActionTodoAppendTasks) {
                i = 2131231945;
            } else if (messageAction instanceof TLRPC.TL_messageActionTodoCompletions) {
                TLRPC.TL_messageActionTodoCompletions tL_messageActionTodoCompletions = (TLRPC.TL_messageActionTodoCompletions) messageAction;
                if (tL_messageActionTodoCompletions.incompleted.size() > tL_messageActionTodoCompletions.completed.size()) {
                    i = 2131231948;
                } else {
                    i = 2131231946;
                }
            } else {
                i = 0;
            }
            if (i != 0) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder);
                spannableStringBuilder2.insert(0, (CharSequence) "i ");
                spannableStringBuilder2.setSpan(new ip2(i, 0), 0, 1, 33);
                spannableStringBuilder = spannableStringBuilder2;
            }
        }
        F(this.y, spannableStringBuilder);
        if (A()) {
            zha zhaVar = this.x;
            zhaVar.b = null;
            zhaVar.c = 0;
            zhaVar.d = 0;
            zhaVar.f = 0;
            zhaVar.m = true;
            Stack stack = zhaVar.i;
            ArrayList arrayList = zhaVar.h;
            stack.addAll(arrayList);
            arrayList.clear();
            bn.release(zhaVar.a, zhaVar.k);
            zhaVar.k = null;
        }
        if (bb7Var != null) {
            y(spannableStringBuilder);
        }
        int M = bm.M(12.0f);
        zd9 zd9Var = this.a0;
        zd9Var.b = M;
        zd9Var.o(this.y - bm.M(24.0f), 1);
    }

    @Override
    public final void invalidate(Rect rect) {
        super.invalidate(rect);
        X();
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        super.invalidate(i, i2, i3, i4);
        X();
    }

    public void I(Canvas canvas) {
    }

    public void K(Canvas canvas) {
    }

    public int T(int i) {
        return i;
    }

    public void c0() {
    }

    public void y(CharSequence charSequence) {
    }

    @Override
    public final void b(boolean z, boolean z2) {
    }

    public lm1(Context context) {
        this(null, context, false);
    }

    public void J(Canvas canvas, Paint paint, boolean z) {
    }

    public void w(bb7 bb7Var, boolean z, boolean z2) {
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
