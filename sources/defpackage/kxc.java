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
public final class kxc {
    public float A;
    public float B;
    public boolean D;
    public boolean E;
    public zxa F;
    public ValueAnimator G;
    public boolean H;
    public final hxc I;
    public final fn J;
    public final fn K;
    public final Paint L;
    public boolean M;
    public long N;
    public final Paint O;
    public long P;
    public final fn Q;
    public float R;
    public long S;
    public int T;
    public int U;
    public int V;
    private final Path W;
    public final Paint X;
    public final e61 Y;
    public zxa Z;
    public final mm1 a;
    public float a0;
    public final ewb b;
    public zxa b0;
    public float c0;
    public ixc d0;
    public boolean e;
    public long e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public final Drawable i;
    public boolean i0;
    public ValueAnimator j0;
    public final vzc k;
    public po1 k0;
    public final z99 l;
    public TLRPC.TL_messageActionGramTransfer l0;
    public jxc m;
    public boolean m0;
    public boolean n;
    public ysb n0;
    public boolean o;
    public ysb o0;
    public float p;
    public ysb p0;
    public float q;
    public ysb q0;
    public float r;
    public boolean r0;
    public float s;
    public fm1 s0;
    public float t;
    public int t0;
    public final sl u0;
    public long v;
    public int v0;
    public final fn w0;
    public final fxc x0;
    public float y;
    public boolean y0;
    public float z;
    public final ArrayList c = new ArrayList();
    public final Stack d = new Stack();
    public final RectF f = new RectF();
    public final RectF g = new RectF();
    private final Path h = new Path();
    private final Path j = new Path();
    public final r2d u = new r2d();
    public final Rect w = new Rect();
    public int x = -1;
    public float C = 1.0f;

    public kxc(mm1 mm1Var, ewb ewbVar) {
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
        this.u0 = new sl(this, (byte) 3);
        this.v0 = -1;
        new Paint(1);
        new Paint(1);
        this.x0 = new Object();
        this.a = mm1Var;
        this.b = ewbVar;
        this.i = mm1Var.getResources().getDrawable(2131232841).mutate();
        Context context = mm1Var.getContext();
        vzc vzcVar = vzc.H;
        if (vzcVar == null) {
            vzcVar = new vzc(context.getApplicationContext());
            vzc.H = vzcVar;
        }
        this.k = vzcVar;
        z99 z99Var = new z99(2131624355, am.M(42.0f), am.M(42.0f), false, null);
        this.l = z99Var;
        z99Var.N(mm1Var);
        z99Var.G(0);
        mm1Var.addOnAttachStateChangeListener(new en0(this, mm1Var, (byte) 2));
        paint2.setColor(-10033409);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(am.O(1.0f));
        fm1 fm1Var = new fm1(mm1Var, (byte) 7);
        r63 r63Var = r63.h;
        this.Q = new fn(1.0f, fm1Var, 0L, 180L, r63Var);
        this.K = new fn(new fm1(mm1Var, (byte) 7), 320L, r63Var, 0);
        this.J = new fn(new fm1(mm1Var, (byte) 7), 320L, r63Var, 0);
        hxc hxcVar = new hxc(mm1Var, mm1Var);
        this.I = hxcVar;
        hxcVar.y = -1;
        x25.d(path, 1.0f, false);
        paint3.setStyle(style);
        paint3.setStrokeWidth(am.O(4.0f));
        paint3.setPathEffect(new CornerPathEffect(am.M(2.33f)));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, 0.0f, am.M(48.0f), am.M(48.0f), new int[]{16777215, jwb.r1(0.35f, 16777215), 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        paint.setShader(new LinearGradient(-am.M(10.0f), 0.0f, am.M(10.0f), 0.0f, new int[]{16777215, -2130706433, 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        e61 e61Var = new e61(mm1Var);
        this.Y = e61Var;
        e61Var.f = new gxc(this, (byte) 0);
        this.w0 = new fn(1.0f, new fm1(mm1Var, (byte) 7), 0L, 400L, r63Var);
    }

    public static int h() {
        return am.M(206.0f);
    }

    public final void a(float f) {
        if (this.F == null) {
            zxa zxaVar = new zxa(new eo4(this.C));
            this.F = zxaVar;
            aya ayaVar = new aya(f);
            ayaVar.a(0.55f);
            ayaVar.b(280.0f);
            zxaVar.m = ayaVar;
            this.F.f(0.001f);
            this.F.b(new exc(this, (byte) 0));
        }
        this.F.c(f);
    }

    public final void b() {
        mm1 mm1Var = this.a;
        if (mm1Var.isShown()) {
            am.Z3(mm1Var);
        }
        zxa zxaVar = this.Z;
        if (zxaVar != null) {
            zxaVar.d();
        }
        zxa zxaVar2 = new zxa(new eo4(this.a0));
        this.Z = zxaVar2;
        aya ayaVar = new aya(1.0f);
        ayaVar.a(0.55f);
        ayaVar.b(280.0f);
        zxaVar2.m = ayaVar;
        this.Z.f(0.001f);
        zxa zxaVar3 = this.Z;
        zxaVar3.a = -3.0f;
        zxaVar3.b(new exc(this, (byte) 2));
        this.Z.h();
    }

    public final void c(Canvas canvas, float f, float f2) {
        canvas.translate(0.0f, am.M(4.0f) * this.c0);
        e61 e61Var = this.Y;
        canvas.scale(gwb.z(this.c0, 0.012f, 1.0f, e61Var.a(0.025f) * this.a0), gwb.B(this.c0, 0.04f, 1.0f, e61Var.a(0.025f) * this.a0), (am.M(206.0f) / 2.0f) + f, f2 + am.M(70.0f));
    }

    public final void d(android.graphics.Canvas r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kxc.d(android.graphics.Canvas):void");
    }

    public final void e() {
        if (this.d0 != null) {
            return;
        }
        ixc ixcVar = new ixc(this, this.b);
        this.d0 = ixcVar;
        ixcVar.g(4969977, jwb.r1(0.125f, -11807239), 4969977, jwb.r1(0.75f, -11807239));
        this.d0.x.setStrokeWidth(am.O(2.0f));
        ixc ixcVar2 = this.d0;
        ixcVar2.t = 2.0f;
        ixcVar2.l(this.h);
        this.d0.D = true;
    }

    public final void f() {
        ValueAnimator valueAnimator = this.j0;
        if (valueAnimator != null) {
            this.j0 = null;
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
            fn fnVar = this.K;
            if (fnVar.i) {
                this.M = false;
                this.N = 0L;
            }
            fnVar.e(true, 1.0f);
            this.t = 0.0f;
            this.u.a.clear();
            po1 po1Var = this.k0;
            this.k0 = null;
            this.a.invalidate();
            if (po1Var != null) {
                am.g3(po1Var, 1L);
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
        jxc jxcVar = this.m;
        if (jxcVar != null) {
            if (!z) {
                f = 1.0f;
            }
            jxcVar.setAlpha(f);
        }
        this.a.invalidate();
    }

    public final void j() {
        this.x = -1;
        mm1 mm1Var = this.a;
        if (mm1Var.getParent() != null) {
            mm1Var.getParent().requestDisallowInterceptTouchEvent(false);
        }
        this.D = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.G = ofFloat;
        ofFloat.setDuration(350L);
        this.G.setInterpolator(r63.h);
        this.G.addUpdateListener(new nz1(this, (float) Math.IEEEremainder(this.A - g(), 6.283185307179586d), (float) Math.IEEEremainder(this.B - (this.k.F * 0.14f), 6.283185307179586d), (byte) 8));
        this.G.start();
        a(1.0f);
    }

    public final void k() {
        i(false);
        this.Q.e(true, 1.0f);
        if (this.x != -1) {
            mm1 mm1Var = this.a;
            if (mm1Var.getParent() != null) {
                mm1Var.getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        this.x = -1;
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G = null;
        }
        zxa zxaVar = this.F;
        if (zxaVar != null) {
            zxaVar.d();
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
        jxc jxcVar = this.m;
        if (jxcVar != null) {
            jxcVar.setScaleX(1.0f);
            this.m.setScaleY(1.0f);
        }
    }

    public final void l() {
        zxa zxaVar = this.b0;
        if (zxaVar != null) {
            zxaVar.d();
            this.b0 = null;
        }
        this.c0 = 0.0f;
        mm1 mm1Var = this.a;
        mm1Var.invalidate();
        if (mm1Var.getParent() instanceof View) {
            ((View) mm1Var.getParent()).invalidate();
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
        mm1 mm1Var = this.a;
        if (z2) {
            f();
            this.M = false;
            this.N = 0L;
            this.h0 = false;
            k();
            zxa zxaVar = this.Z;
            if (zxaVar != null) {
                zxaVar.d();
                this.Z = null;
            }
            this.a0 = 1.0f;
            mm1Var.invalidate();
            if (mm1Var.getParent() instanceof View) {
                ((View) mm1Var.getParent()).invalidate();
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
        fn fnVar = this.K;
        if (z4) {
            fnVar.e(true, 0.0f);
            this.M = false;
            this.N = 0L;
        } else if (z2) {
            fnVar.e(true, 1.0f);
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
            mm1Var.invalidate();
        }
        if (z6) {
            if (!this.h0) {
                this.P = SystemClock.elapsedRealtime();
            }
            fnVar.e(true, 0.0f);
            this.M = false;
            this.N = 0L;
        } else if (z5) {
            fnVar.e(true, 1.0f);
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
            ixc ixcVar = this.d0;
            ixcVar.v = 0L;
            if (ixcVar.d() || this.d0.c()) {
                ixc ixcVar2 = this.d0;
                ixcVar2.b = -1L;
                ixcVar2.c = -1L;
            }
            mm1Var.invalidate();
        } else {
            ixc ixcVar3 = this.d0;
            if (ixcVar3 != null && this.e0 == 0 && !ixcVar3.d() && !this.d0.c()) {
                this.d0.a();
                mm1Var.invalidate();
            }
        }
        if (z5) {
            i2 = jwb.w0(jwb.q7, this.b);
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
            mm1Var.invalidate();
        }
        if (z5) {
            M0 = jh6.M0(2131742470, null);
        } else if (z) {
            M0 = jh6.M0(2131742468, null);
        } else {
            M0 = jh6.M0(2131742469, null);
        }
        hxc hxcVar = this.I;
        if (z6) {
            hxcVar.h(10, M0, true);
        } else {
            hxcVar.i(10, M0);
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
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(c.p("Grams", u, 2131749237));
        int spanStart = spannableStringBuilder.getSpanStart(obj);
        int spanEnd = spannableStringBuilder.getSpanEnd(obj);
        spannableStringBuilder.removeSpan(obj);
        sl slVar = this.u0;
        if (spanStart > 0) {
            spannableStringBuilder.setSpan(CharacterStyle.wrap(slVar), 0, spanStart, 33);
        }
        if (spanEnd >= 0 && spanEnd < spannableStringBuilder.length()) {
            spannableStringBuilder.setSpan(CharacterStyle.wrap(slVar), spanEnd, spannableStringBuilder.length(), 33);
        }
        this.n0 = new ysb(spannableStringBuilder, 16.0f, am.o());
        String str3 = tL_messageActionGramTransfer.peer_address;
        Locale locale = Locale.US;
        String f = tzc.f(tzc.d(str3.toUpperCase(locale)));
        ysb ysbVar = new ysb("", 9.3f, am.q1("fonts/rmono.ttf"));
        ysbVar.l(2);
        this.o0 = ysbVar;
        ysbVar.p(f);
        if (TextUtils.isEmpty(str)) {
            this.p0 = null;
        } else {
            ysb ysbVar2 = new ysb("", 10.0f, Typeface.create(am.q1("fonts/rmono.ttf"), 1));
            this.p0 = ysbVar2;
            ysbVar2.p(TextUtils.ellipsize(am.M2(str.toUpperCase(locale)), this.p0.a, am.M(206.0f) - am.M(24.0f), TextUtils.TruncateAt.END));
        }
        Stack stack = this.d;
        ArrayList arrayList = this.c;
        stack.addAll(arrayList);
        arrayList.clear();
        if (TextUtils.isEmpty(tL_messageActionGramTransfer.comment)) {
            this.q0 = null;
            return;
        }
        ysb ysbVar3 = new ysb("", 12.0f, null);
        ysbVar3.l(Integer.MAX_VALUE);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        ysbVar3.a();
        ysbVar3.o(am.M(184.0f));
        this.q0 = ysbVar3;
        if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !this.m0) {
            StringBuilder sb = new StringBuilder(25);
            for (int i4 = 0; i4 < 25; i4++) {
                sb.append("a");
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sb.toString());
            ?? obj2 = new Object();
            obj2.a |= 256;
            spannableStringBuilder2.setSpan(new cvb(obj2, 0), 0, spannableStringBuilder2.length(), 33);
            this.q0.p(spannableStringBuilder2);
            qxa.c(mm1Var, this.q0.b, stack, arrayList);
            n(this.e);
            return;
        }
        ysbVar3.p(ay3.m(tL_messageActionGramTransfer.comment, ysbVar3.a.getFontMetricsInt(), false, null, 0));
    }

    public final void n(boolean z) {
        this.e = z;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((qxa) obj).invalidateSelf();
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
        jxc jxcVar = this.m;
        float f = this.A;
        float f2 = this.B;
        if (!z && !this.h0 && this.r == 0.0f && this.s == 0.0f && this.t == 0.0f) {
            z2 = false;
        }
        jxcVar.r = f;
        jxcVar.s = f2;
        jxcVar.w = z2;
        jxcVar.x = z;
    }

    public final void q() {
        if (this.h0 && this.S != 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.R = (((((float) (elapsedRealtime - this.S)) * 360.0f) / 4000.0f) + this.R) % 360.0f;
            this.S = elapsedRealtime;
        }
    }
}
