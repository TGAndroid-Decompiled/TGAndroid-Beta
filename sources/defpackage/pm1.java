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
public class pm1 extends hh0 implements ax7, er5 {
    public final om1 A0;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public int M;
    public boolean N;
    public int O;
    public boolean P;
    public hwe Q;
    public float R;
    public float S;
    public int T;
    public boolean U;
    public float V;
    public float W;
    public boolean a0;
    public boolean b0;
    public final xia c0;
    public final bf9 d0;
    public final m61 e;
    public boolean e0;
    public final boolean f;
    public nm1 f0;
    public dc7 g0;
    public View h;
    public dc7 h0;
    public boolean i0;
    public int j0;
    public CharSequence k0;
    public int l0;
    public Paint m0;
    public URLSpan n;
    public boolean n0;
    public mm1 o0;
    public final ule p0;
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
    public final yia x;
    public Runnable x0;
    public int y;
    public PorterDuffColorFilter y0;
    public int z0;

    public pm1(ule uleVar, Context context, boolean z) {
        super(context);
        this.e = new m61(this);
        this.w = t9f.w0;
        this.x = new yia(this);
        this.P = true;
        xia xiaVar = new xia(null);
        this.c0 = xiaVar;
        this.d0 = new bf9(this, xiaVar);
        this.l0 = -1;
        this.n0 = false;
        this.r0 = new Paint(1);
        this.A0 = new om1(this);
        this.f = z;
        this.p0 = uleVar;
        xiaVar.b = uleVar;
    }

    private ColorFilter getTextEmojiColorFilter() {
        StaticLayout staticLayout = this.x.b;
        if (staticLayout != null) {
            return N(staticLayout.getPaint().getColor());
        }
        return null;
    }

    public static pm1 z(Context context, vb2 vb2Var, boolean z, ule uleVar) {
        switch (vb2Var.ordinal()) {
            case 13:
                return new z92(uleVar, context, z);
            case 14:
                return new z92(uleVar, context, z);
            case 15:
                return new z92(uleVar, context, z);
            case 16:
                return new aa2(uleVar, context, z);
            case 17:
                ?? aa2Var = new aa2(uleVar, context, z);
                aa2Var.I0 = -1;
                return aa2Var;
            case 18:
                return new aa2(uleVar, context, z);
            case 19:
                return new se2(uleVar, context, z);
            case 20:
                return new te2(uleVar, context, z);
            default:
                return new pm1(uleVar, context, z);
        }
    }

    public final void B(int r18, java.lang.CharSequence r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pm1.B(int, java.lang.CharSequence):void");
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
            if (!W() || z) {
                if (!W() && z) {
                    return;
                }
            } else {
                return;
            }
        }
        yia yiaVar = this.x;
        if (yiaVar.a(getWidth(), getMeasuredWidth() / 2) && (O = O(nm.M(4.0f))) != null) {
            yiaVar.c(O, nm.M(15.0f));
        }
        if (!this.U) {
            this.T = ((ViewGroup) getParent()).getMeasuredHeight();
        }
        f0(0.0f, 0.0f);
        boolean z2 = this instanceof ks1;
        ule uleVar = this.p0;
        float f2 = 1.0f;
        if (z2 && !yle.h1(uleVar)) {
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
            int u0 = yle.u0(i, uleVar);
            Paint paint2 = this.m0;
            if (paint2 == null) {
                paint2 = new Paint(1);
                this.m0 = paint2;
            }
            paint2.setColor(u0);
            this.m0.setAlpha(sh4.f(f2, Color.alpha(u0)));
            Q = this.m0;
        } else {
            Q = Q(f2, 1);
        }
        dc7 dc7Var = this.g0;
        if (dc7Var == null || !dc7Var.k2) {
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
            yiaVar.b(canvas, Q, paint);
            paint3.setAlpha(alpha);
        }
        F(canvas, Q, z);
    }

    public void K(Canvas canvas) {
        canvas.save();
        canvas.translate(this.M / 2.0f, getPaddingTop());
        ColorFilter textEmojiColorFilter = getTextEmojiColorFilter();
        yia yiaVar = this.x;
        yiaVar.getClass();
        canvas.save();
        canvas.translate(yiaVar.g, yiaVar.f);
        nn.drawAnimatedEmojis(canvas, yiaVar.b, yiaVar.k, 0.0f, yiaVar.h, 0.0f, 0.0f, 0.0f, 1.0f, textEmojiColorFilter);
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
            if (!W() || z) {
                if (!W() && z) {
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
            dc7 dc7Var = this.g0;
            if (dc7Var != null && dc7Var.e6()) {
                bf9 bf9Var = this.d0;
                bf9Var.getClass();
                bf9Var.a = 1.0f;
                int i = (f > 1.0f ? 1 : (f == 1.0f ? 0 : -1));
                if (i < 0) {
                    canvas2 = canvas;
                    canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f * 255.0f), 31);
                } else {
                    canvas2 = canvas;
                }
                om1 om1Var = this.A0;
                if (om1Var.b) {
                    f2 = om1Var.c;
                }
                if (z2) {
                    bf9Var.e(canvas2, f2);
                } else {
                    bf9Var.d(canvas2, f2, num);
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

    public CharSequence P(dc7 dc7Var) {
        return null;
    }

    public final Paint Q(float f, int i) {
        Paint paint;
        float f2;
        float f3;
        nm1 nm1Var = this.f0;
        if (nm1Var != null) {
            cl2 cl2Var = (cl2) nm1Var;
            if (i == 1) {
                i78 i78Var = ((jb7) cl2Var.d).h;
                i78Var.A0 = true;
                xn0 xn0Var = (xn0) cl2Var.c;
                boolean z = i78Var.G0;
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
        nm1 nm1Var = this.f0;
        Paint paint = null;
        if (nm1Var != null) {
            cl2 cl2Var = (cl2) nm1Var;
            if (!"paintChatActionText".equals(str) && !"paintChatActionText2".equals(str)) {
                textPaint = null;
            } else {
                textPaint = (TextPaint) cl2Var.b;
            }
            if (textPaint != null) {
                return textPaint;
            }
        }
        ule uleVar = this.p0;
        if (uleVar != null) {
            paint = uleVar.c(str);
        }
        if (paint != null) {
            return paint;
        }
        return yle.W0(str);
    }

    public boolean U() {
        return false;
    }

    public final boolean W() {
        if (this.l0 < 0) {
            ule uleVar = this.p0;
            if (uleVar != null) {
                if (uleVar.g()) {
                    return true;
                }
                return false;
            } else if (yle.X.e()) {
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
        if (this.w0 && getParent() != null) {
            View view2 = (View) getParent();
            if (view2.getParent() != null) {
                view2.invalidate();
                ((View) view2.getParent()).invalidate();
            }
        }
    }

    public final void Y() {
        mm1 mm1Var = this.o0;
        if (mm1Var != null && mm1Var.j()) {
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
        if (this.o0 != null && (characterStyle instanceof URLSpan)) {
            String url = ((URLSpan) characterStyle).getURL();
            if (url.startsWith("task")) {
                this.o0.o(this, this.g0.S1(), Integer.parseInt(url.substring(5)));
                return;
            }
            if (url.startsWith("topic")) {
                URLSpan uRLSpan = this.n;
                if (uRLSpan instanceof z6f) {
                    TLObject tLObject = ((z6f) uRLSpan).c;
                    if (tLObject instanceof TLRPC.TL_forumTopic) {
                        lt4.m(this.o0.B(), -this.o0.a(), (TLRPC.TL_forumTopic) tLObject, 0);
                        return;
                    }
                    return;
                }
            }
            if (url.startsWith("invite")) {
                URLSpan uRLSpan2 = this.n;
                if (uRLSpan2 instanceof z6f) {
                    TLObject tLObject2 = ((z6f) uRLSpan2).c;
                    if (tLObject2 instanceof o2c) {
                        this.o0.Z((o2c) tLObject2);
                        return;
                    }
                    return;
                }
            }
            if (url.startsWith("game")) {
                this.o0.M(this, this.g0.S1());
            } else if (url.startsWith("http")) {
                f21.u(getContext(), url);
            } else {
                this.o0.V(Long.parseLong(url));
            }
        }
    }

    @Override
    public final void c(TLRPC.ReactionCount reactionCount, boolean z, float f, float f2) {
        mm1 mm1Var = this.o0;
        if (mm1Var != null) {
            mm1Var.D(this, reactionCount, z, f, f2);
        }
    }

    public final void d0(int i, boolean z, boolean z2) {
        String u;
        int i2 = this.j0;
        if (i2 != i && i2 / 3600 != i / 3600) {
            if (z) {
                if (i == 2147483646) {
                    u = fj6.M0(2131748098, "MessageScheduledUntilOnline");
                } else {
                    u = fj6.a0("MessageScheduledOn", null, 2131748134, fj6.u(i, false));
                }
            } else {
                u = fj6.u(i, false);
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

    public void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.o1) {
            setSpoilersSuppressed(false);
        } else if (i == ex7.r4) {
            invalidate();
        } else if (i == ex7.n1) {
            setSpoilersSuppressed(true);
        }
    }

    public void e0(dc7 dc7Var, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        iic iicVar;
        pm1 pm1Var;
        StaticLayout staticLayout;
        if (dc7Var != null) {
            if (this.g0 == dc7Var && (((staticLayout = this.x.b) == null || TextUtils.equals(staticLayout.getText(), dc7Var.v)) && ((this.b0 || dc7Var.C == null) && !z && !dc7Var.M1))) {
                return;
            }
            boolean z5 = z21.a;
            this.v0 = null;
            dc7 dc7Var2 = this.g0;
            boolean z6 = true;
            if (dc7Var2 != null && dc7Var2.m1 == dc7Var.m1) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                dc7Var.o1 = dc7Var2.o1;
            }
            this.g0 = dc7Var;
            dc7Var.M1 = false;
            if (dc7Var.C != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.b0 = z3;
            this.y = 0;
            if (z2 || dc7Var.H) {
                dc7Var.H = false;
                TLRPC.Message message = dc7Var.k;
                if (message != null && (iicVar = message.reactions) != null && iicVar.reactions_as_tags) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean e6 = dc7Var.e6();
                ule uleVar = this.p0;
                bf9 bf9Var = this.d0;
                if (e6) {
                    bf9Var.r(dc7Var, z4, uleVar);
                } else {
                    bf9Var.r(null, false, uleVar);
                }
            }
            if (dc7Var.J0 != -1) {
                u0i.b(this, 0.02f, 1.2f);
                this.u0 = Math.max(nm.M(250.0f), an5.a(dc7Var.v, (TextPaint) S("paintChatActionText")));
                k29 X0 = kh1.X0(dc7Var.v);
                if (X0 != null) {
                    X0.g = this;
                }
            } else {
                setStateListAnimator(null);
                this.u0 = 0;
            }
            vb2 vb2Var = dc7Var.U;
            vb2 vb2Var2 = vb2.b;
            if (vb2Var == vb2Var2) {
                vb2Var2 = vb2.a(dc7Var);
            }
            if (vb2Var2 != getItemType()) {
                z6 = false;
            }
            this.i0 = z6;
            if (z6) {
                this.h0 = null;
            } else if (this.h0 != dc7Var && this.o0 != null) {
                this.h0 = dc7Var;
                post(new oj1(this, dc7Var, (byte) 4));
            }
            u(dc7Var, this.i0, z2);
            if (this.N && this.H && this.L && (this.I || this.J || this.K)) {
                this.O = nm.M(33.0f);
                hwe hweVar = this.Q;
                if (hweVar == null) {
                    pm1Var = this;
                    hwe hweVar2 = new hwe(this.w, pm1Var, this.p0, this.c0, true);
                    pm1Var.Q = hweVar2;
                    hweVar2.t = new lm1(pm1Var, (byte) 0);
                    hweVar = hweVar2;
                } else {
                    pm1Var = this;
                }
                if (!hweVar.e(pm1Var.g0)) {
                    pm1Var.Q.b();
                    pm1Var.Q = null;
                    pm1Var.O = 0;
                } else if (pm1Var.s0) {
                    pm1Var.Q.a();
                }
            } else {
                pm1Var = this;
                hwe hweVar3 = pm1Var.Q;
                if (hweVar3 != null) {
                    hweVar3.b();
                    pm1Var.Q = null;
                }
                pm1Var.O = 0;
            }
            int paddingTop = pm1Var.getPaddingTop();
            int i = pm1Var.O;
            if (paddingTop != i) {
                pm1Var.setPadding(0, i, 0, 0);
            }
            lt4.b(dc7Var);
            pm1Var.requestLayout();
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
        this.r0.setColor(so2.p(-16777216, (int) (f3 * 255.0f)));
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

    public ub7 getCurrentPosition() {
        return null;
    }

    public int getCustomDate() {
        return this.j0;
    }

    public mm1 getDelegate() {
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

    public vb2 getItemType() {
        return vb2.b;
    }

    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    public int getLayoutWidth() {
        return this.y;
    }

    @Override
    public dc7 getMessageObject() {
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

    public bf9 getReactionsLayout() {
        return this.d0;
    }

    public ule getResourcesProvider() {
        return this.p0;
    }

    public float getSlidingOffsetX() {
        return 0.0f;
    }

    public int getTextBottom() {
        yia yiaVar = this.x;
        return yiaVar.f + yiaVar.d;
    }

    public int getTextHeight() {
        return this.x.d;
    }

    public TextPaint getTextLayoutPaint() {
        dc7 dc7Var = this.g0;
        if (dc7Var != null && dc7Var.t2) {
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

    public om1 getTransitionParams() {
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
        X();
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
                nm.h3(new lm1(this, (byte) 1));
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
        mm1 mm1Var = this.o0;
        if (mm1Var == null) {
            return false;
        }
        if (mm1Var.L0(this, this.V, this.W)) {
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
        mm1 mm1Var;
        super.onAttachedToWindow();
        this.s0 = true;
        if (this.f && (mm1Var = this.o0) != null && !mm1Var.j()) {
            z = true;
        } else {
            z = false;
        }
        yia yiaVar = this.x;
        yiaVar.k = nn.update(0, yiaVar.a, z, yiaVar.k, yiaVar.b);
        ex7.e().b(this, ex7.r4);
        bf9 bf9Var = this.d0;
        ArrayList arrayList = bf9Var.s;
        bf9Var.D = true;
        for (int i = 0; i < arrayList.size(); i++) {
            ((ye9) arrayList.get(i)).a();
        }
        hwe hweVar = this.Q;
        if (hweVar != null) {
            hweVar.a();
        }
    }

    @Override
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.s0 = false;
        this.a0 = false;
        yia yiaVar = this.x;
        nn.release(yiaVar.a, yiaVar.k);
        ex7.e().n(this, ex7.r4);
        this.A0.a = false;
        this.d0.p();
        hwe hweVar = this.Q;
        if (hweVar != null) {
            hweVar.b();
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
        yia yiaVar = this.x;
        StaticLayout staticLayout = yiaVar.b;
        if (staticLayout != null && staticLayout.getPaint() != getTextLayoutPaint()) {
            w();
        }
        mm1 mm1Var = this.o0;
        if (mm1Var != null && !mm1Var.j()) {
            z = false;
        } else {
            z = true;
        }
        ColorFilter textEmojiColorFilter = getTextEmojiColorFilter();
        ArrayList arrayList = yiaVar.h;
        if (yiaVar.b == null) {
            canvas2 = canvas;
        } else {
            canvas.save();
            canvas.translate(yiaVar.g, yiaVar.f);
            canvas.save();
            kza.d(canvas, arrayList);
            yiaVar.b.draw(canvas);
            if (z) {
                canvas2 = canvas;
                nn.drawAnimatedEmojis(canvas2, yiaVar.b, yiaVar.k, 0.0f, arrayList, 0.0f, 0.0f, 0.0f, 1.0f, textEmojiColorFilter);
            } else {
                canvas2 = canvas;
            }
            canvas2.restore();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                kza kzaVar = (kza) obj;
                kzaVar.h(yiaVar.b.getPaint().getColor());
                kzaVar.draw(canvas2);
            }
            canvas2.restore();
        }
        L(canvas2, false);
        om1 om1Var = this.A0;
        om1Var.a = true;
        om1Var.d.d0.q();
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
        dc7 dc7Var = this.g0;
        if (TextUtils.isEmpty(this.k0) && dc7Var == null) {
            return;
        }
        SpannableStringBuilder spannableStringBuilder = this.v0;
        if (spannableStringBuilder == null) {
            if (!TextUtils.isEmpty(this.k0)) {
                charSequence = this.k0;
            } else {
                charSequence = dc7Var.v;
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
        dc7 dc7Var = this.g0;
        yia yiaVar = this.x;
        if (dc7Var == null && this.k0 == null) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), nm.M(14.0f) + this.O + yiaVar.d);
            return;
        }
        c0();
        int max = Math.max(nm.M(30.0f), View.MeasureSpec.getSize(i));
        if (this.y != max) {
            this.a0 = true;
            this.y = max;
            w();
        }
        if (dc7Var != null) {
            i3 = getCardExtraHeight();
        } else {
            i3 = 0;
        }
        int Z = Z();
        bf9 bf9Var = this.d0;
        if (Z >= 0 && !bf9Var.p) {
            int M = nm.M(8.0f) + bf9Var.m;
            bf9Var.n = M;
            Z += M;
        }
        if (this.g0 != null && !bf9Var.p) {
            int M2 = nm.M(8.0f) + bf9Var.m;
            bf9Var.n = M2;
            i3 += M2;
        }
        int i4 = this.O;
        if (Z >= 0) {
            setMeasuredDimension(max, i4 + Z);
        } else {
            setMeasuredDimension(max, nm.M(14.0f) + i4 + yiaVar.d + i3);
        }
        bf9Var.c = (getMeasuredHeight() - getPaddingTop()) - bf9Var.n;
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        TLRPC.Message message;
        boolean z;
        int i;
        int i2;
        TLRPC.Message message2;
        dc7 dc7Var = this.g0;
        this.V = motionEvent.getX() - (this.M / 2.0f);
        this.W = motionEvent.getY();
        float f = this.V;
        float y = motionEvent.getY() - getPaddingTop();
        yia yiaVar = this.x;
        boolean z2 = true;
        if (dc7Var == null) {
            if (this.t0 != null) {
                if (motionEvent.getAction() == 0) {
                    if (f >= yiaVar.n && f <= yiaVar.o) {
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
        hwe hweVar = this.Q;
        if ((hweVar != null && hweVar.d(motionEvent, false)) || a0(motionEvent, false) || this.d0.c(motionEvent) || a0(motionEvent, true)) {
            return true;
        }
        if (motionEvent.getAction() == 0) {
            if (this.o0 != null && (message2 = dc7Var.k) != null && hre.g(message2.action, lhc.class, mhc.class, nhc.class)) {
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
                    if (f < yiaVar.n || f > yiaVar.o) {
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
                m61 m61Var = this.e;
                if (action != 1) {
                    if (action != 2) {
                        if (action == 3) {
                            this.r = false;
                            m61Var.c(false);
                        }
                    } else {
                        this.r = false;
                        z = true;
                    }
                } else {
                    this.r = false;
                    m61Var.c(false);
                    if (this.o0 != null && dc7Var.C != null && (message = dc7Var.k) != null && hre.g(message.action, ohc.class, phc.class, lhc.class, mhc.class, nhc.class)) {
                        this.o0.M(this, this.g0.S1());
                    }
                }
            }
            z = false;
        }
        if (!z && (motionEvent.getAction() == 0 || (this.n != null && motionEvent.getAction() == 1))) {
            StaticLayout staticLayout = yiaVar.b;
            int i3 = -1;
            if (staticLayout != null) {
                if (f >= yiaVar.e) {
                    float f2 = yiaVar.f;
                    if (y >= f2 && f <= i + yiaVar.c && y <= i2 + yiaVar.d) {
                        float f3 = f - yiaVar.g;
                        int lineForVertical = staticLayout.getLineForVertical((int) (y - f2));
                        float lineLeft = yiaVar.b.getLineLeft(lineForVertical);
                        if (f3 >= lineLeft && f3 <= yiaVar.b.getLineWidth(lineForVertical) + lineLeft) {
                            i3 = yiaVar.b.getOffsetForHorizontal(lineForVertical, f3);
                        }
                    }
                }
            }
            if (i3 >= 0) {
                CharSequence charSequence = dc7Var.v;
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

    public void setDelegate(mm1 mm1Var) {
        this.o0 = mm1Var;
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

    public void setMessageObject(dc7 dc7Var) {
        e0(dc7Var, false);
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

    public void setPaintsOverride(nm1 nm1Var) {
        this.f0 = nm1Var;
    }

    public void setScrimReaction(Integer num) {
        this.d0.z = num;
    }

    public void setShowTopic(boolean z) {
        if (this.P != z) {
            this.P = z;
            Y();
            invalidate();
        }
    }

    public void setSpoilersSuppressed(boolean z) {
        yia yiaVar = this.x;
        yiaVar.j = z;
        ArrayList arrayList = yiaVar.h;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((kza) obj).invalidateSelf();
        }
    }

    public final void w() {
        CharSequence charSequence;
        TLRPC.Message message;
        aec aecVar;
        int i;
        TLRPC.MessageMedia messageMedia;
        bxb O0;
        k2d k2dVar;
        String str;
        int i2;
        int i3;
        dc7 dc7Var = this.g0;
        SpannableStringBuilder spannableStringBuilder = "";
        if (dc7Var != null) {
            charSequence = P(dc7Var);
            if (charSequence == null) {
                boolean u3 = dc7Var.u3();
                int i4 = this.w;
                if (u3) {
                    charSequence = dc7Var.k.media.user_id != t9f.h(i4).e() ? mgb.e(new Object[0], 2131750796, true) : mgb.e(new Object[]{mk7.w1(i4).b2(Long.valueOf(dc7.E0(dc7Var.k))).first_name}, 2131750795, true);
                } else {
                    mm1 mm1Var = this.o0;
                    if (mm1Var != null && mm1Var.b() == 0 && dc7.R4(dc7Var)) {
                        TLRPC.TL_forumTopic g = mk7.w1(i4).m4.g(-dc7.E0(dc7Var.k), dc7.j2(i4, dc7Var.k, true, false));
                        int i5 = lt4.a;
                        if (g != null) {
                            aec aecVar2 = dc7Var.k.action;
                            if (aecVar2 instanceof qhc) {
                                charSequence = nm.L2(fj6.M0(2131743416, null), lt4.j(g, null, null), "%s");
                            } else if (aecVar2 instanceof rhc) {
                                rhc rhcVar = (rhc) aecVar2;
                                long d1 = dc7Var.d1();
                                boolean D = gj3.D(d1);
                                int i6 = dc7Var.K1;
                                if (D) {
                                    k2dVar = mk7.w1(i6).b2(Long.valueOf(d1));
                                    O0 = null;
                                } else {
                                    O0 = mk7.w1(i6).O0(Long.valueOf(-d1));
                                    k2dVar = null;
                                }
                                if (k2dVar != null) {
                                    str = jx2.m(0, k2dVar.first_name, k2dVar.last_name);
                                } else if (O0 != null) {
                                    str = O0.title;
                                } else {
                                    str = null;
                                }
                                int i7 = rhcVar.flags;
                                if ((i7 & 8) != 0) {
                                    if (rhcVar.hidden) {
                                        i3 = 2131743434;
                                    } else {
                                        i3 = 2131743420;
                                    }
                                    charSequence = nm.L2(fj6.M0(i3, null), str, "%s");
                                } else if ((i7 & 4) != 0) {
                                    if (rhcVar.closed) {
                                        i2 = 2131743417;
                                    } else {
                                        i2 = 2131743412;
                                    }
                                    charSequence = nm.L2(nm.L2(fj6.M0(i2, null), lt4.j(g, null, null), "%2$s"), str, "%1$s");
                                } else {
                                    int i8 = i7 & 1;
                                    int i9 = i7 & 2;
                                    if (i8 != 0) {
                                        if (i9 != 0) {
                                            TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                                            tL_forumTopic.icon_emoji_id = rhcVar.icon_emoji_id;
                                            tL_forumTopic.title = rhcVar.title;
                                            charSequence = nm.L2(nm.L2(fj6.M0(2131743413, null), lt4.j(tL_forumTopic, null, null), "%2$s"), str, "%1$s");
                                        } else {
                                            charSequence = nm.L2(nm.L2(fj6.M0(2131743414, null), rhcVar.title, "%2$s"), str, "%1$s");
                                        }
                                    } else if (i9 != 0) {
                                        TLRPC.TL_forumTopic tL_forumTopic2 = new TLRPC.TL_forumTopic();
                                        tL_forumTopic2.icon_emoji_id = rhcVar.icon_emoji_id;
                                        tL_forumTopic2.title = "";
                                        charSequence = nm.L2(nm.L2(fj6.M0(2131743415, null), lt4.j(tL_forumTopic2, null, null), "%2$s"), str, "%1$s");
                                    }
                                }
                            }
                        }
                        charSequence = null;
                    }
                }
            }
            if (charSequence == null) {
                TLRPC.Message message2 = dc7Var.k;
                if (message2 != null && (messageMedia = message2.media) != null && messageMedia.ttl_seconds != 0) {
                    if (messageMedia.photo != null) {
                        charSequence = fj6.M0(2131753900, null);
                    } else {
                        TLRPC.Document document = messageMedia.document;
                        if (!(document instanceof TLRPC.TL_documentEmpty) && (!(messageMedia instanceof TLRPC.TL_messageMediaDocument) || document != null)) {
                            charSequence = nn.cloneSpans(dc7Var.v);
                        } else if (messageMedia.voice) {
                            charSequence = fj6.M0(2131753882, null);
                        } else if (messageMedia.round) {
                            charSequence = fj6.M0(2131753893, null);
                        } else {
                            charSequence = fj6.M0(2131753885, null);
                        }
                    }
                } else {
                    charSequence = nn.cloneSpans(dc7Var.v);
                }
            }
        } else {
            charSequence = this.k0;
        }
        dc7 dc7Var2 = this.g0;
        if (dc7Var2 == null || !dc7Var2.k2) {
            spannableStringBuilder = charSequence;
        }
        if (dc7Var2 != null && (message = dc7Var2.k) != null && (aecVar = message.action) != null) {
            if (aecVar instanceof ohc) {
                i = 2131231950;
            } else if (aecVar instanceof phc) {
                phc phcVar = (phc) aecVar;
                if (phcVar.incompleted.size() > phcVar.completed.size()) {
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
                spannableStringBuilder2.setSpan(new to2(i, 0), 0, 1, 33);
                spannableStringBuilder = spannableStringBuilder2;
            }
        }
        B(this.y, spannableStringBuilder);
        if (x()) {
            yia yiaVar = this.x;
            yiaVar.b = null;
            yiaVar.c = 0;
            yiaVar.d = 0;
            yiaVar.f = 0;
            yiaVar.m = true;
            Stack stack = yiaVar.i;
            ArrayList arrayList = yiaVar.h;
            stack.addAll(arrayList);
            arrayList.clear();
            nn.release(yiaVar.a, yiaVar.k);
            yiaVar.k = null;
        }
        if (dc7Var != null) {
            v(spannableStringBuilder);
        }
        int M = nm.M(12.0f);
        bf9 bf9Var = this.d0;
        bf9Var.b = M;
        bf9Var.o(this.y - nm.M(24.0f), 1);
    }

    public boolean x() {
        return false;
    }

    public final boolean y(float f, int i) {
        bf9 bf9Var = this.d0;
        if (!bf9Var.H) {
            return false;
        }
        float y = getY() + bf9Var.c;
        if (y <= f || (y + bf9Var.m) - nm.M(16.0f) >= i) {
            return false;
        }
        return true;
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

    public pm1(Context context) {
        this(null, context, false);
    }

    public void F(Canvas canvas, Paint paint, boolean z) {
    }

    public void u(dc7 dc7Var, boolean z, boolean z2) {
    }

    @Override
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
