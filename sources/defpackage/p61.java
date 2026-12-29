package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.RadialProgressView;
public abstract class p61 implements o8 {
    public mie A;
    public StaticLayout B;
    public boolean C;
    public boolean D;
    public int E;
    public final sn F;
    public cl2 G;
    public o61 H;
    public int I;
    public int J;
    public int K;
    public mie L;
    public StaticLayout M;
    public float N;
    public boolean O;
    public n45 P;
    public boolean Q;
    public ColorMatrixColorFilter R;
    public CornerPathEffect S;
    private Path T;
    public mie U;
    private final Path V;
    public b5b W;
    public int X;
    public RadialProgressView Y;
    public float Z;
    public final z92 a;
    public uh6 a0;
    public final Paint b = new Paint(1);
    public boolean b0;
    public final int c;
    public boolean c0;
    public final ule d;
    public boolean d0;
    public final ImageReceiver e;
    public kza e0;
    public final TextPaint f;
    public boolean f0;
    public final TextPaint g;
    public final TextPaint h;
    public dc7 i;
    public boolean j;
    public float k;
    public float l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public final RectF s;
    public final RectF t;
    public float u;
    public float v;
    public float w;
    public float x;
    public StaticLayout y;
    public Paint z;

    public p61(z92 z92Var, int i, ule uleVar) {
        TextPaint textPaint = new TextPaint(1);
        this.f = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.g = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.h = textPaint3;
        this.s = new RectF();
        this.t = new RectF();
        this.C = false;
        this.D = false;
        this.O = true;
        this.V = new Path();
        this.a = z92Var;
        this.c = i;
        this.d = uleVar;
        this.e = z92Var.getPhotoImage();
        this.F = new sn(z92Var, 0L, 320L, i63.h);
        textPaint.setTextSize(TypedValue.applyDimension(1, 16.0f, z92Var.getResources().getDisplayMetrics()));
        textPaint3.setTextSize(TypedValue.applyDimension(1, 15.0f, z92Var.getResources().getDisplayMetrics()));
        textPaint2.setTextSize(TypedValue.applyDimension(1, 15.0f, z92Var.getResources().getDisplayMetrics()));
    }

    public static float H(StaticLayout staticLayout) {
        float f = 0.0f;
        for (int i = 0; i < staticLayout.getLineCount(); i++) {
            float ceil = (int) Math.ceil(staticLayout.getLineWidth(i));
            if (ceil > f) {
                f = ceil;
            }
        }
        return f;
    }

    public boolean A() {
        return this.j;
    }

    public boolean B() {
        return !this.j;
    }

    public boolean C() {
        return this instanceof a18;
    }

    public boolean D() {
        return false;
    }

    public boolean E(float f, float f2) {
        return false;
    }

    public boolean F(dc7 dc7Var) {
        if (dc7Var.D == 31) {
            return true;
        }
        return false;
    }

    public boolean G() {
        return false;
    }

    public abstract void I(dc7 dc7Var, mm1 mm1Var);

    public boolean J(float f, float f2, MotionEvent motionEvent) {
        return false;
    }

    public void K(dc7 dc7Var, mm1 mm1Var) {
        qu5 qu5Var;
        if (mm1Var == null) {
            return;
        }
        if (dc7Var.D == 21 && (qu5Var = (qu5) mk7.w1(this.c).t4.get(dc7Var.k.local_id)) != null && qu5Var.a0 != 1.0f) {
            qu5Var.a();
            return;
        }
        z92 z92Var = this.a;
        mm1Var.q(z92Var);
        z92Var.playSoundEffect(0);
    }

    public boolean L() {
        return !(this instanceof a18);
    }

    public final void M(boolean z) {
        z92 z92Var = this.a;
        View view = z92Var.H0;
        this.d0 = z;
        view.setPressed(z);
        z92Var.getBounce().c(z);
    }

    public final void N(TL_stars.StarGift starGift) {
        n45 n45Var = this.P;
        if (n45Var == null) {
            n45Var = new n45(this.d, this.a, false);
            this.P = n45Var;
        }
        n45Var.d((jsc) h7b.i(starGift.attributes, jsc.class));
        this.P.e((psc) h7b.i(starGift.attributes, psc.class));
    }

    public final void O(dc7 dc7Var, TLRPC.Document document, Object obj) {
        ImageReceiver imageReceiver = this.e;
        imageReceiver.y0 = true;
        tqb f = bt3.f(document, yle.U6, 0.3f, null);
        imageReceiver.L(0);
        au5 b = au5.b(document);
        Locale locale = Locale.US;
        this.e.b0(b, mob.j(dc7Var.m1, "160_160_nr_messageId="), f, "tgs", obj, 1);
    }

    public abstract void P(dc7 dc7Var, boolean z);

    public final void Q(float f, float f2, float f3) {
        this.u = f;
        this.v = f2;
        this.x = f3;
        this.w = f3;
        this.e.g0(this.k + f, this.l + f2, f3, f3);
    }

    public final void R(boolean z) {
        b5b b5bVar = this.W;
        if (b5bVar != null && z != b5bVar.g) {
            b5bVar.g = z;
            if (z) {
                b5bVar.Q = System.currentTimeMillis();
                return;
            }
            for (int i = 0; i < this.W.n.size(); i++) {
                a5b a5bVar = (a5b) this.W.n.get(i);
                a5bVar.a = (System.currentTimeMillis() - this.W.Q) + a5bVar.a;
            }
            this.a.invalidate();
        }
    }

    public boolean S() {
        return false;
    }

    public void T(dc7 dc7Var) {
        if (dc7Var.D == 31) {
            this.n = Math.min(this.n, nm.M(192.0f));
            this.o = nm.M(78.0f);
        }
    }

    public boolean U(Drawable drawable) {
        if (drawable == this.a0) {
            return true;
        }
        return false;
    }

    @Override
    public final void b(android.graphics.Canvas r28) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p61.b(android.graphics.Canvas):void");
    }

    @Override
    public final void c() {
        o61 o61Var = this.H;
        if (o61Var != null) {
            nn.release(o61Var.i.a, o61Var.h);
        }
        R(true);
    }

    @Override
    public final void d(RectF rectF) {
        o61 o61Var;
        rectF.set(0.0f, 0.0f, this.n, getHeight());
        dc7 dc7Var = this.i;
        if (dc7Var != null && dc7Var.D == 18 && !this.D && (o61Var = this.H) != null && this.E > 0) {
            rectF.bottom -= (1.0f - this.F.e(!this.D)) * (o61Var.d.getHeight() - this.E);
        }
        this.s.set(rectF);
    }

    @Override
    public final float f(int i) {
        float f;
        if (this.j) {
            f = 4.0f;
        } else {
            f = 12.0f;
        }
        return i + nm.M(f);
    }

    @Override
    public final boolean g(float f, float f2, MotionEvent motionEvent) {
        boolean z;
        o61 o61Var;
        o61 o61Var2;
        o61 o61Var3;
        dc7 dc7Var = this.i;
        boolean z2 = false;
        if (dc7Var == null) {
            return false;
        }
        float x = motionEvent.getX() - f;
        float y = motionEvent.getY() - f2;
        z92 z92Var = this.a;
        mm1 delegate = z92Var.getDelegate();
        int action = motionEvent.getAction();
        ImageReceiver imageReceiver = this.e;
        RectF rectF = this.t;
        RectF rectF2 = this.s;
        if (action == 0) {
            if (delegate != null) {
                if (imageReceiver.G(this.k + x, this.l + y)) {
                    this.b0 = true;
                    z = true;
                } else {
                    z = false;
                }
                if (E(x, y)) {
                    this.b0 = true;
                    z = true;
                }
                o61 o61Var4 = this.H;
                if (o61Var4 != null && this.D) {
                    RectF rectF3 = nm.P;
                    float f3 = o61Var4.a;
                    rectF3.set(f3, o61Var4.b, o61Var4.d.getWidth() + f3, this.H.b + o61Var3.d.getHeight());
                    if (rectF3.contains(x, y)) {
                        this.c0 = true;
                        z = true;
                    }
                }
                if (this.M != null && !D() && (rectF.contains(x, y) || (this.O && rectF2.contains(x, y)))) {
                    M(true);
                    z = true;
                }
                if (!z && m()) {
                    this.c0 = true;
                    z = true;
                }
                if (z) {
                    z92Var.t();
                }
            }
            z = false;
        } else {
            if (motionEvent.getAction() != 2) {
                z92Var.m();
            }
            if (this.c0) {
                int action2 = motionEvent.getAction();
                if (action2 != 1) {
                    if (action2 != 2) {
                        if (action2 == 3) {
                            this.c0 = false;
                            z92Var.getBounce().c(false);
                        }
                    } else {
                        o61 o61Var5 = this.H;
                        if (o61Var5 != null && this.D) {
                            RectF rectF4 = nm.P;
                            float f4 = o61Var5.a;
                            rectF4.set(f4, o61Var5.b, o61Var5.d.getWidth() + f4, this.H.b + o61Var.d.getHeight());
                            if (!rectF4.contains(x, y)) {
                                this.c0 = false;
                            }
                        } else {
                            this.c0 = false;
                        }
                        z = true;
                    }
                } else {
                    View view = z92Var.H0;
                    this.c0 = false;
                    view.setPressed(false);
                    z92Var.getBounce().c(false);
                    if (delegate != null && dc7Var.C != null && m()) {
                        delegate.M(z92Var, dc7Var.S1());
                    } else if (this.D && !this.C && this.H != null) {
                        s(nm.M(24.0f));
                        return true;
                    }
                }
            } else if (this.d0) {
                int action3 = motionEvent.getAction();
                if (action3 != 1) {
                    if (action3 != 2) {
                        if (action3 == 3) {
                            this.b0 = false;
                            M(false);
                        }
                    } else if (!rectF.contains(x, y) && !rectF2.contains(x, y)) {
                        M(false);
                    }
                } else {
                    this.b0 = false;
                    M(false);
                    I(dc7Var, delegate);
                }
            } else if (this.b0) {
                int action4 = motionEvent.getAction();
                if (action4 != 1) {
                    if (action4 != 2) {
                        if (action4 == 3) {
                            this.b0 = false;
                        }
                    } else if (this.j) {
                        if (!rectF2.contains(x, y)) {
                            this.b0 = false;
                        }
                    } else if (!imageReceiver.G(this.k + x, this.l + y)) {
                        this.b0 = false;
                    }
                } else {
                    this.b0 = false;
                    if (this.D && !this.C && this.H != null) {
                        s(nm.M(16.0f));
                        return true;
                    }
                    K(dc7Var, delegate);
                }
            }
            z = false;
        }
        if (!z && (motionEvent.getAction() == 0 || (this.e0 != null && motionEvent.getAction() == 1))) {
            o61 o61Var6 = this.H;
            if (o61Var6 != null && !o61Var6.f.isEmpty() && !this.f0) {
                ArrayList arrayList = this.H.f;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    Object obj = arrayList.get(i);
                    i++;
                    kza kzaVar = (kza) obj;
                    Rect bounds = kzaVar.getBounds();
                    o61 o61Var7 = this.H;
                    if (bounds.contains((int) (x - o61Var7.a), (int) (y - o61Var7.b))) {
                        if (motionEvent.getAction() == 0) {
                            this.e0 = kzaVar;
                        } else {
                            kza kzaVar2 = this.e0;
                            if (kzaVar == kzaVar2) {
                                this.f0 = true;
                                kzaVar2.q = new n61(this, this.H, (byte) 0);
                                this.e0.j((int) (x - o61Var2.a), (int) (y - o61Var2.b), (float) Math.sqrt(Math.pow(o61Var2.d.getHeight(), 2.0d) + Math.pow(o61Var2.d.getWidth(), 2.0d)), false);
                                z92Var.invalidate();
                            }
                        }
                        z2 = true;
                    }
                }
            }
            z = z2;
        }
        if (!z) {
            return J(x, y, motionEvent);
        }
        return z;
    }

    @Override
    public final float getHeight() {
        if (this.j) {
            return this.p;
        }
        return this.n + this.r;
    }

    @Override
    public final float getWidth() {
        return this.n;
    }

    @Override
    public final void h() {
        o61 o61Var = this.H;
        if (o61Var != null) {
            o61Var.h = nn.update(0, (View) o61Var.i.a, false, o61Var.h, o61Var.d);
        }
        R(false);
    }

    @Override
    public boolean i() {
        return true;
    }

    @Override
    public int j() {
        if (this.j) {
            return nm.M(6.0f);
        }
        return nm.M(14.0f) - this.m;
    }

    @Override
    public void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.drawRoundRect(rectF, nm.M(20.0f), nm.M(20.0f), paint);
    }

    public abstract void l(CharSequence charSequence);

    public boolean m() {
        return false;
    }

    public final void n(CharSequence charSequence, SpannableStringBuilder spannableStringBuilder, CharSequence charSequence2, boolean z, CharSequence charSequence3, int i, String str, int i2, boolean z2) {
        CharSequence charSequence4 = charSequence2;
        int x = i2 - (x() + nm.M(16.0f));
        if (charSequence != null) {
            TextPaint textPaint = this.f;
            textPaint.setTextSize(nm.M(z()));
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
            valueOf.setSpan(new s6f(nm.o()), 0, valueOf.length(), 33);
            this.y = new StaticLayout(valueOf, textPaint, x, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            this.y = null;
        }
        this.B = null;
        if (spannableStringBuilder != null) {
            mie mieVar = new mie(spannableStringBuilder, 10.0f, null);
            this.A = mieVar;
            mieVar.a.linkColor = -1;
        } else {
            this.A = null;
        }
        float y = y();
        TextPaint textPaint2 = this.g;
        textPaint2.setTextSize(y);
        int a = a(x - nm.M(12.0f), charSequence4);
        o61 o61Var = this.H;
        boolean z3 = true;
        if (charSequence4 == null) {
            if (o61Var != null) {
                nn.release(o61Var.i.a, o61Var.h);
                this.H = null;
            }
            this.D = false;
        } else {
            if (o61Var == null) {
                this.H = new o61(this);
            }
            try {
                charSequence4 = oz3.m(charSequence4, textPaint2.getFontMetricsInt(), false, null, 0);
            } catch (Exception unused) {
            }
            this.H.a(a, textPaint2, charSequence4);
            if (z && this.H.d.getLineCount() > 3) {
                this.D = !this.C;
                this.E = this.H.d.getLineBottom(2);
                this.L = new mie(fj6.M0(2131750143, null), textPaint2.getTextSize() / nm.p, nm.o());
                int lineBottom = this.H.d.getLineBottom(2);
                this.J = lineBottom;
                this.K = lineBottom - this.H.d.getLineTop(2);
                this.I = (int) this.H.d.getLineRight(2);
            } else {
                this.D = false;
                this.F.g(true, true);
                this.E = 0;
            }
            if (this.D) {
                int lineEnd = this.H.d.getLineEnd(2) - 1;
                o61 o61Var2 = this.H;
                if (lineEnd >= 0) {
                    charSequence4 = charSequence4.subSequence(0, lineEnd);
                }
                o61Var2.a(a, textPaint2, charSequence4);
            }
        }
        if (charSequence3 != null) {
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(charSequence3);
            valueOf2.setSpan(new s6f(nm.o()), 0, valueOf2.length(), 33);
            StaticLayout staticLayout = new StaticLayout(valueOf2, (TextPaint) this.a.S("paintChatActionText"), x, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
            this.M = staticLayout;
            if (!z2 || this.D) {
                z3 = false;
            }
            this.O = z3;
            this.N = H(staticLayout);
        } else {
            this.M = null;
            this.O = false;
            this.N = 0.0f;
        }
        if (str != null) {
            if (this.S == null) {
                this.S = new CornerPathEffect(nm.M(5.0f));
            }
            if (this.T == null) {
                Path path = new Path();
                this.T = path;
                u45.d(path, 1.35f, false);
            }
            mie mieVar2 = new mie(str, i, nm.o());
            this.U = mieVar2;
            mieVar2.p = nm.M(62.0f);
            return;
        }
        this.T = null;
        this.U = null;
    }

    public boolean p(Canvas canvas, dc7 dc7Var, float f, float f2) {
        return false;
    }

    public void q(Canvas canvas, dc7 dc7Var) {
        canvas.save();
        canvas.translate(-this.k, -this.l);
        this.e.g(canvas);
        canvas.restore();
    }

    public final void s(int i) {
        int height = this.H.d.getHeight() - this.E;
        this.C = true;
        pm1 pm1Var = this.a;
        mm1 delegate = pm1Var.getDelegate();
        if (delegate != null) {
            delegate.k(pm1Var);
            if (pm1Var.getParent() instanceof ch9) {
                ((ch9) pm1Var.getParent()).C0(0, height + i, null);
            }
        }
    }

    public int t(dc7 dc7Var) {
        if (this.j) {
            return nm.M(78.0f);
        }
        return this.o;
    }

    public int u() {
        if (this.j) {
            return this.o / 2;
        }
        return 0;
    }

    public float v() {
        return 0.0f;
    }

    public float w(dc7 dc7Var) {
        if (!nm.S1()) {
            int i = dc7Var.D;
            if (i == 18 || i == 30) {
                return 1.2f;
            }
            return 1.0f;
        }
        return 1.0f;
    }

    public int x() {
        return 0;
    }

    public float y() {
        return nm.M(13.0f);
    }

    public int z() {
        return 16;
    }

    @Override
    public final void e(Canvas canvas) {
    }

    public void o(Canvas canvas) {
    }

    public int a(int i, CharSequence charSequence) {
        return i;
    }

    public void r(Canvas canvas, dc7 dc7Var) {
    }
}
