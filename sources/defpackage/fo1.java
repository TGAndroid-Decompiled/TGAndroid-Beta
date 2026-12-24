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
public class fo1 extends di0 implements f38, ax5 {
    public final eo1 A0;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public boolean P;
    public bjc Q;
    public float R;
    public float S;
    public int T;
    public boolean U;
    public float V;
    public float W;
    public boolean a0;
    public boolean b0;
    public final ora c0;
    public final qm9 d0;
    public final v71 e;
    public boolean e0;
    public final boolean f;
    public do1 f0;
    public fi7 g0;
    public View h;
    public fi7 h0;
    public boolean i0;
    public int j0;
    public CharSequence k0;
    public int l0;
    public Paint m0;
    public URLSpan n;
    public boolean n0;
    public co1 o0;
    public final h8c p0;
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
    public final pra x;
    public Runnable x0;
    public int y;
    public PorterDuffColorFilter y0;
    public int z0;

    public fo1(h8c h8cVar, Context context, boolean z) {
        super(context);
        this.e = new v71(this);
        this.w = hwc.w0;
        this.x = new pra(this);
        this.P = true;
        ora oraVar = new ora(null);
        this.c0 = oraVar;
        this.d0 = new qm9(this, oraVar);
        this.l0 = -1;
        this.n0 = false;
        this.r0 = new Paint(1);
        this.A0 = new eo1(this);
        this.f = z;
        this.p0 = h8cVar;
        oraVar.b = h8cVar;
    }

    private ColorFilter getTextEmojiColorFilter() {
        StaticLayout staticLayout = this.x.b;
        if (staticLayout != null) {
            return L(staticLayout.getPaint().getColor());
        }
        return null;
    }

    public static fo1 z(Context context, fe2 fe2Var, boolean z, h8c h8cVar) {
        switch (fe2Var.ordinal()) {
            case 13:
                return new ic2(h8cVar, context, z);
            case 14:
                return new ic2(h8cVar, context, z);
            case 15:
                return new ic2(h8cVar, context, z);
            case 16:
                return new jc2(h8cVar, context, z);
            case 17:
                ?? jc2Var = new jc2(h8cVar, context, z);
                jc2Var.I0 = -1;
                return jc2Var;
            case 18:
                return new jc2(h8cVar, context, z);
            case 19:
                return new jh2(h8cVar, context, z);
            case 20:
                return new kh2(h8cVar, context, z);
            default:
                return new fo1(h8cVar, context, z);
        }
    }

    public final void B(int r18, java.lang.CharSequence r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fo1.B(int, java.lang.CharSequence):void");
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
        pra praVar = this.x;
        if (praVar.a(getWidth(), getMeasuredWidth() / 2) && (M = M(cn.M(4.0f))) != null) {
            praVar.c(M, cn.M(15.0f));
        }
        if (!this.U) {
            this.T = ((ViewGroup) getParent()).getMeasuredHeight();
        }
        d0(0.0f, 0.0f);
        boolean z2 = this instanceof cu1;
        h8c h8cVar = this.p0;
        float f2 = 1.0f;
        if (z2 && !l8c.h1(h8cVar)) {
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
            int u0 = l8c.u0(i, h8cVar);
            Paint paint2 = this.m0;
            if (paint2 == null) {
                paint2 = new Paint(1);
                this.m0 = paint2;
            }
            paint2.setColor(u0);
            this.m0.setAlpha(rl4.f(f2, Color.alpha(u0)));
            O = this.m0;
        } else {
            O = O(f2, 1);
        }
        fi7 fi7Var = this.g0;
        if (fi7Var == null || !fi7Var.k2) {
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
            praVar.b(canvas, O, paint);
            paint3.setAlpha(alpha);
        }
        F(canvas, O, z);
    }

    public void I(Canvas canvas) {
        canvas.save();
        canvas.translate(this.M / 2.0f, getPaddingTop());
        ColorFilter textEmojiColorFilter = getTextEmojiColorFilter();
        pra praVar = this.x;
        praVar.getClass();
        canvas.save();
        canvas.translate(praVar.g, praVar.f);
        co.drawAnimatedEmojis(canvas, praVar.b, praVar.k, 0.0f, praVar.h, 0.0f, 0.0f, 0.0f, 1.0f, textEmojiColorFilter);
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
            fi7 fi7Var = this.g0;
            if (fi7Var != null && fi7Var.c6()) {
                qm9 qm9Var = this.d0;
                qm9Var.getClass();
                qm9Var.a = 1.0f;
                int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i < 0) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                eo1 eo1Var = this.A0;
                if (eo1Var.b) {
                    f2 = eo1Var.c;
                }
                if (z2) {
                    qm9Var.e(canvas2, f2);
                } else {
                    qm9Var.d(canvas2, f2, num);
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

    public CharSequence N(fi7 fi7Var) {
        return null;
    }

    public final Paint O(float f, int i) {
        Paint paint;
        float f2;
        float f3;
        do1 do1Var = this.f0;
        if (do1Var != null) {
            b73 b73Var = (b73) do1Var;
            if (i == 1) {
                pd8 pd8Var = ((lh7) b73Var.d).h;
                pd8Var.A0 = true;
                xo0 xo0Var = (xo0) b73Var.c;
                boolean z = pd8Var.G0;
                if (xo0Var.r != z) {
                    xo0Var.r = z;
                    if (xo0Var.i == 10) {
                        ColorMatrix colorMatrix = new ColorMatrix();
                        colorMatrix.setSaturation(1.6f);
                        if (xo0Var.r) {
                            f2 = 0.97f;
                        } else {
                            f2 = 0.92f;
                        }
                        cn.p2(colorMatrix, f2);
                        if (xo0Var.r) {
                            f3 = 0.12f;
                        } else {
                            f3 = -0.06f;
                        }
                        cn.h(colorMatrix, f3);
                        xo0Var.h.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                        xo0Var.g.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    }
                }
                paint = xo0Var.c(f);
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
        do1 do1Var = this.f0;
        Paint paint = null;
        if (do1Var != null) {
            b73 b73Var = (b73) do1Var;
            if (!"paintChatActionText".equals(str) && !"paintChatActionText2".equals(str)) {
                textPaint = null;
            } else {
                textPaint = (TextPaint) b73Var.b;
            }
            if (textPaint != null) {
                return textPaint;
            }
        }
        h8c h8cVar = this.p0;
        if (h8cVar != null) {
            paint = h8cVar.c(str);
        }
        if (paint != null) {
            return paint;
        }
        return l8c.W0(str);
    }

    public boolean R() {
        return false;
    }

    public final boolean T() {
        if (this.l0 < 0) {
            h8c h8cVar = this.p0;
            if (h8cVar != null) {
                if (h8cVar.g()) {
                    return true;
                }
                return false;
            } else if (l8c.X.e()) {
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
        co1 co1Var = this.o0;
        if (co1Var != null && co1Var.f()) {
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

    public final void Y(CharacterStyle characterStyle) {
        if (this.o0 != null && (characterStyle instanceof URLSpan)) {
            String url = ((URLSpan) characterStyle).getURL();
            if (url.startsWith("task")) {
                this.o0.p(this, this.g0.R1(), Integer.parseInt(url.substring(5)));
                return;
            }
            if (url.startsWith("topic")) {
                URLSpan uRLSpan = this.n;
                if (uRLSpan instanceof ltc) {
                    TLObject tLObject = ((ltc) uRLSpan).c;
                    if (tLObject instanceof TLRPC.TL_forumTopic) {
                        px4.m(this.o0.x(), -this.o0.a(), (TLRPC.TL_forumTopic) tLObject, 0);
                        return;
                    }
                    return;
                }
            }
            if (url.startsWith("invite")) {
                URLSpan uRLSpan2 = this.n;
                if (uRLSpan2 instanceof ltc) {
                    TLObject tLObject2 = ((ltc) uRLSpan2).c;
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
                m31.u(getContext(), url);
            } else {
                this.o0.q0(Long.parseLong(url));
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
                    u = xo6.M0(2131748128, "MessageScheduledUntilOnline");
                } else {
                    u = xo6.a0("MessageScheduledOn", null, 2131748164, xo6.u(i, false));
                }
            } else {
                u = xo6.u(i, false);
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
        co1 co1Var = this.o0;
        if (co1Var != null) {
            co1Var.K(this, reactionCount, z, f, f2);
        }
    }

    public void c0(fi7 fi7Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        TLRPC.TL_messageReactions tL_messageReactions;
        fo1 fo1Var;
        StaticLayout staticLayout;
        if (fi7Var != null) {
            if (this.g0 == fi7Var && (((staticLayout = this.x.b) == null || TextUtils.equals(staticLayout.getText(), fi7Var.v)) && ((this.b0 || fi7Var.C == null) && !z && !fi7Var.M1))) {
                return;
            }
            boolean z5 = g41.a;
            this.v0 = null;
            fi7 fi7Var2 = this.g0;
            boolean z6 = true;
            if (fi7Var2 != null && fi7Var2.m1 == fi7Var.m1) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                fi7Var.o1 = fi7Var2.o1;
            }
            this.g0 = fi7Var;
            fi7Var.M1 = false;
            if (fi7Var.C != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.b0 = z3;
            this.y = 0;
            if (z2 || fi7Var.H) {
                fi7Var.H = false;
                TLRPC.Message message = fi7Var.k;
                if (message != null && (tL_messageReactions = message.reactions) != null && tL_messageReactions.reactions_as_tags) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean c6 = fi7Var.c6();
                h8c h8cVar = this.p0;
                qm9 qm9Var = this.d0;
                if (c6) {
                    qm9Var.r(fi7Var, z4, h8cVar);
                } else {
                    qm9Var.r(null, false, h8cVar);
                }
            }
            if (fi7Var.J0 != -1) {
                anf.b(this, 0.02f, 1.2f);
                this.u0 = Math.max(cn.M(250.0f), ws5.a(fi7Var.v, (TextPaint) Q("paintChatActionText")));
                r99 X0 = aj1.X0(fi7Var.v);
                if (X0 != null) {
                    X0.g = this;
                }
            } else {
                setStateListAnimator(null);
                this.u0 = 0;
            }
            fe2 fe2Var = fi7Var.U;
            fe2 fe2Var2 = fe2.b;
            if (fe2Var == fe2Var2) {
                fe2Var2 = fe2.a(fi7Var);
            }
            if (fe2Var2 != getItemType()) {
                z6 = false;
            }
            this.i0 = z6;
            if (z6) {
                this.h0 = null;
            } else if (this.h0 != fi7Var && this.o0 != null) {
                this.h0 = fi7Var;
                post(new dl1(this, fi7Var, (byte) 4));
            }
            t(fi7Var, this.i0, z2);
            if (this.N && this.H && this.L && (this.I || this.J || this.K)) {
                this.O = cn.M(33.0f);
                bjc bjcVar = this.Q;
                if (bjcVar == null) {
                    fo1Var = this;
                    bjc bjcVar2 = new bjc(this.w, fo1Var, this.p0, this.c0, true);
                    fo1Var.Q = bjcVar2;
                    bjcVar2.t = new bo1(fo1Var, (byte) 0);
                    bjcVar = bjcVar2;
                } else {
                    fo1Var = this;
                }
                if (!bjcVar.e(fo1Var.g0)) {
                    fo1Var.Q.b();
                    fo1Var.Q = null;
                    fo1Var.O = 0;
                } else if (fo1Var.s0) {
                    fo1Var.Q.a();
                }
            } else {
                fo1Var = this;
                bjc bjcVar3 = fo1Var.Q;
                if (bjcVar3 != null) {
                    bjcVar3.b();
                    fo1Var.Q = null;
                }
                fo1Var.O = 0;
            }
            int paddingTop = fo1Var.getPaddingTop();
            int i = fo1Var.O;
            if (paddingTop != i) {
                fo1Var.setPadding(0, i, 0, 0);
            }
            px4.b(fi7Var);
            fo1Var.requestLayout();
        }
    }

    public final void d0(float f, float f2) {
        float f3 = this.S;
        this.c0.c(getMeasuredWidth(), this.T, (this.M / 2.0f) + f3 + f, this.R + getPaddingTop() + f2);
    }

    @Override
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.o1) {
            setSpoilersSuppressed(false);
        } else if (i == j38.r4) {
            invalidate();
        } else if (i == j38.n1) {
            setSpoilersSuppressed(true);
        }
    }

    public final void e0(float f, float f2, float f3, int i) {
        this.U = true;
        this.T = i;
        this.R = f;
        this.S = f2;
        this.q0 = f3;
        this.r0.setColor(or2.p(-16777216, (int) (f3 * 255.0f)));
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

    public xh7 getCurrentPosition() {
        return null;
    }

    public int getCustomDate() {
        return this.j0;
    }

    public co1 getDelegate() {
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

    public fe2 getItemType() {
        return fe2.b;
    }

    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    public int getLayoutWidth() {
        return this.y;
    }

    @Override
    public fi7 getMessageObject() {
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

    public qm9 getReactionsLayout() {
        return this.d0;
    }

    public h8c getResourcesProvider() {
        return this.p0;
    }

    @Override
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public int getTextBottom() {
        pra praVar = this.x;
        return praVar.f + praVar.d;
    }

    public int getTextHeight() {
        return this.x.d;
    }

    public TextPaint getTextLayoutPaint() {
        fi7 fi7Var = this.g0;
        if (fi7Var != null && fi7Var.t2) {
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

    public eo1 getTransitionParams() {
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
                cn.g3(new bo1(this, (byte) 1));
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
        co1 co1Var = this.o0;
        if (co1Var == null) {
            return false;
        }
        if (co1Var.Y0(this, this.V, this.W)) {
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
        co1 co1Var;
        super.onAttachedToWindow();
        this.s0 = true;
        if (this.f && (co1Var = this.o0) != null && !co1Var.f()) {
            z = true;
        } else {
            z = false;
        }
        pra praVar = this.x;
        praVar.k = co.update(0, praVar.a, z, praVar.k, praVar.b);
        j38.e().b(this, j38.r4);
        qm9 qm9Var = this.d0;
        ArrayList arrayList = qm9Var.s;
        qm9Var.D = true;
        for (int i = 0; i < arrayList.size(); i++) {
            ((nm9) arrayList.get(i)).a();
        }
        bjc bjcVar = this.Q;
        if (bjcVar != null) {
            bjcVar.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.s0 = false;
        this.a0 = false;
        pra praVar = this.x;
        co.release(praVar.a, praVar.k);
        j38.e().n(this, j38.r4);
        this.A0.a = false;
        this.d0.p();
        bjc bjcVar = this.Q;
        if (bjcVar != null) {
            bjcVar.b();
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
        pra praVar = this.x;
        StaticLayout staticLayout = praVar.b;
        if (staticLayout != null && staticLayout.getPaint() != getTextLayoutPaint()) {
            v();
        }
        co1 co1Var = this.o0;
        if (co1Var != null && !co1Var.f()) {
            z = false;
        } else {
            z = true;
        }
        ColorFilter textEmojiColorFilter = getTextEmojiColorFilter();
        ArrayList arrayList = praVar.h;
        if (praVar.b == null) {
            canvas2 = canvas;
        } else {
            canvas.save();
            canvas.translate(praVar.g, praVar.f);
            canvas.save();
            y8b.d(canvas, arrayList);
            praVar.b.draw(canvas);
            if (z) {
                canvas2 = canvas;
                co.drawAnimatedEmojis(canvas2, praVar.b, praVar.k, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, textEmojiColorFilter);
            } else {
                canvas2 = canvas;
            }
            canvas2.restore();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                y8b y8bVar = (y8b) obj;
                y8bVar.h(praVar.b.getPaint().getColor());
                y8bVar.draw(canvas2);
            }
            canvas2.restore();
        }
        J(canvas2, false);
        eo1 eo1Var = this.A0;
        eo1Var.a = true;
        eo1Var.d.d0.q();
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
        fi7 fi7Var = this.g0;
        if (TextUtils.isEmpty(this.k0) && fi7Var == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = this.v0;
        if (spannableStringBuilder == null) {
            if (!TextUtils.isEmpty(this.k0)) {
                charSequence = this.k0;
            } else {
                charSequence = fi7Var.v;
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
        fi7 fi7Var = this.g0;
        pra praVar = this.x;
        if (fi7Var == null && this.k0 == null) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), cn.M(14.0f) + this.O + praVar.d);
            return;
        }
        a0();
        int max = Math.max(cn.M(30.0f), View.MeasureSpec.getSize(i));
        if (this.y != max) {
            this.a0 = true;
            this.y = max;
            v();
        }
        if (fi7Var != null) {
            i3 = getCardExtraHeight();
        } else {
            i3 = 0;
        }
        int W = W();
        qm9 qm9Var = this.d0;
        if (W >= 0 && !qm9Var.p) {
            int M = cn.M(8.0f) + qm9Var.m;
            qm9Var.n = M;
            W += M;
        }
        if (this.g0 != null && !qm9Var.p) {
            int M2 = cn.M(8.0f) + qm9Var.m;
            qm9Var.n = M2;
            i3 += M2;
        }
        int i4 = this.O;
        if (W >= 0) {
            setMeasuredDimension(max, i4 + W);
        } else {
            setMeasuredDimension(max, cn.M(14.0f) + i4 + praVar.d + i3);
        }
        qm9Var.c = (getMeasuredHeight() - getPaddingTop()) - qm9Var.n;
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        TLRPC.Message message;
        boolean z;
        int i;
        int i2;
        TLRPC.Message message2;
        fi7 fi7Var = this.g0;
        this.V = motionEvent.getX() - (this.M / 2.0f);
        this.W = motionEvent.getY();
        float f = this.V;
        float y = motionEvent.getY() - getPaddingTop();
        pra praVar = this.x;
        boolean z2 = true;
        if (fi7Var == null) {
            if (this.t0 != null) {
                if (motionEvent.getAction() == 0) {
                    if (f >= praVar.n && f <= praVar.o) {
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
        bjc bjcVar = this.Q;
        if ((bjcVar != null && bjcVar.d(motionEvent, false)) || X(motionEvent, false) || this.d0.c(motionEvent) || X(motionEvent, true)) {
            return true;
        }
        if (motionEvent.getAction() == 0) {
            if (this.o0 != null && (message2 = fi7Var.k) != null && aec.g(message2.action, TLRPC.TL_messageActionSuggestedPostApproval.class, TLRPC.TL_messageActionSuggestedPostRefund.class, TLRPC.TL_messageActionSuggestedPostSuccess.class)) {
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
                    if (f < praVar.n || f > praVar.o) {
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
                v71 v71Var = this.e;
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3) {
                            this.r = false;
                            v71Var.c(false);
                        }
                    } else {
                        this.r = false;
                        z = true;
                    }
                } else {
                    this.r = false;
                    v71Var.c(false);
                    if (this.o0 != null && fi7Var.C != null && (message = fi7Var.k) != null && aec.g(message.action, TLRPC.TL_messageActionTodoAppendTasks.class, TLRPC.TL_messageActionTodoCompletions.class, TLRPC.TL_messageActionSuggestedPostApproval.class, TLRPC.TL_messageActionSuggestedPostRefund.class, TLRPC.TL_messageActionSuggestedPostSuccess.class)) {
                        this.o0.L(this, this.g0.R1());
                    }
                }
            }
            z = false;
        }
        if (!z && (motionEvent.getAction() == 0 || (this.n != null && motionEvent.getAction() == 1))) {
            StaticLayout staticLayout = praVar.b;
            int i3 = -1;
            if (staticLayout != null) {
                if (f >= praVar.e) {
                    float f2 = praVar.f;
                    if (y >= f2 && f <= i + praVar.c && y <= i2 + praVar.d) {
                        float f3 = f - praVar.g;
                        int lineForVertical = staticLayout.getLineForVertical((int) (y - f2));
                        float lineLeft = praVar.b.getLineLeft(lineForVertical);
                        if (f3 >= lineLeft && f3 <= praVar.b.getLineWidth(lineForVertical) + lineLeft) {
                            i3 = praVar.b.getOffsetForHorizontal(lineForVertical, f3);
                        }
                    }
                }
            }
            if (i3 >= 0) {
                CharSequence charSequence = fi7Var.v;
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
                                Y(uRLSpan2);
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

    public void setDelegate(co1 co1Var) {
        this.o0 = co1Var;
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

    public void setMessageObject(fi7 fi7Var) {
        c0(fi7Var, false);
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

    public void setPaintsOverride(do1 do1Var) {
        this.f0 = do1Var;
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
        pra praVar = this.x;
        praVar.j = z;
        ArrayList arrayList = praVar.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((y8b) obj).invalidateSelf();
        }
    }

    public final void v() {
        CharSequence charSequence;
        TLRPC.Message message;
        TLRPC.MessageAction messageAction;
        int i;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Chat N0;
        TLRPC.User user;
        String str;
        int i2;
        int i3;
        fi7 fi7Var = this.g0;
        SpannableStringBuilder spannableStringBuilder = "";
        if (fi7Var != null) {
            charSequence = N(fi7Var);
            if (charSequence == null) {
                boolean s3 = fi7Var.s3();
                int i4 = this.w;
                if (s3) {
                    charSequence = fi7Var.k.media.user_id != hwc.h(i4).e() ? kqb.e(new Object[0], 2131750796, true) : kqb.e(new Object[]{pq7.v1(i4).a2(Long.valueOf(fi7.E0(fi7Var.k))).first_name}, 2131750795, true);
                } else {
                    co1 co1Var = this.o0;
                    if (co1Var != null && co1Var.c() == 0 && fi7.P4(fi7Var)) {
                        TLRPC.TL_forumTopic g = pq7.v1(i4).m4.g(-fi7.E0(fi7Var.k), fi7.i2(i4, fi7Var.k, true, false));
                        int i5 = px4.a;
                        if (g != null) {
                            TLRPC.MessageAction messageAction2 = fi7Var.k.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionTopicCreate) {
                                charSequence = cn.K2(xo6.M0(2131743447, null), px4.j(g, null, null), "%s");
                            } else if (messageAction2 instanceof TLRPC.TL_messageActionTopicEdit) {
                                TLRPC.TL_messageActionTopicEdit tL_messageActionTopicEdit = (TLRPC.TL_messageActionTopicEdit) messageAction2;
                                long d1 = fi7Var.d1();
                                boolean D = km3.D(d1);
                                int i6 = fi7Var.K1;
                                if (D) {
                                    user = pq7.v1(i6).a2(Long.valueOf(d1));
                                    N0 = null;
                                } else {
                                    N0 = pq7.v1(i6).N0(Long.valueOf(-d1));
                                    user = null;
                                }
                                if (user != null) {
                                    str = j03.m(0, user.first_name, user.last_name);
                                } else if (N0 != null) {
                                    str = N0.title;
                                } else {
                                    str = null;
                                }
                                int i7 = tL_messageActionTopicEdit.flags;
                                if ((i7 & 8) != 0) {
                                    if (tL_messageActionTopicEdit.hidden) {
                                        i3 = 2131743465;
                                    } else {
                                        i3 = 2131743451;
                                    }
                                    charSequence = cn.K2(xo6.M0(i3, null), str, "%s");
                                } else if ((i7 & 4) != 0) {
                                    if (tL_messageActionTopicEdit.closed) {
                                        i2 = 2131743448;
                                    } else {
                                        i2 = 2131743443;
                                    }
                                    charSequence = cn.K2(cn.K2(xo6.M0(i2, null), px4.j(g, null, null), "%2$s"), str, "%1$s");
                                } else {
                                    int i8 = i7 & 1;
                                    int i9 = i7 & 2;
                                    if (i8 != 0) {
                                        if (i9 != 0) {
                                            TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                                            tL_forumTopic.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                                            tL_forumTopic.title = tL_messageActionTopicEdit.title;
                                            charSequence = cn.K2(cn.K2(xo6.M0(2131743444, null), px4.j(tL_forumTopic, null, null), "%2$s"), str, "%1$s");
                                        } else {
                                            charSequence = cn.K2(cn.K2(xo6.M0(2131743445, null), tL_messageActionTopicEdit.title, "%2$s"), str, "%1$s");
                                        }
                                    } else if (i9 != 0) {
                                        TLRPC.TL_forumTopic tL_forumTopic2 = new TLRPC.TL_forumTopic();
                                        tL_forumTopic2.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                                        tL_forumTopic2.title = "";
                                        charSequence = cn.K2(cn.K2(xo6.M0(2131743446, null), px4.j(tL_forumTopic2, null, null), "%2$s"), str, "%1$s");
                                    }
                                }
                            }
                        }
                        charSequence = null;
                    }
                }
            }
            if (charSequence == null) {
                TLRPC.Message message2 = fi7Var.k;
                if (message2 != null && (messageMedia = message2.media) != null && messageMedia.ttl_seconds != 0) {
                    if (messageMedia.photo != null) {
                        charSequence = xo6.M0(2131753900, null);
                    } else {
                        TLRPC.Document document = messageMedia.document;
                        if (!(document instanceof TLRPC.TL_documentEmpty) && (!(messageMedia instanceof TLRPC.TL_messageMediaDocument) || document != null)) {
                            charSequence = co.cloneSpans(fi7Var.v);
                        } else if (messageMedia.voice) {
                            charSequence = xo6.M0(2131753882, null);
                        } else if (messageMedia.round) {
                            charSequence = xo6.M0(2131753893, null);
                        } else {
                            charSequence = xo6.M0(2131753885, null);
                        }
                    }
                } else {
                    charSequence = co.cloneSpans(fi7Var.v);
                }
            }
        } else {
            charSequence = this.k0;
        }
        fi7 fi7Var2 = this.g0;
        if (fi7Var2 == null || !fi7Var2.k2) {
            spannableStringBuilder = charSequence;
        }
        if (fi7Var2 != null && (message = fi7Var2.k) != null && (messageAction = message.action) != null) {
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
                spannableStringBuilder2.setSpan(new pr2(i, 0), 0, 1, 33);
                spannableStringBuilder = spannableStringBuilder2;
            }
        }
        B(this.y, spannableStringBuilder);
        if (x()) {
            pra praVar = this.x;
            praVar.b = null;
            praVar.c = 0;
            praVar.d = 0;
            praVar.f = 0;
            praVar.m = true;
            Stack stack = praVar.i;
            ArrayList arrayList = praVar.h;
            stack.addAll(arrayList);
            arrayList.clear();
            co.release(praVar.a, praVar.k);
            praVar.k = null;
        }
        if (fi7Var != null) {
            u(spannableStringBuilder);
        }
        int M = cn.M(12.0f);
        qm9 qm9Var = this.d0;
        qm9Var.b = M;
        qm9Var.o(this.y - cn.M(24.0f), 1);
    }

    public boolean x() {
        return false;
    }

    public final boolean y(float f, int i) {
        qm9 qm9Var = this.d0;
        if (!qm9Var.H) {
            return false;
        }
        float y = getY() + qm9Var.c;
        if (y <= f || (y + qm9Var.m) - cn.M(16.0f) >= i) {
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

    public fo1(Context context) {
        this(null, context, false);
    }

    public void F(Canvas canvas, Paint paint, boolean z) {
    }

    public void t(fi7 fi7Var, boolean z, boolean z2) {
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
