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
public final class axc {
    public float A;
    public float B;
    public boolean D;
    public boolean E;
    public jxa F;
    public ValueAnimator G;
    public boolean H;
    public final wwc I;
    public final zm J;
    public final zm K;
    public final Paint L;
    public boolean M;
    public long N;
    public final Paint O;
    public long P;
    public final zm Q;
    public float R;
    public long S;
    public int T;
    public int U;
    public int V;
    private final Path W;
    public final Paint X;
    public final z51 Y;
    public jxa Z;
    public final km1 a;
    public float a0;
    public final nvb b;
    public jxa b0;
    public float c0;
    public ywc d0;
    public boolean e;
    public long e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public final Drawable i;
    public boolean i0;
    public ValueAnimator j0;
    public final lzc k;
    public no1 k0;
    public final d99 l;
    public TLRPC.TL_messageActionGramTransfer l0;
    public zwc m;
    public boolean m0;
    public boolean n;
    public hsb n0;
    public boolean o;
    public hsb o0;
    public float p;
    public hsb p0;
    public float q;
    public hsb q0;
    public float r;
    public boolean r0;
    public float s;
    public dm1 s0;
    public float t;
    public int t0;
    public final ml u0;
    public long v;
    public int v0;
    public final zm w0;
    public final uwc x0;
    public float y;
    public boolean y0;
    public float z;
    public final ArrayList c = new ArrayList();
    public final Stack d = new Stack();
    public final RectF f = new RectF();
    public final RectF g = new RectF();
    private final Path h = new Path();
    private final Path j = new Path();
    public final g2d u = new g2d();
    public final Rect w = new Rect();
    public int x = -1;
    public float C = 1.0f;

    public axc(km1 km1Var, nvb nvbVar) {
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
        this.u0 = new ml(this, (byte) 3);
        this.v0 = -1;
        new Paint(1);
        new Paint(1);
        this.x0 = new Object();
        this.a = km1Var;
        this.b = nvbVar;
        this.i = km1Var.getResources().getDrawable(2131232838).mutate();
        Context context = km1Var.getContext();
        lzc lzcVar = lzc.H;
        if (lzcVar == null) {
            lzcVar = new lzc(context.getApplicationContext());
            lzc.H = lzcVar;
        }
        this.k = lzcVar;
        d99 d99Var = new d99(2131624355, ul.M(42.0f), ul.M(42.0f), false, null);
        this.l = d99Var;
        d99Var.N(km1Var);
        d99Var.G(0);
        km1Var.addOnAttachStateChangeListener(new ym0(this, km1Var, (byte) 2));
        paint2.setColor(-10033409);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(ul.O(1.0f));
        dm1 dm1Var = new dm1(km1Var, (byte) 7);
        n63 n63Var = n63.h;
        this.Q = new zm(1.0f, dm1Var, 0L, 180L, n63Var);
        this.K = new zm(new dm1(km1Var, (byte) 7), 320L, n63Var, 0);
        this.J = new zm(new dm1(km1Var, (byte) 7), 320L, n63Var, 0);
        wwc wwcVar = new wwc(km1Var, km1Var);
        this.I = wwcVar;
        wwcVar.y = -1;
        t15.d(path, 1.0f, false);
        paint3.setStyle(style);
        paint3.setStrokeWidth(ul.O(4.0f));
        paint3.setPathEffect(new CornerPathEffect(ul.M(2.33f)));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, 0.0f, ul.M(48.0f), ul.M(48.0f), new int[]{16777215, svb.r1(0.35f, 16777215), 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        paint.setShader(new LinearGradient(-ul.M(10.0f), 0.0f, ul.M(10.0f), 0.0f, new int[]{16777215, -2130706433, 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        z51 z51Var = new z51(km1Var);
        this.Y = z51Var;
        z51Var.f = new vwc(this, (byte) 0);
        this.w0 = new zm(1.0f, new dm1(km1Var, (byte) 7), 0L, 400L, n63Var);
    }

    public static int h() {
        return ul.M(206.0f);
    }

    public final void a(float f) {
        if (this.F == null) {
            jxa jxaVar = new jxa(new ao4(this.C));
            this.F = jxaVar;
            kxa kxaVar = new kxa(f);
            kxaVar.a(0.55f);
            kxaVar.b(280.0f);
            jxaVar.m = kxaVar;
            this.F.f(0.001f);
            this.F.b(new twc(this, (byte) 0));
        }
        this.F.c(f);
    }

    public final void b() {
        km1 km1Var = this.a;
        if (km1Var.isShown()) {
            ul.Y3(km1Var);
        }
        jxa jxaVar = this.Z;
        if (jxaVar != null) {
            jxaVar.d();
        }
        jxa jxaVar2 = new jxa(new ao4(this.a0));
        this.Z = jxaVar2;
        kxa kxaVar = new kxa(1.0f);
        kxaVar.a(0.55f);
        kxaVar.b(280.0f);
        jxaVar2.m = kxaVar;
        this.Z.f(0.001f);
        jxa jxaVar3 = this.Z;
        jxaVar3.a = -3.0f;
        jxaVar3.b(new twc(this, (byte) 2));
        this.Z.h();
    }

    public final void c(Canvas canvas, float f, float f2) {
        canvas.translate(0.0f, ul.M(4.0f) * this.c0);
        z51 z51Var = this.Y;
        canvas.scale(pvb.z(this.c0, 0.012f, 1.0f, z51Var.a(0.025f) * this.a0), pvb.B(this.c0, 0.04f, 1.0f, z51Var.a(0.025f) * this.a0), (ul.M(206.0f) / 2.0f) + f, f2 + ul.M(70.0f));
    }

    public final void d(android.graphics.Canvas r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.axc.d(android.graphics.Canvas):void");
    }

    public final void e() {
        if (this.d0 != null) {
            return;
        }
        ywc ywcVar = new ywc(this, this.b);
        this.d0 = ywcVar;
        ywcVar.g(4969977, svb.r1(0.125f, -11807239), 4969977, svb.r1(0.75f, -11807239));
        this.d0.x.setStrokeWidth(ul.O(2.0f));
        ywc ywcVar2 = this.d0;
        ywcVar2.t = 2.0f;
        ywcVar2.l(this.h);
        this.d0.D = true;
    }

    public final void f() {
        ValueAnimator valueAnimator = this.j0;
        if (valueAnimator != null) {
            this.j0 = null;
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
            zm zmVar = this.K;
            if (zmVar.i) {
                this.M = false;
                this.N = 0L;
            }
            zmVar.e(true, 1.0f);
            this.t = 0.0f;
            this.u.a.clear();
            no1 no1Var = this.k0;
            this.k0 = null;
            this.a.invalidate();
            if (no1Var != null) {
                ul.f3(no1Var, 1L);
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
        zwc zwcVar = this.m;
        if (zwcVar != null) {
            if (!z) {
                f = 1.0f;
            }
            zwcVar.setAlpha(f);
        }
        this.a.invalidate();
    }

    public final void j() {
        this.x = -1;
        km1 km1Var = this.a;
        if (km1Var.getParent() != null) {
            km1Var.getParent().requestDisallowInterceptTouchEvent(false);
        }
        this.D = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.G = ofFloat;
        ofFloat.setDuration(350L);
        this.G.setInterpolator(n63.h);
        this.G.addUpdateListener(new nz1(this, (float) Math.IEEEremainder(this.A - g(), 6.283185307179586d), (float) Math.IEEEremainder(this.B - (this.k.F * 0.14f), 6.283185307179586d), (byte) 7));
        this.G.start();
        a(1.0f);
    }

    public final void k() {
        i(false);
        this.Q.e(true, 1.0f);
        if (this.x != -1) {
            km1 km1Var = this.a;
            if (km1Var.getParent() != null) {
                km1Var.getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        this.x = -1;
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G = null;
        }
        jxa jxaVar = this.F;
        if (jxaVar != null) {
            jxaVar.d();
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
        zwc zwcVar = this.m;
        if (zwcVar != null) {
            zwcVar.setScaleX(1.0f);
            this.m.setScaleY(1.0f);
        }
    }

    public final void l() {
        jxa jxaVar = this.b0;
        if (jxaVar != null) {
            jxaVar.d();
            this.b0 = null;
        }
        this.c0 = 0.0f;
        km1 km1Var = this.a;
        km1Var.invalidate();
        if (km1Var.getParent() instanceof View) {
            ((View) km1Var.getParent()).invalidate();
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
        km1 km1Var = this.a;
        if (z2) {
            f();
            this.M = false;
            this.N = 0L;
            this.h0 = false;
            k();
            jxa jxaVar = this.Z;
            if (jxaVar != null) {
                jxaVar.d();
                this.Z = null;
            }
            this.a0 = 1.0f;
            km1Var.invalidate();
            if (km1Var.getParent() instanceof View) {
                ((View) km1Var.getParent()).invalidate();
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
        zm zmVar = this.K;
        if (z4) {
            zmVar.e(true, 0.0f);
            this.M = false;
            this.N = 0L;
        } else if (z2) {
            zmVar.e(true, 1.0f);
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
            km1Var.invalidate();
        }
        if (z6) {
            if (!this.h0) {
                this.P = SystemClock.elapsedRealtime();
            }
            zmVar.e(true, 0.0f);
            this.M = false;
            this.N = 0L;
        } else if (z5) {
            zmVar.e(true, 1.0f);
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
            ywc ywcVar = this.d0;
            ywcVar.v = 0L;
            if (ywcVar.d() || this.d0.c()) {
                ywc ywcVar2 = this.d0;
                ywcVar2.b = -1L;
                ywcVar2.c = -1L;
            }
            km1Var.invalidate();
        } else {
            ywc ywcVar3 = this.d0;
            if (ywcVar3 != null && this.e0 == 0 && !ywcVar3.d() && !this.d0.c()) {
                this.d0.a();
                km1Var.invalidate();
            }
        }
        if (z5) {
            i2 = svb.w0(svb.q7, this.b);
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
            km1Var.invalidate();
        }
        if (z5) {
            M0 = fg6.M0(2131742493, null);
        } else if (z) {
            M0 = fg6.M0(2131742491, null);
        } else {
            M0 = fg6.M0(2131742492, null);
        }
        wwc wwcVar = this.I;
        if (z6) {
            wwcVar.h(10, M0, true);
        } else {
            wwcVar.i(10, M0);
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
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(c.p("Grams", u, 2131749254));
        int spanStart = spannableStringBuilder.getSpanStart(obj);
        int spanEnd = spannableStringBuilder.getSpanEnd(obj);
        spannableStringBuilder.removeSpan(obj);
        ml mlVar = this.u0;
        if (spanStart > 0) {
            spannableStringBuilder.setSpan(CharacterStyle.wrap(mlVar), 0, spanStart, 33);
        }
        if (spanEnd >= 0 && spanEnd < spannableStringBuilder.length()) {
            spannableStringBuilder.setSpan(CharacterStyle.wrap(mlVar), spanEnd, spannableStringBuilder.length(), 33);
        }
        this.n0 = new hsb(spannableStringBuilder, 16.0f, ul.o());
        String str3 = tL_messageActionGramTransfer.peer_address;
        Locale locale = Locale.US;
        String f = jzc.f(jzc.d(str3.toUpperCase(locale)));
        hsb hsbVar = new hsb("", 9.3f, ul.p1("fonts/rmono.ttf"));
        hsbVar.l(2);
        this.o0 = hsbVar;
        hsbVar.p(f);
        if (TextUtils.isEmpty(str)) {
            this.p0 = null;
        } else {
            hsb hsbVar2 = new hsb("", 10.0f, Typeface.create(ul.p1("fonts/rmono.ttf"), 1));
            this.p0 = hsbVar2;
            hsbVar2.p(TextUtils.ellipsize(ul.L2(str.toUpperCase(locale)), this.p0.a, ul.M(206.0f) - ul.M(24.0f), TextUtils.TruncateAt.END));
        }
        Stack stack = this.d;
        ArrayList arrayList = this.c;
        stack.addAll(arrayList);
        arrayList.clear();
        if (TextUtils.isEmpty(tL_messageActionGramTransfer.comment)) {
            this.q0 = null;
            return;
        }
        hsb hsbVar3 = new hsb("", 12.0f, null);
        hsbVar3.l(Integer.MAX_VALUE);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        hsbVar3.a();
        hsbVar3.o(ul.M(184.0f));
        this.q0 = hsbVar3;
        if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !this.m0) {
            StringBuilder sb = new StringBuilder(25);
            for (int i4 = 0; i4 < 25; i4++) {
                sb.append("a");
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sb.toString());
            ?? obj2 = new Object();
            obj2.a |= 256;
            spannableStringBuilder2.setSpan(new kub(obj2, 0), 0, spannableStringBuilder2.length(), 33);
            this.q0.p(spannableStringBuilder2);
            axa.c(km1Var, this.q0.b, stack, arrayList);
            n(this.e);
            return;
        }
        hsbVar3.p(yx3.m(tL_messageActionGramTransfer.comment, hsbVar3.a.getFontMetricsInt(), false, null, 0));
    }

    public final void n(boolean z) {
        this.e = z;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((axa) obj).invalidateSelf();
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
        zwc zwcVar = this.m;
        float f = this.A;
        float f2 = this.B;
        if (!z && !this.h0 && this.r == 0.0f && this.s == 0.0f && this.t == 0.0f) {
            z2 = false;
        }
        zwcVar.r = f;
        zwcVar.s = f2;
        zwcVar.w = z2;
        zwcVar.x = z;
    }

    public final void q() {
        if (this.h0 && this.S != 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.R = (((((float) (elapsedRealtime - this.S)) * 360.0f) / 4000.0f) + this.R) % 360.0f;
            this.S = elapsedRealtime;
        }
    }
}
