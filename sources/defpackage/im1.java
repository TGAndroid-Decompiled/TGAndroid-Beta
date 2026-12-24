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
public class im1 extends rg0 implements tw7, mr5 {
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public int J;
    public boolean K;
    public int L;
    public boolean M;
    public dbc N;
    public float O;
    public float P;
    public int Q;
    public boolean R;
    public float S;
    public float T;
    public boolean U;
    public boolean V;
    public final wja W;
    public final wf9 a0;
    public boolean b0;
    public gm1 c0;
    public fc7 d0;
    public final b61 e;
    public fc7 e0;
    public final boolean f;
    public boolean f0;
    public int g0;
    public View h;
    public CharSequence h0;
    public int i0;
    public Paint j0;
    public boolean k0;
    public fm1 l0;
    public final k0c m0;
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
    public final xja x;
    public final hm1 x0;
    public int y;

    public im1(k0c k0cVar, Context context, boolean z) {
        super(context);
        this.e = new b61(this);
        this.w = znc.t0;
        this.x = new xja(this);
        this.M = true;
        wja wjaVar = new wja(null);
        this.W = wjaVar;
        this.a0 = new wf9(this, wjaVar);
        this.i0 = -1;
        this.k0 = false;
        this.o0 = new Paint(1);
        this.x0 = new hm1(this);
        this.f = z;
        this.m0 = k0cVar;
        wjaVar.b = k0cVar;
    }

    public static im1 B(Context context, ac2 ac2Var, boolean z, k0c k0cVar) {
        switch (ac2Var.ordinal()) {
            case 13:
                return new da2(k0cVar, context, z);
            case 14:
                return new da2(k0cVar, context, z);
            case 15:
                return new da2(k0cVar, context, z);
            case 16:
                return new ea2(k0cVar, context, z);
            case 17:
                ?? ea2Var = new ea2(k0cVar, context, z);
                ea2Var.F0 = -1;
                return ea2Var;
            case 18:
                return new ea2(k0cVar, context, z);
            case 19:
                return new df2(k0cVar, context, z);
            case 20:
                return new ef2(k0cVar, context, z);
            default:
                return new im1(k0cVar, context, z);
        }
    }

    private ColorFilter getTextEmojiColorFilter() {
        StaticLayout staticLayout = this.x.b;
        if (staticLayout != null) {
            return O(staticLayout.getPaint().getColor());
        }
        return null;
    }

    public final boolean A(float f, int i) {
        wf9 wf9Var = this.a0;
        if (!wf9Var.H) {
            return false;
        }
        float y = getY() + wf9Var.c;
        if (y <= f || (y + wf9Var.m) - bm.M(16.0f) >= i) {
            return false;
        }
        return true;
    }

    public final void D(int r18, java.lang.CharSequence r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.im1.D(int, java.lang.CharSequence):void");
    }

    public StaticLayout E(int i, TextPaint textPaint, CharSequence charSequence) {
        return new StaticLayout(charSequence, textPaint, i, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
    }

    public final void F(Canvas canvas, boolean z) {
        float f;
        Paint R;
        Paint paint;
        RectF P;
        if (this.f) {
            if (!V() || z) {
                if (!V() && z) {
                    return;
                }
            } else {
                return;
            }
        }
        xja xjaVar = this.x;
        if (xjaVar.a(getWidth(), getMeasuredWidth() / 2) && (P = P(bm.M(4.0f))) != null) {
            xjaVar.c(P, bm.M(15.0f));
        }
        if (!this.R) {
            this.Q = ((ViewGroup) getParent()).getMeasuredHeight();
        }
        e0(0.0f, 0.0f);
        boolean z2 = this instanceof gs1;
        k0c k0cVar = this.m0;
        float f2 = 1.0f;
        if (z2 && !p0c.g1(k0cVar)) {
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
            int u0 = p0c.u0(i, k0cVar);
            Paint paint2 = this.j0;
            if (paint2 == null) {
                paint2 = new Paint(1);
                this.j0 = paint2;
            }
            paint2.setColor(u0);
            this.j0.setAlpha(ho4.d(f2, Color.alpha(u0)));
            R = this.j0;
        } else {
            R = R(f2, 1);
        }
        fc7 fc7Var = this.d0;
        if (fc7Var == null || !fc7Var.k2) {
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
            xjaVar.b(canvas, R, paint);
            paint3.setAlpha(alpha);
        }
        I(canvas, R, z);
    }

    public void K(Canvas canvas) {
        canvas.save();
        canvas.translate(this.J / 2.0f, getPaddingTop());
        ColorFilter textEmojiColorFilter = getTextEmojiColorFilter();
        xja xjaVar = this.x;
        xjaVar.getClass();
        canvas.save();
        canvas.translate(xjaVar.g, xjaVar.f);
        bn.drawAnimatedEmojis(canvas, xjaVar.b, xjaVar.k, 0.0f, xjaVar.h, 0.0f, 0.0f, 0.0f, 1.0f, textEmojiColorFilter);
        canvas.restore();
        J(canvas);
        canvas.restore();
        if (this.N != null) {
            float f = this.P;
            float f2 = this.O;
            this.W.c(getMeasuredWidth(), this.Q, f, f2);
            this.N.c(canvas, getWidth(), this.J, 0.0f, 1.0f, getAlpha(), this.M);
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
            e0(0.0f, 0.0f);
            fc7 fc7Var = this.d0;
            if (fc7Var != null && fc7Var.a6()) {
                wf9 wf9Var = this.a0;
                wf9Var.getClass();
                wf9Var.a = 1.0f;
                int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i < 0) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                hm1 hm1Var = this.x0;
                if (hm1Var.b) {
                    f2 = hm1Var.c;
                }
                if (z2) {
                    wf9Var.e(canvas2, f2);
                } else {
                    wf9Var.d(canvas2, f2, num);
                }
                if (i < 0) {
                    canvas2.restore();
                }
            }
        }
    }

    public final ColorFilter O(int i) {
        PorterDuffColorFilter porterDuffColorFilter;
        if (i == this.w0 && (porterDuffColorFilter = this.v0) != null) {
            return porterDuffColorFilter;
        }
        this.w0 = i;
        PorterDuffColorFilter porterDuffColorFilter2 = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        this.v0 = porterDuffColorFilter2;
        return porterDuffColorFilter2;
    }

    public RectF P(int i) {
        return null;
    }

    public CharSequence Q(fc7 fc7Var) {
        return null;
    }

    public final Paint R(float f, int i) {
        Paint paint;
        float f2;
        float f3;
        gm1 gm1Var = this.c0;
        if (gm1Var != null) {
            ue3 ue3Var = (ue3) gm1Var;
            if (i == 1) {
                c78 c78Var = ((lb7) ue3Var.d).h;
                c78Var.x0 = true;
                en0 en0Var = (en0) ue3Var.c;
                boolean z = c78Var.D0;
                if (en0Var.r != z) {
                    en0Var.r = z;
                    if (en0Var.i == 10) {
                        ColorMatrix colorMatrix = new ColorMatrix();
                        colorMatrix.setSaturation(1.6f);
                        if (en0Var.r) {
                            f2 = 0.97f;
                        } else {
                            f2 = 0.92f;
                        }
                        bm.p2(colorMatrix, f2);
                        if (en0Var.r) {
                            f3 = 0.12f;
                        } else {
                            f3 = -0.06f;
                        }
                        bm.h(colorMatrix, f3);
                        en0Var.h.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                        en0Var.g.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                    }
                }
                paint = en0Var.c(f);
            } else {
                paint = null;
            }
            if (paint != null) {
                return paint;
            }
        }
        return this.W.b(f, i);
    }

    public final Paint T(String str) {
        TextPaint textPaint;
        gm1 gm1Var = this.c0;
        Paint paint = null;
        if (gm1Var != null) {
            ue3 ue3Var = (ue3) gm1Var;
            if (!"paintChatActionText".equals(str) && !"paintChatActionText2".equals(str)) {
                textPaint = null;
            } else {
                textPaint = (TextPaint) ue3Var.b;
            }
            if (textPaint != null) {
                return textPaint;
            }
        }
        k0c k0cVar = this.m0;
        if (k0cVar != null) {
            paint = k0cVar.c(str);
        }
        if (paint != null) {
            return paint;
        }
        return p0c.V0(str);
    }

    public boolean U() {
        return false;
    }

    public final boolean V() {
        if (this.i0 < 0) {
            k0c k0cVar = this.m0;
            if (k0cVar != null) {
                if (k0cVar.g()) {
                    return true;
                }
                return false;
            } else if (p0c.X.e()) {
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
        if (this.t0 && getParent() != null) {
            View view2 = (View) getParent();
            if (view2.getParent() != null) {
                view2.invalidate();
                ((View) view2.getParent()).invalidate();
            }
        }
    }

    public final void X() {
        fm1 fm1Var = this.l0;
        if (fm1Var != null && fm1Var.i()) {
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
        if (this.l0 != null && (characterStyle instanceof URLSpan)) {
            String url = ((URLSpan) characterStyle).getURL();
            if (url.startsWith("task")) {
                this.l0.m(this, this.d0.R1(), Integer.parseInt(url.substring(5)));
                return;
            }
            if (url.startsWith("topic")) {
                URLSpan uRLSpan = this.n;
                if (uRLSpan instanceof clc) {
                    TLObject tLObject = ((clc) uRLSpan).c;
                    if (tLObject instanceof TLRPC.TL_forumTopic) {
                        ps4.m(this.l0.q(), -this.l0.a(), (TLRPC.TL_forumTopic) tLObject, 0);
                        return;
                    }
                    return;
                }
            }
            if (url.startsWith("invite")) {
                URLSpan uRLSpan2 = this.n;
                if (uRLSpan2 instanceof clc) {
                    TLObject tLObject2 = ((clc) uRLSpan2).c;
                    if (tLObject2 instanceof TLRPC.TL_chatInviteExported) {
                        this.l0.s((TLRPC.TL_chatInviteExported) tLObject2);
                        return;
                    }
                    return;
                }
            }
            if (url.startsWith("game")) {
                this.l0.v(this, this.d0.R1());
            } else if (url.startsWith("http")) {
                s11.u(getContext(), url);
            } else {
                this.l0.y(Long.parseLong(url));
            }
        }
    }

    public final void c0(int i, boolean z, boolean z2) {
        String u;
        int i2 = this.g0;
        if (i2 != i && i2 / 3600 != i / 3600) {
            if (z) {
                if (i == 2147483646) {
                    u = wi6.M0(2131748161, "MessageScheduledUntilOnline");
                } else {
                    u = wi6.a0("MessageScheduledOn", null, 2131748197, wi6.u(i, false));
                }
            } else {
                u = wi6.u(i, false);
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

    @Override
    public final void d(TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        fm1 fm1Var = this.l0;
        if (fm1Var != null) {
            fm1Var.u(this, reactionCount, z, f, f2);
        }
    }

    public void d0(fc7 fc7Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        TLRPC.TL_messageReactions tL_messageReactions;
        im1 im1Var;
        StaticLayout staticLayout;
        if (fc7Var != null) {
            if (this.d0 == fc7Var && (((staticLayout = this.x.b) == null || TextUtils.equals(staticLayout.getText(), fc7Var.v)) && ((this.V || fc7Var.C == null) && !z && !fc7Var.M1))) {
                return;
            }
            boolean z5 = l21.a;
            this.s0 = null;
            fc7 fc7Var2 = this.d0;
            boolean z6 = true;
            if (fc7Var2 != null && fc7Var2.m1 == fc7Var.m1) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                fc7Var.o1 = fc7Var2.o1;
            }
            this.d0 = fc7Var;
            fc7Var.M1 = false;
            if (fc7Var.C != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.V = z3;
            this.y = 0;
            if (z2 || fc7Var.H) {
                fc7Var.H = false;
                TLRPC.Message message = fc7Var.k;
                if (message != null && (tL_messageReactions = message.reactions) != null && tL_messageReactions.reactions_as_tags) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean a6 = fc7Var.a6();
                k0c k0cVar = this.m0;
                wf9 wf9Var = this.a0;
                if (a6) {
                    wf9Var.r(fc7Var, z4, k0cVar);
                } else {
                    wf9Var.r(null, false, k0cVar);
                }
            }
            if (fc7Var.J0 != -1) {
                cdf.b(this, 0.02f, 1.2f);
                this.r0 = Math.max(bm.M(250.0f), in5.a(fc7Var.v, (TextPaint) T("paintChatActionText")));
                z29 Q0 = fh1.Q0(fc7Var.v);
                if (Q0 != null) {
                    Q0.g = this;
                }
            } else {
                setStateListAnimator(null);
                this.r0 = 0;
            }
            ac2 ac2Var = fc7Var.U;
            ac2 ac2Var2 = ac2.b;
            if (ac2Var == ac2Var2) {
                ac2Var2 = ac2.a(fc7Var);
            }
            if (ac2Var2 != getItemType()) {
                z6 = false;
            }
            this.f0 = z6;
            if (z6) {
                this.e0 = null;
            } else if (this.e0 != fc7Var && this.l0 != null) {
                this.e0 = fc7Var;
                post(new ek1(this, fc7Var, (byte) 2));
            }
            u(fc7Var, this.f0, z2);
            if (this.K && this.E && this.I && (this.F || this.G || this.H)) {
                this.L = bm.M(33.0f);
                dbc dbcVar = this.N;
                if (dbcVar == null) {
                    im1Var = this;
                    dbc dbcVar2 = new dbc(this.w, im1Var, this.m0, this.W, true);
                    im1Var.N = dbcVar2;
                    dbcVar2.t = new em1(im1Var, (byte) 0);
                    dbcVar = dbcVar2;
                } else {
                    im1Var = this;
                }
                if (!dbcVar.e(im1Var.d0)) {
                    im1Var.N.b();
                    im1Var.N = null;
                    im1Var.L = 0;
                } else if (im1Var.p0) {
                    im1Var.N.a();
                }
            } else {
                im1Var = this;
                dbc dbcVar3 = im1Var.N;
                if (dbcVar3 != null) {
                    dbcVar3.b();
                    im1Var.N = null;
                }
                im1Var.L = 0;
            }
            int paddingTop = im1Var.getPaddingTop();
            int i = im1Var.L;
            if (paddingTop != i) {
                im1Var.setPadding(0, i, 0, 0);
            }
            ps4.b(fc7Var);
            im1Var.requestLayout();
        }
    }

    public void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.o1) {
            setSpoilersSuppressed(false);
        } else if (i == xw7.q4) {
            invalidate();
        } else if (i == xw7.n1) {
            setSpoilersSuppressed(true);
        }
    }

    public final void e0(float f, float f2) {
        float f3 = this.P;
        this.W.c(getMeasuredWidth(), this.Q, (this.J / 2.0f) + f3 + f, this.O + getPaddingTop() + f2);
    }

    public final void f0(float f, float f2, float f3, int i) {
        this.R = true;
        this.Q = i;
        this.O = f;
        this.P = f2;
        this.n0 = f3;
        this.o0.setColor(fp2.p(-16777216, (int) (f3 * 255.0f)));
        invalidate();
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

    public xb7 getCurrentPosition() {
        return null;
    }

    public int getCustomDate() {
        return this.g0;
    }

    public fm1 getDelegate() {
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

    public ac2 getItemType() {
        return ac2.b;
    }

    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    public int getLayoutWidth() {
        return this.y;
    }

    @Override
    public fc7 getMessageObject() {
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

    public wf9 getReactionsLayout() {
        return this.a0;
    }

    public k0c getResourcesProvider() {
        return this.m0;
    }

    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public int getTextBottom() {
        xja xjaVar = this.x;
        return xjaVar.f + xjaVar.d;
    }

    public int getTextHeight() {
        return this.x.d;
    }

    public TextPaint getTextLayoutPaint() {
        fc7 fc7Var = this.d0;
        if (fc7Var != null && fc7Var.t2) {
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

    public hm1 getTransitionParams() {
        return this.x0;
    }

    public boolean h0() {
        return false;
    }

    @Override
    public final boolean i() {
        return false;
    }

    public final void i0(boolean z) {
        if (getMeasuredWidth() != 0) {
            D(getMeasuredWidth(), this.h0);
            invalidate();
        }
        if (!this.U) {
            if (z) {
                bm.g3(new em1(this, (byte) 1));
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
    public void onAttachedToWindow() {
        boolean z;
        fm1 fm1Var;
        super.onAttachedToWindow();
        this.p0 = true;
        if (this.f && (fm1Var = this.l0) != null && !fm1Var.i()) {
            z = true;
        } else {
            z = false;
        }
        xja xjaVar = this.x;
        xjaVar.k = bn.update(0, xjaVar.a, z, xjaVar.k, xjaVar.b);
        xw7.e().b(this, xw7.q4);
        wf9 wf9Var = this.a0;
        ArrayList arrayList = wf9Var.s;
        wf9Var.D = true;
        for (int i = 0; i < arrayList.size(); i++) {
            ((tf9) arrayList.get(i)).a();
        }
        dbc dbcVar = this.N;
        if (dbcVar != null) {
            dbcVar.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.p0 = false;
        this.U = false;
        xja xjaVar = this.x;
        bn.release(xjaVar.a, xjaVar.k);
        xw7.e().n(this, xw7.q4);
        this.x0.a = false;
        this.a0.p();
        dbc dbcVar = this.N;
        if (dbcVar != null) {
            dbcVar.b();
        }
    }

    @Override
    public void onDraw(Canvas canvas) {
        boolean z;
        Canvas canvas2;
        canvas.save();
        canvas.translate(this.J / 2.0f, getPaddingTop());
        F(canvas, false);
        H(canvas);
        xja xjaVar = this.x;
        StaticLayout staticLayout = xjaVar.b;
        if (staticLayout != null && staticLayout.getPaint() != getTextLayoutPaint()) {
            x();
        }
        fm1 fm1Var = this.l0;
        if (fm1Var != null && !fm1Var.i()) {
            z = false;
        } else {
            z = true;
        }
        ColorFilter textEmojiColorFilter = getTextEmojiColorFilter();
        ArrayList arrayList = xjaVar.h;
        if (xjaVar.b == null) {
            canvas2 = canvas;
        } else {
            canvas.save();
            canvas.translate(xjaVar.g, xjaVar.f);
            canvas.save();
            d1b.d(canvas, arrayList);
            xjaVar.b.draw(canvas);
            if (z) {
                canvas2 = canvas;
                bn.drawAnimatedEmojis(canvas2, xjaVar.b, xjaVar.k, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, textEmojiColorFilter);
            } else {
                canvas2 = canvas;
            }
            canvas2.restore();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                d1b d1bVar = (d1b) obj;
                d1bVar.h(xjaVar.b.getPaint().getColor());
                d1bVar.draw(canvas2);
            }
            canvas2.restore();
        }
        L(canvas2, false);
        hm1 hm1Var = this.x0;
        hm1Var.a = true;
        hm1Var.d.a0.q();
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
        fc7 fc7Var = this.d0;
        if (TextUtils.isEmpty(this.h0) && fc7Var == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = this.s0;
        if (spannableStringBuilder == null) {
            if (!TextUtils.isEmpty(this.h0)) {
                charSequence = this.h0;
            } else {
                charSequence = fc7Var.v;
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
        fc7 fc7Var = this.d0;
        xja xjaVar = this.x;
        if (fc7Var == null && this.h0 == null) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(14.0f) + this.L + xjaVar.d);
            return;
        }
        b0();
        int max = Math.max(bm.M(30.0f), View.MeasureSpec.getSize(i));
        if (this.y != max) {
            this.U = true;
            this.y = max;
            x();
        }
        if (fc7Var != null) {
            i3 = getCardExtraHeight();
        } else {
            i3 = 0;
        }
        int Y = Y();
        wf9 wf9Var = this.a0;
        if (Y >= 0 && !wf9Var.p) {
            int M = bm.M(8.0f) + wf9Var.m;
            wf9Var.n = M;
            Y += M;
        }
        if (this.d0 != null && !wf9Var.p) {
            int M2 = bm.M(8.0f) + wf9Var.m;
            wf9Var.n = M2;
            i3 += M2;
        }
        int i4 = this.L;
        if (Y >= 0) {
            setMeasuredDimension(max, i4 + Y);
        } else {
            setMeasuredDimension(max, bm.M(14.0f) + i4 + xjaVar.d + i3);
        }
        wf9Var.c = (getMeasuredHeight() - getPaddingTop()) - wf9Var.n;
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        TLRPC.Message message;
        boolean z;
        int i;
        int i2;
        TLRPC.Message message2;
        fc7 fc7Var = this.d0;
        this.S = motionEvent.getX() - (this.J / 2.0f);
        this.T = motionEvent.getY();
        float f = this.S;
        float y = motionEvent.getY() - getPaddingTop();
        xja xjaVar = this.x;
        boolean z2 = true;
        if (fc7Var == null) {
            if (this.q0 != null) {
                if (motionEvent.getAction() == 0) {
                    if (f >= xjaVar.n && f <= xjaVar.o) {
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
        dbc dbcVar = this.N;
        if ((dbcVar != null && dbcVar.d(motionEvent, false)) || Z(motionEvent, false) || this.a0.c(motionEvent) || Z(motionEvent, true)) {
            return true;
        }
        if (motionEvent.getAction() == 0) {
            if (this.l0 != null && (message2 = fc7Var.k) != null && c6c.g(message2.action, TLRPC.TL_messageActionSuggestedPostApproval.class, TLRPC.TL_messageActionSuggestedPostRefund.class, TLRPC.TL_messageActionSuggestedPostSuccess.class)) {
                this.r = true;
                t();
                z = true;
            }
            z = false;
        } else {
            if (motionEvent.getAction() != 2) {
                n();
            }
            if (this.s) {
                if (motionEvent.getAction() == 2) {
                    if (f < xjaVar.n || f > xjaVar.o) {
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
                b61 b61Var = this.e;
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3) {
                            this.r = false;
                            b61Var.c(false);
                        }
                    } else {
                        this.r = false;
                        z = true;
                    }
                } else {
                    this.r = false;
                    b61Var.c(false);
                    if (this.l0 != null && fc7Var.C != null && (message = fc7Var.k) != null && c6c.g(message.action, TLRPC.TL_messageActionTodoAppendTasks.class, TLRPC.TL_messageActionTodoCompletions.class, TLRPC.TL_messageActionSuggestedPostApproval.class, TLRPC.TL_messageActionSuggestedPostRefund.class, TLRPC.TL_messageActionSuggestedPostSuccess.class)) {
                        this.l0.v(this, this.d0.R1());
                    }
                }
            }
            z = false;
        }
        if (!z && (motionEvent.getAction() == 0 || (this.n != null && motionEvent.getAction() == 1))) {
            StaticLayout staticLayout = xjaVar.b;
            int i3 = -1;
            if (staticLayout != null) {
                if (f >= xjaVar.e) {
                    float f2 = xjaVar.f;
                    if (y >= f2 && f <= i + xjaVar.c && y <= i2 + xjaVar.d) {
                        float f3 = f - xjaVar.g;
                        int lineForVertical = staticLayout.getLineForVertical((int) (y - f2));
                        float lineLeft = xjaVar.b.getLineLeft(lineForVertical);
                        if (f3 >= lineLeft && f3 <= xjaVar.b.getLineWidth(lineForVertical) + lineLeft) {
                            i3 = xjaVar.b.getOffsetForHorizontal(lineForVertical, f3);
                        }
                    }
                }
            }
            if (i3 >= 0) {
                CharSequence charSequence = fc7Var.v;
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
        fm1 fm1Var = this.l0;
        if (fm1Var == null) {
            return false;
        }
        if (fm1Var.R(this, this.S, this.T)) {
            return true;
        }
        MotionEvent obtain = MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0);
        onTouchEvent(obtain);
        obtain.recycle();
        return false;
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

    public void setDelegate(fm1 fm1Var) {
        this.l0 = fm1Var;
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

    public void setMessageObject(fc7 fc7Var) {
        d0(fc7Var, false);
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

    public void setPaintsOverride(gm1 gm1Var) {
        this.c0 = gm1Var;
    }

    public void setScrimReaction(Integer num) {
        this.a0.z = num;
    }

    public void setShowTopic(boolean z) {
        if (this.M != z) {
            this.M = z;
            X();
            invalidate();
        }
    }

    public void setSpoilersSuppressed(boolean z) {
        xja xjaVar = this.x;
        xjaVar.j = z;
        ArrayList arrayList = xjaVar.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((d1b) obj).invalidateSelf();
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
        fc7 fc7Var = this.d0;
        SpannableStringBuilder spannableStringBuilder = "";
        if (fc7Var != null) {
            charSequence = Q(fc7Var);
            if (charSequence == null) {
                boolean q3 = fc7Var.q3();
                int i4 = this.w;
                if (q3) {
                    charSequence = fc7Var.k.media.user_id != znc.h(i4).e() ? oib.e(new Object[0], 2131750829, true) : oib.e(new Object[]{pk7.u1(i4).Z1(Long.valueOf(fc7.E0(fc7Var.k))).first_name}, 2131750828, true);
                } else {
                    fm1 fm1Var = this.l0;
                    if (fm1Var != null && fm1Var.c() == 0 && fc7.N4(fc7Var)) {
                        TLRPC.TL_forumTopic g = pk7.u1(i4).j4.g(-fc7.E0(fc7Var.k), fc7.f2(i4, fc7Var.k, true, false));
                        int i5 = ps4.a;
                        if (g != null) {
                            TLRPC.MessageAction messageAction2 = fc7Var.k.action;
                            if (messageAction2 instanceof TLRPC.TL_messageActionTopicCreate) {
                                charSequence = bm.K2(wi6.M0(2131743478, null), ps4.j(g, null, null), "%s");
                            } else if (messageAction2 instanceof TLRPC.TL_messageActionTopicEdit) {
                                TLRPC.TL_messageActionTopicEdit tL_messageActionTopicEdit = (TLRPC.TL_messageActionTopicEdit) messageAction2;
                                long d1 = fc7Var.d1();
                                boolean D = qi3.D(d1);
                                int i6 = fc7Var.K1;
                                if (D) {
                                    user = pk7.u1(i6).Z1(Long.valueOf(d1));
                                    M0 = null;
                                } else {
                                    M0 = pk7.u1(i6).M0(Long.valueOf(-d1));
                                    user = null;
                                }
                                if (user != null) {
                                    str = yx2.m(0, user.first_name, user.last_name);
                                } else if (M0 != null) {
                                    str = M0.title;
                                } else {
                                    str = null;
                                }
                                int i7 = tL_messageActionTopicEdit.flags;
                                if ((i7 & 8) != 0) {
                                    if (tL_messageActionTopicEdit.hidden) {
                                        i3 = 2131743496;
                                    } else {
                                        i3 = 2131743482;
                                    }
                                    charSequence = bm.K2(wi6.M0(i3, null), str, "%s");
                                } else if ((i7 & 4) != 0) {
                                    if (tL_messageActionTopicEdit.closed) {
                                        i2 = 2131743479;
                                    } else {
                                        i2 = 2131743474;
                                    }
                                    charSequence = bm.K2(bm.K2(wi6.M0(i2, null), ps4.j(g, null, null), "%2$s"), str, "%1$s");
                                } else {
                                    int i8 = i7 & 1;
                                    int i9 = i7 & 2;
                                    if (i8 != 0) {
                                        if (i9 != 0) {
                                            TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                                            tL_forumTopic.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                                            tL_forumTopic.title = tL_messageActionTopicEdit.title;
                                            charSequence = bm.K2(bm.K2(wi6.M0(2131743475, null), ps4.j(tL_forumTopic, null, null), "%2$s"), str, "%1$s");
                                        } else {
                                            charSequence = bm.K2(bm.K2(wi6.M0(2131743476, null), tL_messageActionTopicEdit.title, "%2$s"), str, "%1$s");
                                        }
                                    } else if (i9 != 0) {
                                        TLRPC.TL_forumTopic tL_forumTopic2 = new TLRPC.TL_forumTopic();
                                        tL_forumTopic2.icon_emoji_id = tL_messageActionTopicEdit.icon_emoji_id;
                                        tL_forumTopic2.title = "";
                                        charSequence = bm.K2(bm.K2(wi6.M0(2131743477, null), ps4.j(tL_forumTopic2, null, null), "%2$s"), str, "%1$s");
                                    }
                                }
                            }
                        }
                        charSequence = null;
                    }
                }
            }
            if (charSequence == null) {
                TLRPC.Message message2 = fc7Var.k;
                if (message2 != null && (messageMedia = message2.media) != null && messageMedia.ttl_seconds != 0) {
                    if (messageMedia.photo != null) {
                        charSequence = wi6.M0(2131753932, null);
                    } else {
                        TLRPC.Document document = messageMedia.document;
                        if (!(document instanceof TLRPC.TL_documentEmpty) && (!(messageMedia instanceof TLRPC.TL_messageMediaDocument) || document != null)) {
                            charSequence = bn.cloneSpans(fc7Var.v);
                        } else if (messageMedia.voice) {
                            charSequence = wi6.M0(2131753914, null);
                        } else if (messageMedia.round) {
                            charSequence = wi6.M0(2131753925, null);
                        } else {
                            charSequence = wi6.M0(2131753917, null);
                        }
                    }
                } else {
                    charSequence = bn.cloneSpans(fc7Var.v);
                }
            }
        } else {
            charSequence = this.h0;
        }
        fc7 fc7Var2 = this.d0;
        if (fc7Var2 == null || !fc7Var2.k2) {
            spannableStringBuilder = charSequence;
        }
        if (fc7Var2 != null && (message = fc7Var2.k) != null && (messageAction = message.action) != null) {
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
                spannableStringBuilder2.setSpan(new gp2(i, 0), 0, 1, 33);
                spannableStringBuilder = spannableStringBuilder2;
            }
        }
        D(this.y, spannableStringBuilder);
        if (z()) {
            xja xjaVar = this.x;
            xjaVar.b = null;
            xjaVar.c = 0;
            xjaVar.d = 0;
            xjaVar.f = 0;
            xjaVar.m = true;
            Stack stack = xjaVar.i;
            ArrayList arrayList = xjaVar.h;
            stack.addAll(arrayList);
            arrayList.clear();
            bn.release(xjaVar.a, xjaVar.k);
            xjaVar.k = null;
        }
        if (fc7Var != null) {
            v(spannableStringBuilder);
        }
        int M = bm.M(12.0f);
        wf9 wf9Var = this.a0;
        wf9Var.b = M;
        wf9Var.o(this.y - bm.M(24.0f), 1);
    }

    public boolean z() {
        return false;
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

    public void H(Canvas canvas) {
    }

    public void J(Canvas canvas) {
    }

    public int S(int i) {
        return i;
    }

    public void v(CharSequence charSequence) {
    }

    @Override
    public final void b(boolean z, boolean z2) {
    }

    public im1(Context context) {
        this(null, context, false);
    }

    public void I(Canvas canvas, Paint paint, boolean z) {
    }

    public void u(fc7 fc7Var, boolean z, boolean z2) {
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
