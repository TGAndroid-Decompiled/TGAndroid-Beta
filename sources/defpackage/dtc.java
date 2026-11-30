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
public final class dtc {
    public float A;
    public float B;
    public boolean D;
    public boolean E;
    public pta F;
    public ValueAnimator G;
    public boolean H;
    public final atc I;
    public final mm J;
    public final mm K;
    public final Paint L;
    public boolean M;
    public long N;
    public final Paint O;
    public long P;
    public final mm Q;
    public float R;
    public long S;
    public int T;
    public int U;
    public int V;
    private final Path W;
    public final Paint X;
    public final w41 Y;
    public pta Z;
    public final fl1 a;
    public float a0;
    public final trb b;
    public pta b0;
    public float c0;
    public btc d0;
    public boolean e;
    public long e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public final Drawable i;
    public boolean i0;
    public ValueAnimator j0;
    public final nvc k;
    public in1 k0;
    public final p59 l;
    public TLRPC.TL_messageActionGramTransfer l0;
    public ctc m;
    public boolean m0;
    public boolean n;
    public mob n0;
    public boolean o;
    public mob o0;
    public float p;
    public mob p0;
    public float q;
    public mob q0;
    public float r;
    public boolean r0;
    public float s;
    public yk1 s0;
    public float t;
    public int t0;
    public final zk u0;
    public long v;
    public int v0;
    public final mm w0;
    public final ysc x0;
    public float y;
    public boolean y0;
    public float z;
    public final ArrayList c = new ArrayList();
    public final Stack d = new Stack();
    public final RectF f = new RectF();
    public final RectF g = new RectF();
    private final Path h = new Path();
    private final Path j = new Path();
    public final myc u = new myc();
    public final Rect w = new Rect();
    public int x = -1;
    public float C = 1.0f;

    public dtc(fl1 fl1Var, trb trbVar) {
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
        this.u0 = new zk(this, (byte) 3);
        this.v0 = -1;
        new Paint(1);
        new Paint(1);
        this.x0 = new Object();
        this.a = fl1Var;
        this.b = trbVar;
        this.i = fl1Var.getResources().getDrawable(2131232833).mutate();
        Context context = fl1Var.getContext();
        nvc nvcVar = nvc.H;
        if (nvcVar == null) {
            nvcVar = new nvc(context.getApplicationContext());
            nvc.H = nvcVar;
        }
        this.k = nvcVar;
        p59 p59Var = new p59(2131624354, hl.M(42.0f), hl.M(42.0f), false, null);
        this.l = p59Var;
        p59Var.M(fl1Var);
        p59Var.F(0);
        fl1Var.addOnAttachStateChangeListener(new vl0(this, fl1Var, (byte) 2));
        paint2.setColor(-10033409);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(hl.O(1.0f));
        yk1 yk1Var = new yk1(fl1Var, (byte) 7);
        v43 v43Var = v43.h;
        this.Q = new mm(1.0f, yk1Var, 0L, 180L, v43Var);
        this.K = new mm(new yk1(fl1Var, (byte) 7), 320L, v43Var, 0);
        this.J = new mm(new yk1(fl1Var, (byte) 7), 320L, v43Var, 0);
        atc atcVar = new atc(fl1Var, fl1Var);
        this.I = atcVar;
        atcVar.y = -1;
        nz4.d(path, 1.0f, false);
        paint3.setStyle(style);
        paint3.setStrokeWidth(hl.O(4.0f));
        paint3.setPathEffect(new CornerPathEffect(hl.M(2.33f)));
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint3.setShader(new LinearGradient(0.0f, 0.0f, hl.M(48.0f), hl.M(48.0f), new int[]{16777215, xrb.p1(0.35f, 16777215), 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        paint.setShader(new LinearGradient(-hl.M(10.0f), 0.0f, hl.M(10.0f), 0.0f, new int[]{16777215, -2130706433, 16777215}, new float[]{0.0f, 0.5f, 1.0f}, tileMode));
        w41 w41Var = new w41(fl1Var);
        this.Y = w41Var;
        w41Var.f = new zsc(this, (byte) 0);
        this.w0 = new mm(1.0f, new yk1(fl1Var, (byte) 7), 0L, 400L, v43Var);
    }

    public static int h() {
        return hl.M(206.0f);
    }

    public final void a(float f) {
        if (this.F == null) {
            pta ptaVar = new pta(new yl4(this.C));
            this.F = ptaVar;
            qta qtaVar = new qta(f);
            qtaVar.a(0.55f);
            qtaVar.b(280.0f);
            ptaVar.m = qtaVar;
            this.F.f(0.001f);
            this.F.b(new xsc(this, (byte) 0));
        }
        this.F.c(f);
    }

    public final void b() {
        fl1 fl1Var = this.a;
        if (fl1Var.isShown()) {
            hl.X3(fl1Var);
        }
        pta ptaVar = this.Z;
        if (ptaVar != null) {
            ptaVar.d();
        }
        pta ptaVar2 = new pta(new yl4(this.a0));
        this.Z = ptaVar2;
        qta qtaVar = new qta(1.0f);
        qtaVar.a(0.55f);
        qtaVar.b(280.0f);
        ptaVar2.m = qtaVar;
        this.Z.f(0.001f);
        pta ptaVar3 = this.Z;
        ptaVar3.a = -3.0f;
        ptaVar3.b(new xsc(this, (byte) 2));
        this.Z.h();
    }

    public final void c(Canvas canvas, float f, float f2) {
        canvas.translate(0.0f, hl.M(4.0f) * this.c0);
        w41 w41Var = this.Y;
        canvas.scale(irb.A(this.c0, 0.012f, 1.0f, w41Var.a(0.025f) * this.a0), irb.B(this.c0, 0.04f, 1.0f, w41Var.a(0.025f) * this.a0), (hl.M(206.0f) / 2.0f) + f, f2 + hl.M(70.0f));
    }

    public final void d(android.graphics.Canvas r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dtc.d(android.graphics.Canvas):void");
    }

    public final void e() {
        if (this.d0 != null) {
            return;
        }
        btc btcVar = new btc(this, this.b);
        this.d0 = btcVar;
        btcVar.g(4969977, xrb.p1(0.125f, -11807239), 4969977, xrb.p1(0.75f, -11807239));
        this.d0.x.setStrokeWidth(hl.O(2.0f));
        btc btcVar2 = this.d0;
        btcVar2.t = 2.0f;
        btcVar2.l(this.h);
        this.d0.D = true;
    }

    public final void f() {
        ValueAnimator valueAnimator = this.j0;
        if (valueAnimator != null) {
            this.j0 = null;
            valueAnimator.removeAllListeners();
            valueAnimator.cancel();
            mm mmVar = this.K;
            if (mmVar.i) {
                this.M = false;
                this.N = 0L;
            }
            mmVar.e(true, 1.0f);
            this.t = 0.0f;
            this.u.a.clear();
            in1 in1Var = this.k0;
            this.k0 = null;
            this.a.invalidate();
            if (in1Var != null) {
                hl.e3(in1Var, 1L);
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
        ctc ctcVar = this.m;
        if (ctcVar != null) {
            if (!z) {
                f = 1.0f;
            }
            ctcVar.setAlpha(f);
        }
        this.a.invalidate();
    }

    public final void j() {
        this.x = -1;
        fl1 fl1Var = this.a;
        if (fl1Var.getParent() != null) {
            fl1Var.getParent().requestDisallowInterceptTouchEvent(false);
        }
        this.D = true;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.G = ofFloat;
        ofFloat.setDuration(350L);
        this.G.setInterpolator(v43.h);
        this.G.addUpdateListener(new jy1(this, (float) Math.IEEEremainder(this.A - g(), 6.283185307179586d), (float) Math.IEEEremainder(this.B - (this.k.F * 0.14f), 6.283185307179586d), (byte) 7));
        this.G.start();
        a(1.0f);
    }

    public final void k() {
        i(false);
        this.Q.e(true, 1.0f);
        if (this.x != -1) {
            fl1 fl1Var = this.a;
            if (fl1Var.getParent() != null) {
                fl1Var.getParent().requestDisallowInterceptTouchEvent(false);
            }
        }
        this.x = -1;
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.G = null;
        }
        pta ptaVar = this.F;
        if (ptaVar != null) {
            ptaVar.d();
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
        ctc ctcVar = this.m;
        if (ctcVar != null) {
            ctcVar.setScaleX(1.0f);
            this.m.setScaleY(1.0f);
        }
    }

    public final void l() {
        pta ptaVar = this.b0;
        if (ptaVar != null) {
            ptaVar.d();
            this.b0 = null;
        }
        this.c0 = 0.0f;
        fl1 fl1Var = this.a;
        fl1Var.invalidate();
        if (fl1Var.getParent() instanceof View) {
            ((View) fl1Var.getParent()).invalidate();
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
        fl1 fl1Var = this.a;
        if (z2) {
            f();
            this.M = false;
            this.N = 0L;
            this.h0 = false;
            k();
            pta ptaVar = this.Z;
            if (ptaVar != null) {
                ptaVar.d();
                this.Z = null;
            }
            this.a0 = 1.0f;
            fl1Var.invalidate();
            if (fl1Var.getParent() instanceof View) {
                ((View) fl1Var.getParent()).invalidate();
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
        mm mmVar = this.K;
        if (z4) {
            mmVar.e(true, 0.0f);
            this.M = false;
            this.N = 0L;
        } else if (z2) {
            mmVar.e(true, 1.0f);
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
            fl1Var.invalidate();
        }
        if (z6) {
            if (!this.h0) {
                this.P = SystemClock.elapsedRealtime();
            }
            mmVar.e(true, 0.0f);
            this.M = false;
            this.N = 0L;
        } else if (z5) {
            mmVar.e(true, 1.0f);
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
            btc btcVar = this.d0;
            btcVar.v = 0L;
            if (btcVar.d() || this.d0.c()) {
                btc btcVar2 = this.d0;
                btcVar2.b = -1L;
                btcVar2.c = -1L;
            }
            fl1Var.invalidate();
        } else {
            btc btcVar3 = this.d0;
            if (btcVar3 != null && this.e0 == 0 && !btcVar3.d() && !this.d0.c()) {
                this.d0.a();
                fl1Var.invalidate();
            }
        }
        if (z5) {
            i2 = xrb.v0(xrb.q7, this.b);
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
            fl1Var.invalidate();
        }
        if (z5) {
            M0 = xd6.M0(2131742543, null);
        } else if (z) {
            M0 = xd6.M0(2131742541, null);
        } else {
            M0 = xd6.M0(2131742542, null);
        }
        atc atcVar = this.I;
        if (z6) {
            atcVar.h(10, M0, true);
        } else {
            atcVar.i(10, M0);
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
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(c.p("Grams", u, 2131749253));
        int spanStart = spannableStringBuilder.getSpanStart(obj);
        int spanEnd = spannableStringBuilder.getSpanEnd(obj);
        spannableStringBuilder.removeSpan(obj);
        zk zkVar = this.u0;
        if (spanStart > 0) {
            spannableStringBuilder.setSpan(CharacterStyle.wrap(zkVar), 0, spanStart, 33);
        }
        if (spanEnd >= 0 && spanEnd < spannableStringBuilder.length()) {
            spannableStringBuilder.setSpan(CharacterStyle.wrap(zkVar), spanEnd, spannableStringBuilder.length(), 33);
        }
        this.n0 = new mob(spannableStringBuilder, 16.0f, hl.o());
        String str3 = tL_messageActionGramTransfer.peer_address;
        Locale locale = Locale.US;
        String f = lvc.f(lvc.d(str3.toUpperCase(locale)));
        mob mobVar = new mob("", 9.3f, hl.o1("fonts/rmono.ttf"));
        mobVar.l(2);
        this.o0 = mobVar;
        mobVar.p(f);
        if (TextUtils.isEmpty(str)) {
            this.p0 = null;
        } else {
            mob mobVar2 = new mob("", 10.0f, Typeface.create(hl.o1("fonts/rmono.ttf"), 1));
            this.p0 = mobVar2;
            mobVar2.p(TextUtils.ellipsize(hl.K2(str.toUpperCase(locale)), this.p0.a, hl.M(206.0f) - hl.M(24.0f), TextUtils.TruncateAt.END));
        }
        Stack stack = this.d;
        ArrayList arrayList = this.c;
        stack.addAll(arrayList);
        arrayList.clear();
        if (TextUtils.isEmpty(tL_messageActionGramTransfer.comment)) {
            this.q0 = null;
            return;
        }
        mob mobVar3 = new mob("", 12.0f, null);
        mobVar3.l(Integer.MAX_VALUE);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        mobVar3.a();
        mobVar3.o(hl.M(184.0f));
        this.q0 = mobVar3;
        if ((tL_messageActionGramTransfer.comment_encrypted || tL_messageActionGramTransfer.comment_encrypted_preparing) && !this.m0) {
            StringBuilder sb = new StringBuilder(25);
            for (int i4 = 0; i4 < 25; i4++) {
                sb.append("a");
            }
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(sb.toString());
            ?? obj2 = new Object();
            obj2.a |= 256;
            spannableStringBuilder2.setSpan(new qqb(obj2, 0), 0, spannableStringBuilder2.length(), 33);
            this.q0.p(spannableStringBuilder2);
            hta.c(fl1Var, this.q0.b, stack, arrayList);
            n(this.e);
            return;
        }
        mobVar3.p(bw3.m(tL_messageActionGramTransfer.comment, mobVar3.a.getFontMetricsInt(), false, null, 0));
    }

    public final void n(boolean z) {
        this.e = z;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((hta) obj).invalidateSelf();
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
        ctc ctcVar = this.m;
        float f = this.A;
        float f2 = this.B;
        if (!z && !this.h0 && this.r == 0.0f && this.s == 0.0f && this.t == 0.0f) {
            z2 = false;
        }
        ctcVar.r = f;
        ctcVar.s = f2;
        ctcVar.w = z2;
        ctcVar.x = z;
    }

    public final void q() {
        if (this.h0 && this.S != 0) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.R = (((((float) (elapsedRealtime - this.S)) * 360.0f) / 4000.0f) + this.R) % 360.0f;
            this.S = elapsedRealtime;
        }
    }
}
