package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Stack;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class txc {
    public float A;
    public float B;
    public boolean D;
    public boolean E;
    public fya F;
    public ValueAnimator G;
    public boolean H;
    public final qxc I;
    public final gn J;
    public final gn K;
    public final Paint L;
    public boolean M;
    public long N;
    public final Paint O;
    public long P;
    public final gn Q;
    public float R;
    public long S;
    public int T;
    public int U;
    public int V;
    private final Path W;
    public final Paint X;
    public final e61 Y;
    public fya Z;
    public final pm1 a;
    public float a0;
    public final iwb b;
    public fya b0;
    public float c0;
    public rxc d0;
    public boolean e;
    public long e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public final Drawable i;
    public boolean i0;
    public ValueAnimator j0;
    public final d0d k;
    public so1 k0;
    public final ia9 l;
    public TLRPC.TL_messageActionGramTransfer l0;
    public sxc m;
    public boolean m0;
    public boolean n;
    public dtb n0;
    public boolean o;
    public dtb o0;
    public float p;
    public dtb p0;
    public float q;
    public dtb q0;
    public float r;
    public boolean r0;
    public float s;
    public im1 s0;
    public float t;
    public int t0;
    public final tl u0;
    public long v;
    public int v0;
    public final gn w0;
    public final oxc x0;
    public float y;
    public boolean y0;
    public float z;
    public final ArrayList c = new ArrayList();
    public final Stack d = new Stack();
    public final RectF f = new RectF();
    public final RectF g = new RectF();
    private final Path h = new Path();
    private final Path j = new Path();
    public final c3d u = new c3d();
    public final Rect w = new Rect();
    public int x = -1;
    public float C = 1.0f;

    public txc(pm1 pm1Var, iwb iwbVar) {
        Paint paint = new Paint(1);
        this.L = paint;
        Paint paint2 = new Paint(1);
        this.O = paint2;
        Path path = new Path();
        this.W = path;
        Paint paint3 = new Paint(1);
        this.X = paint3;
        this.a0 = 1.0f;
        this.t0 = -10624001;
        this.u0 = new tl(this, (byte) 3);
        this.v0 = -1;
        new Paint(1);
        new Paint(1);
        this.x0 = new Object();
        this.a = pm1Var;
        this.b = iwbVar;
        this.i = pm1Var.getResources().getDrawable(2131232841).mutate();
        Context context = pm1Var.getContext();
        d0d d0dVar = d0d.H;
        if (d0dVar == null) {
            d0dVar = new d0d(context.getApplicationContext());
            d0d.H = d0dVar;
        }
        this.k = d0dVar;
        ia9 ia9Var = new ia9(2131624355, bm.M(42.0f), bm.M(42.0f), false, null);
        this.l = ia9Var;
        ia9Var.N(pm1Var);
        ia9Var.G(0);
        pm1Var.addOnAttachStateChangeListener(new dn0(this, pm1Var, (byte) 2));
        paint2.setColor(-10033409);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(bm.O(1.0f));
        im1 im1Var = new im1(pm1Var, (byte) 7);
        t63 t63Var = t63.h;
        this.Q = new gn(1.0f, im1Var, 0L, 180L, t63Var);
        this.K = new gn(new im1(pm1Var, (byte) 7), 320L, t63Var, 0);
        this.J = new gn(new im1(pm1Var, (byte) 7), 320L, t63Var, 0);
        qxc qxcVar = new qxc(pm1Var, pm1Var);
        this.I = qxcVar;
        qxcVar.y = -1;
        x25.d(path, 1.0f, false);
        paint3.setStyle(style);
        paint3.setStrokeWidth(bm.O(4.0f));
        paint3.setPathEffect(new CornerPathEffect(bm.M(2.33f)));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, 0.0f, bm.M(48.0f), bm.M(48.0f), new int[]{16777215, nwb.r1(0.35f, 16777215), 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        paint.setShader(new LinearGradient(-bm.M(10.0f), 0.0f, bm.M(10.0f), 0.0f, new int[]{16777215, -2130706433, 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        e61 e61Var = new e61(pm1Var);
        this.Y = e61Var;
        e61Var.f = new pxc(this, (byte) 0);
        this.w0 = new gn(1.0f, new im1(pm1Var, (byte) 7), 0L, 400L, t63Var);
    }

    public static int h() {
        return bm.M(206.0f);
    }

    public final void a(float f) {
        if (this.F == null) {
            fya fyaVar = new fya(new fo4(this.C));
            this.F = fyaVar;
            gya gyaVar = new gya(f);
            gyaVar.a(0.55f);
            gyaVar.b(280.0f);
            fyaVar.m = gyaVar;
            this.F.f(0.001f);
            this.F.b(new nxc(this, (byte) 0));
        }
        this.F.c(f);
    }

    public final void b() {
        pm1 pm1Var = this.a;
        if (pm1Var.isShown()) {
            bm.Z3(pm1Var);
        }
        fya fyaVar = this.Z;
        if (fyaVar != null) {
            fyaVar.d();
        }
        fya fyaVar2 = new fya(new fo4(this.a0));
        this.Z = fyaVar2;
        gya gyaVar = new gya(1.0f);
        gyaVar.a(0.55f);
        gyaVar.b(280.0f);
        fyaVar2.m = gyaVar;
        this.Z.f(0.001f);
        fya fyaVar3 = this.Z;
        fyaVar3.a = -3.0f;
        fyaVar3.b(new nxc(this, (byte) 2));
        this.Z.h();
    }

    public final void c(Canvas canvas, float f, float f2) {
        canvas.translate(0.0f, bm.M(4.0f) * this.c0);
        e61 e61Var = this.Y;
        canvas.scale(kwb.z(this.c0, 0.012f, 1.0f, e61Var.a(0.025f) * this.a0), kwb.B(this.c0, 0.04f, 1.0f, e61Var.a(0.025f) * this.a0), (bm.M(206.0f) / 2.0f) + f, f2 + bm.M(70.0f));
    }

    public final void d(android.graphics.Canvas r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.txc.d(android.graphics.Canvas):void");
    }

    public final void e() {
        if (this.d0 != null) {
            return;
        }
        rxc rxcVar = new rxc(this, this.b);
        this.d0 = rxcVar;
        rxcVar.g(4969977, nwb.r1(0.125f, -11807239), 4969977, nwb.r1(0.75f, -11807239));
        this.d0.x.setStrokeWidth(bm.O(2.0f));
        rxc rxcVar2 = this.d0;
        rxcVar2.t = 2.0f;
        rxcVar2.l(this.h);
        this.d0.D = true;
    }

    public final void f() {
        ValueAnimator valueAnimator = this.j0;
        if (valueAnimator != null) {
            this.j0 = null;
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
            gn gnVar = this.K;
            if (gnVar.i) {
                this.M = false;
                this.N = 0L;
            }
            gnVar.e(true, 1.0f);
            this.t = 0.0f;
            this.u.a.clear();
            so1 so1Var = this.k0;
            this.k0 = null;
            this.a.invalidate();
            if (so1Var != null) {
                bm.g3(so1Var, 1L);
            }
        }
    }

    public final float g() {
        float f;
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = this.v;
        if (j != 0) {
            float min = Math.min(0.1f, ((float) (uptimeMillis - j)) / 1000.0f);
            if (this.h0) {
                f = 1.7883515f;
            } else {
                f = 0.0f;
            }
            float f2 = -min;
            float exp = (float) Math.exp(f2 / 0.2f);
            float f3 = (min * f) + this.r;
            float f4 = this.s - f;
            this.r = (((1.0f - exp) * (0.2f * f4)) + f3) % 6.2831855f;
            this.s = (f4 * exp) + f;
            float exp2 = (float) Math.exp(f2 / 0.75f);
            float f5 = this.r;
            float f6 = this.t;
            this.r = (((1.0f - exp2) * (0.75f * f6)) + f5) % 6.2831855f;
            float f7 = f6 * exp2;
            this.t = f7;
            if (f7 < 0.001f) {
                this.t = 0.0f;
            }
        }
        this.v = uptimeMillis;
        return (this.k.E * 0.14f) + ((float) (((uptimeMillis / 1000.0d) * 0.5961171984672546d) % 6.283185307179586d)) + this.r;
    }

    public final void i(boolean z) {
        float f = 0.0f;
        if (z) {
            this.Q.e(true, 0.0f);
        } else if (this.E && this.h0) {
            this.P = SystemClock.elapsedRealtime();
        }
        this.E = z;
        sxc sxcVar = this.m;
        if (sxcVar != null) {
            if (!z) {
                f = 1.0f;
            }
            sxcVar.setAlpha(f);
        }
        this.a.invalidate();
    }

    public final void j() {
        this.x = -1;
        pm1 pm1Var = this.a;
        if (pm1Var.getParent() != null) {
            pm1Var.getParent().requestDisallowInterceptTouchEvent(false);
        }
        this.D = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.G = ofFloat;
        ofFloat.setDuration(350L);
        this.G.setInterpolator(t63.h);
        this.G.addUpdateListener(new rz1(this, (float) Math.IEEEremainder(this.A - g(), 6.283185307179586d), (float) Math.IEEEremainder(this.B - (this.k.F * 0.14f), 6.283185307179586d), (byte) 8));
        this.G.start();
        a(1.0f);
    }

    public final void k() {
        i(false);
        this.Q.e(true, 1.0f);
        if (this.x != -1) {
            pm1 pm1Var = this.a;
            if (pm1Var.getParent() != null) {
                pm1Var.getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        this.x = -1;
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G = null;
        }
        fya fyaVar = this.F;
        if (fyaVar != null) {
            fyaVar.d();
            this.F = null;
        }
        this.D = false;
        this.C = 1.0f;
        this.B = 0.0f;
        this.v = 0L;
        this.t = 0.0f;
        this.s = 0.0f;
        this.r = 0.0f;
        this.u.a.clear();
        sxc sxcVar = this.m;
        if (sxcVar != null) {
            sxcVar.setScaleX(1.0f);
            this.m.setScaleY(1.0f);
        }
    }

    public final void l() {
        fya fyaVar = this.b0;
        if (fyaVar != null) {
            fyaVar.d();
            this.b0 = null;
        }
        this.c0 = 0.0f;
        pm1 pm1Var = this.a;
        pm1Var.invalidate();
        if (pm1Var.getParent() instanceof View) {
            ((View) pm1Var.getParent()).invalidate();
        }
    }

    public final void m(boolean z, TLRPC.TL_messageActionGramTransfer tL_messageActionGramTransfer, String str, int i, boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        boolean z6;
        long j;
        int i2;
        String M0;
        String str2;
        pm1 pm1Var = this.a;
        if (z2) {
            f();
            this.M = false;
            this.N = 0L;
            this.h0 = false;
            k();
            fya fyaVar = this.Z;
            if (fyaVar != null) {
                fyaVar.d();
                this.Z = null;
            }
            this.a0 = 1.0f;
            pm1Var.invalidate();
            if (pm1Var.getParent() instanceof View) {
                ((View) pm1Var.getParent()).invalidate();
            }
            l();
            this.R = 0.0f;
            this.S = 0L;
            this.l.stop();
            this.H = false;
        }
        this.g0 = z;
        this.l0 = tL_messageActionGramTransfer;
        if (!z && z3) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.i0 = z4;
        gn gnVar = this.K;
        if (z4) {
            gnVar.e(true, 0.0f);
            this.M = false;
            this.N = 0L;
        } else if (z2) {
            gnVar.e(true, 1.0f);
            this.M = false;
            this.N = 0L;
        }
        this.m0 = false;
        if (z && i == 2) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z && i == 1) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (this.h0 && z && i == 0) {
            b();
            g();
            this.t = 18.0f;
            this.u.f();
            pm1Var.invalidate();
        }
        if (z6) {
            if (!this.h0) {
                this.P = SystemClock.elapsedRealtime();
            }
            gnVar.e(true, 0.0f);
            this.M = false;
            this.N = 0L;
        } else if (z5) {
            gnVar.e(true, 1.0f);
            this.M = false;
            this.N = 0L;
        }
        q();
        this.h0 = z6;
        if (z6) {
            j = SystemClock.elapsedRealtime();
        } else {
            j = 0;
        }
        this.S = j;
        if (z6) {
            e();
            rxc rxcVar = this.d0;
            rxcVar.v = 0L;
            if (rxcVar.d() || this.d0.c()) {
                rxc rxcVar2 = this.d0;
                rxcVar2.b = -1L;
                rxcVar2.c = -1L;
            }
            pm1Var.invalidate();
        } else {
            rxc rxcVar3 = this.d0;
            if (rxcVar3 != null && this.e0 == 0 && !rxcVar3.d() && !this.d0.c()) {
                this.d0.a();
                pm1Var.invalidate();
            }
        }
        if (z5) {
            i2 = nwb.w0(nwb.q7, this.b);
        } else if (z) {
            i2 = -15352320;
        } else {
            i2 = -11814402;
        }
        this.y0 = z5;
        int i3 = this.U;
        if (i3 == 0) {
            this.V = i2;
            this.U = i2;
            this.T = i2;
        } else if (i2 != i3) {
            this.T = this.V;
            this.U = i2;
            this.J.e(true, 0.0f);
            pm1Var.invalidate();
        }
        if (z5) {
            M0 = kh6.M0(2131742484, null);
        } else if (z) {
            M0 = kh6.M0(2131742482, null);
        } else {
            M0 = kh6.M0(2131742483, null);
        }
        qxc qxcVar = this.I;
        if (z6) {
            qxcVar.h(10, M0, true);
        } else {
            qxcVar.i(10, M0);
        }
        SpannableStringBuilder u = c.u(c.s(Math.abs(tL_messageActionGramTransfer.amount), false), 0.75f);
        for (RelativeSizeSpan relativeSizeSpan : (RelativeSizeSpan[]) u.getSpans(0, u.length(), RelativeSizeSpan.class)) {
            u.removeSpan(relativeSizeSpan);
        }
        if (z) {
            str2 = "–";
        } else {
            str2 = "+";
        }
        u.insert(0, (CharSequence) str2);
        int indexOf = u.toString().indexOf(46);
        if (indexOf >= 0) {
            u.setSpan(new RelativeSizeSpan(0.75f), indexOf, u.length(), 33);
        }
        Object obj = new Object();
        u.setSpan(obj, 0, u.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(c.p("Grams", u, 2131749245));
        int spanStart = spannableStringBuilder.getSpanStart(obj);
        int spanEnd = spannableStringBuilder.getSpanEnd(obj);
        spannableStringBuilder.removeSpan(obj);
        tl tlVar = this.u0;
        if (spanStart > 0) {
            spannableStringBuilder.setSpan(CharacterStyle.wrap(tlVar), 0, spanStart, 33);
        }
        if (spanEnd >= 0 && spanEnd < spannableStringBuilder.length()) {
            spannableStringBuilder.setSpan(CharacterStyle.wrap(tlVar), spanEnd, spannableStringBuilder.length(), 33);
        }
        this.n0 = new dtb(spannableStringBuilder, 16.0f, bm.o());
        String str3 = tL_messageActionGramTransfer.peer_address;
        Locale locale = Locale.US;
        String f = b0d.f(b0d.d(str3.toUpperCase(locale)));
        dtb dtbVar = new dtb("", 9.3f, bm.q1("fonts/rmono.ttf"));
        dtbVar.l(2);
        this.o0 = dtbVar;
        dtbVar.p(f);
        if (TextUtils.isEmpty(str)) {
            this.p0 = null;
        } else {
            dtb dtbVar2 = new dtb("", 10.0f, Typeface.create(bm.q1("fonts/rmono.ttf"), 1));
            this.p0 = dtbVar2;
            dtbVar2.p(TextUtils.ellipsize(bm.M2(str.toUpperCase(locale)), this.p0.a, bm.M(206.0f) - bm.M(24.0f), TextUtils.TruncateAt.END));
        }
        Stack stack = this.d;
        ArrayList arrayList = this.c;
        stack.addAll(arrayList);
        arrayList.clear();
        if (TextUtils.isEmpty(tL_messageActionGramTransfer.comment)) {
            this.q0 = null;
            return;
        }
        dtb dtbVar3 = new dtb("", 12.0f, null);
        dtbVar3.l(Integer.MAX_VALUE);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        dtbVar3.a();
        dtbVar3.o(bm.M(184.0f));
        this.q0 = dtbVar3;
        if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !this.m0) {
            StringBuilder sb = new StringBuilder(25);
            for (int i4 = 0; i4 < 25; i4++) {
                sb.append("a");
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sb.toString());
            ?? obj2 = new Object();
            obj2.a |= 256;
            spannableStringBuilder2.setSpan(new gvb(obj2, 0), 0, spannableStringBuilder2.length(), 33);
            this.q0.p(spannableStringBuilder2);
            wxa.c(pm1Var, this.q0.b, stack, arrayList);
            n(this.e);
            return;
        }
        dtbVar3.p(dy3.m(tL_messageActionGramTransfer.comment, dtbVar3.a.getFontMetricsInt(), false, null, 0));
    }

    public final void n(boolean z) {
        this.e = z;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((wxa) obj).invalidateSelf();
        }
    }

    public final void o(float f, float f2) {
        this.p = f;
        this.q = f2;
    }

    public final void p() {
        boolean z;
        if (this.m == null) {
            return;
        }
        if (this.x == -1 && !this.D) {
            this.A = g();
            this.B = this.k.F * 0.14f;
        }
        boolean z2 = true;
        if (this.x == -1 && !this.D && this.C <= 1.001f) {
            z = false;
        } else {
            z = true;
        }
        sxc sxcVar = this.m;
        float f = this.A;
        float f2 = this.B;
        if (!z && !this.h0 && this.r == 0.0f && this.s == 0.0f && this.t == 0.0f) {
            z2 = false;
        }
        sxcVar.r = f;
        sxcVar.s = f2;
        sxcVar.w = z2;
        sxcVar.x = z;
    }

    public final void q() {
        if (this.h0 && this.S != 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.R = (((((float) (elapsedRealtime - this.S)) * 360.0f) / 4000.0f) + this.R) % 360.0f;
            this.S = elapsedRealtime;
        }
    }
}
