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
public final class dsc {
    public float A;
    public float B;
    public boolean D;
    public boolean E;
    public qsa F;
    public ValueAnimator G;
    public boolean H;
    public final asc I;
    public final mn J;
    public final mn K;
    public final Paint L;
    public boolean M;
    public long N;
    public final Paint O;
    public long P;
    public final mn Q;
    public float R;
    public long S;
    public int T;
    public int U;
    public int V;
    private final Path W;
    public final Paint X;
    public final v51 Y;
    public qsa Z;
    public final dm1 a;
    public float a0;
    public final wqb b;
    public qsa b0;
    public float c0;
    public bsc d0;
    public boolean e;
    public long e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public final Drawable i;
    public boolean i0;
    public ValueAnimator j0;
    public final muc k;
    public go1 k0;
    public final q49 l;
    public TLRPC.TL_messageActionGramTransfer l0;
    public csc m;
    public boolean m0;
    public boolean n;
    public qnb n0;
    public boolean o;
    public qnb o0;
    public float p;
    public qnb p0;
    public float q;
    public qnb q0;
    public float r;
    public boolean r0;
    public float s;
    public wl1 s0;
    public float t;
    public int t0;
    public final zl u0;
    public long v;
    public int v0;
    public final mn w0;
    public final yrc x0;
    public float y;
    public boolean y0;
    public float z;
    public final ArrayList c = new ArrayList();
    public final Stack d = new Stack();
    public final RectF f = new RectF();
    public final RectF g = new RectF();
    private final Path h = new Path();
    private final Path j = new Path();
    public final lxc u = new lxc();
    public final Rect w = new Rect();
    public int x = -1;
    public float C = 1.0f;

    public dsc(dm1 dm1Var, wqb wqbVar) {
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
        this.u0 = new zl(this, (byte) 3);
        this.v0 = -1;
        new Paint(1);
        new Paint(1);
        this.x0 = new Object();
        this.a = dm1Var;
        this.b = wqbVar;
        this.i = dm1Var.getResources().getDrawable(2131232831).mutate();
        Context context = dm1Var.getContext();
        muc mucVar = muc.H;
        if (mucVar == null) {
            mucVar = new muc(context.getApplicationContext());
            muc.H = mucVar;
        }
        this.k = mucVar;
        q49 q49Var = new q49(2131624352, hm.L(42.0f), hm.L(42.0f), false, null);
        this.l = q49Var;
        q49Var.M(dm1Var);
        q49Var.F(0);
        dm1Var.addOnAttachStateChangeListener(new vm0(this, dm1Var, (byte) 2));
        paint2.setColor(-10033409);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(hm.N(1.0f));
        wl1 wl1Var = new wl1(dm1Var, (byte) 7);
        r53 r53Var = r53.h;
        this.Q = new mn(1.0f, wl1Var, 0L, 180L, r53Var);
        this.K = new mn(new wl1(dm1Var, (byte) 7), 320L, r53Var, 0);
        this.J = new mn(new wl1(dm1Var, (byte) 7), 320L, r53Var, 0);
        asc ascVar = new asc(dm1Var, dm1Var);
        this.I = ascVar;
        ascVar.y = -1;
        oz4.d(path, 1.0f, false);
        paint3.setStyle(style);
        paint3.setStrokeWidth(hm.N(4.0f));
        paint3.setPathEffect(new CornerPathEffect(hm.L(2.33f)));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, 0.0f, hm.L(48.0f), hm.L(48.0f), new int[]{16777215, brb.p1(0.35f, 16777215), 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        paint.setShader(new LinearGradient(-hm.L(10.0f), 0.0f, hm.L(10.0f), 0.0f, new int[]{16777215, -2130706433, 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        v51 v51Var = new v51(dm1Var);
        this.Y = v51Var;
        v51Var.f = new zrc(this, (byte) 0);
        this.w0 = new mn(1.0f, new wl1(dm1Var, (byte) 7), 0L, 400L, r53Var);
    }

    public static int h() {
        return hm.L(206.0f);
    }

    public final void a(float f) {
        if (this.F == null) {
            qsa qsaVar = new qsa(new bm4(this.C));
            this.F = qsaVar;
            rsa rsaVar = new rsa(f);
            rsaVar.a(0.55f);
            rsaVar.b(280.0f);
            qsaVar.m = rsaVar;
            this.F.f(0.001f);
            this.F.b(new xrc(this, (byte) 0));
        }
        this.F.c(f);
    }

    public final void b() {
        dm1 dm1Var = this.a;
        if (dm1Var.isShown()) {
            hm.W3(dm1Var);
        }
        qsa qsaVar = this.Z;
        if (qsaVar != null) {
            qsaVar.d();
        }
        qsa qsaVar2 = new qsa(new bm4(this.a0));
        this.Z = qsaVar2;
        rsa rsaVar = new rsa(1.0f);
        rsaVar.a(0.55f);
        rsaVar.b(280.0f);
        qsaVar2.m = rsaVar;
        this.Z.f(0.001f);
        qsa qsaVar3 = this.Z;
        qsaVar3.a = -3.0f;
        qsaVar3.b(new xrc(this, (byte) 2));
        this.Z.h();
    }

    public final void c(Canvas canvas, float f, float f2) {
        canvas.translate(0.0f, hm.L(4.0f) * this.c0);
        v51 v51Var = this.Y;
        canvas.scale(yqb.z(this.c0, 0.012f, 1.0f, v51Var.a(0.025f) * this.a0), yqb.B(this.c0, 0.04f, 1.0f, v51Var.a(0.025f) * this.a0), (hm.L(206.0f) / 2.0f) + f, f2 + hm.L(70.0f));
    }

    public final void d(android.graphics.Canvas r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dsc.d(android.graphics.Canvas):void");
    }

    public final void e() {
        if (this.d0 != null) {
            return;
        }
        bsc bscVar = new bsc(this, this.b);
        this.d0 = bscVar;
        bscVar.g(4969977, brb.p1(0.125f, -11807239), 4969977, brb.p1(0.75f, -11807239));
        this.d0.x.setStrokeWidth(hm.N(2.0f));
        bsc bscVar2 = this.d0;
        bscVar2.t = 2.0f;
        bscVar2.l(this.h);
        this.d0.D = true;
    }

    public final void f() {
        ValueAnimator valueAnimator = this.j0;
        if (valueAnimator != null) {
            this.j0 = null;
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
            mn mnVar = this.K;
            if (mnVar.i) {
                this.M = false;
                this.N = 0L;
            }
            mnVar.e(true, 1.0f);
            this.t = 0.0f;
            this.u.a.clear();
            go1 go1Var = this.k0;
            this.k0 = null;
            this.a.invalidate();
            if (go1Var != null) {
                hm.d3(go1Var, 1L);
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
        csc cscVar = this.m;
        if (cscVar != null) {
            if (!z) {
                f = 1.0f;
            }
            cscVar.setAlpha(f);
        }
        this.a.invalidate();
    }

    public final void j() {
        this.x = -1;
        dm1 dm1Var = this.a;
        if (dm1Var.getParent() != null) {
            dm1Var.getParent().requestDisallowInterceptTouchEvent(false);
        }
        this.D = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.G = ofFloat;
        ofFloat.setDuration(350L);
        this.G.setInterpolator(r53.h);
        this.G.addUpdateListener(new gz1(this, (float) Math.IEEEremainder(this.A - g(), 6.283185307179586d), (float) Math.IEEEremainder(this.B - (this.k.F * 0.14f), 6.283185307179586d), (byte) 7));
        this.G.start();
        a(1.0f);
    }

    public final void k() {
        i(false);
        this.Q.e(true, 1.0f);
        if (this.x != -1) {
            dm1 dm1Var = this.a;
            if (dm1Var.getParent() != null) {
                dm1Var.getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        this.x = -1;
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G = null;
        }
        qsa qsaVar = this.F;
        if (qsaVar != null) {
            qsaVar.d();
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
        csc cscVar = this.m;
        if (cscVar != null) {
            cscVar.setScaleX(1.0f);
            this.m.setScaleY(1.0f);
        }
    }

    public final void l() {
        qsa qsaVar = this.b0;
        if (qsaVar != null) {
            qsaVar.d();
            this.b0 = null;
        }
        this.c0 = 0.0f;
        dm1 dm1Var = this.a;
        dm1Var.invalidate();
        if (dm1Var.getParent() instanceof View) {
            ((View) dm1Var.getParent()).invalidate();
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
        dm1 dm1Var = this.a;
        if (z2) {
            f();
            this.M = false;
            this.N = 0L;
            this.h0 = false;
            k();
            qsa qsaVar = this.Z;
            if (qsaVar != null) {
                qsaVar.d();
                this.Z = null;
            }
            this.a0 = 1.0f;
            dm1Var.invalidate();
            if (dm1Var.getParent() instanceof View) {
                ((View) dm1Var.getParent()).invalidate();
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
        mn mnVar = this.K;
        if (z4) {
            mnVar.e(true, 0.0f);
            this.M = false;
            this.N = 0L;
        } else if (z2) {
            mnVar.e(true, 1.0f);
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
            dm1Var.invalidate();
        }
        if (z6) {
            if (!this.h0) {
                this.P = SystemClock.elapsedRealtime();
            }
            mnVar.e(true, 0.0f);
            this.M = false;
            this.N = 0L;
        } else if (z5) {
            mnVar.e(true, 1.0f);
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
            bsc bscVar = this.d0;
            bscVar.v = 0L;
            if (bscVar.d() || this.d0.c()) {
                bsc bscVar2 = this.d0;
                bscVar2.b = -1L;
                bscVar2.c = -1L;
            }
            dm1Var.invalidate();
        } else {
            bsc bscVar3 = this.d0;
            if (bscVar3 != null && this.e0 == 0 && !bscVar3.d() && !this.d0.c()) {
                this.d0.a();
                dm1Var.invalidate();
            }
        }
        if (z5) {
            i2 = brb.v0(brb.q7, this.b);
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
            dm1Var.invalidate();
        }
        if (z5) {
            M0 = nd6.M0(2131742578, null);
        } else if (z) {
            M0 = nd6.M0(2131742576, null);
        } else {
            M0 = nd6.M0(2131742577, null);
        }
        asc ascVar = this.I;
        if (z6) {
            ascVar.h(10, M0, true);
        } else {
            ascVar.i(10, M0);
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
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(c.p("Grams", u, 2131749229));
        int spanStart = spannableStringBuilder.getSpanStart(obj);
        int spanEnd = spannableStringBuilder.getSpanEnd(obj);
        spannableStringBuilder.removeSpan(obj);
        zl zlVar = this.u0;
        if (spanStart > 0) {
            spannableStringBuilder.setSpan(CharacterStyle.wrap(zlVar), 0, spanStart, 33);
        }
        if (spanEnd >= 0 && spanEnd < spannableStringBuilder.length()) {
            spannableStringBuilder.setSpan(CharacterStyle.wrap(zlVar), spanEnd, spannableStringBuilder.length(), 33);
        }
        this.n0 = new qnb(spannableStringBuilder, 16.0f, hm.o());
        String str3 = tL_messageActionGramTransfer.peer_address;
        Locale locale = Locale.US;
        String f = kuc.f(kuc.d(str3.toUpperCase(locale)));
        qnb qnbVar = new qnb("", 9.3f, hm.n1("fonts/rmono.ttf"));
        qnbVar.l(2);
        this.o0 = qnbVar;
        qnbVar.p(f);
        if (TextUtils.isEmpty(str)) {
            this.p0 = null;
        } else {
            qnb qnbVar2 = new qnb("", 10.0f, Typeface.create(hm.n1("fonts/rmono.ttf"), 1));
            this.p0 = qnbVar2;
            qnbVar2.p(TextUtils.ellipsize(hm.J2(str.toUpperCase(locale)), this.p0.a, hm.L(206.0f) - hm.L(24.0f), TextUtils.TruncateAt.END));
        }
        Stack stack = this.d;
        ArrayList arrayList = this.c;
        stack.addAll(arrayList);
        arrayList.clear();
        if (TextUtils.isEmpty(tL_messageActionGramTransfer.comment)) {
            this.q0 = null;
            return;
        }
        qnb qnbVar3 = new qnb("", 12.0f, null);
        qnbVar3.l(Integer.MAX_VALUE);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        qnbVar3.a();
        qnbVar3.o(hm.L(184.0f));
        this.q0 = qnbVar3;
        if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !this.m0) {
            StringBuilder sb = new StringBuilder(25);
            for (int i4 = 0; i4 < 25; i4++) {
                sb.append("a");
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sb.toString());
            ?? obj2 = new Object();
            obj2.a |= 256;
            spannableStringBuilder2.setSpan(new tpb(obj2, 0), 0, spannableStringBuilder2.length(), 33);
            this.q0.p(spannableStringBuilder2);
            isa.c(dm1Var, this.q0.b, stack, arrayList);
            n(this.e);
            return;
        }
        qnbVar3.p(uw3.m(tL_messageActionGramTransfer.comment, qnbVar3.a.getFontMetricsInt(), false, null, 0));
    }

    public final void n(boolean z) {
        this.e = z;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((isa) obj).invalidateSelf();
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
        csc cscVar = this.m;
        float f = this.A;
        float f2 = this.B;
        if (!z && !this.h0 && this.r == 0.0f && this.s == 0.0f && this.t == 0.0f) {
            z2 = false;
        }
        cscVar.r = f;
        cscVar.s = f2;
        cscVar.w = z2;
        cscVar.x = z;
    }

    public final void q() {
        if (this.h0 && this.S != 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.R = (((((float) (elapsedRealtime - this.S)) * 360.0f) / 4000.0f) + this.R) % 360.0f;
            this.S = elapsedRealtime;
        }
    }
}
