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
public abstract class s71 implements q8 {
    public eod A;
    public StaticLayout B;
    public boolean C;
    public boolean D;
    public int E;
    public final go F;
    public t63 G;
    public r71 H;
    public int I;
    public int J;
    public int K;
    public eod L;
    public StaticLayout M;
    public float N;
    public boolean O;
    public o85 P;
    public boolean Q;
    public ColorMatrixColorFilter R;
    public CornerPathEffect S;
    private Path T;
    public eod U;
    private final Path V;
    public meb W;
    public int X;
    public RadialProgressView Y;
    public float Z;
    public final ac2 a;
    public wn6 a0;
    public final Paint b = new Paint(1);
    public boolean b0;
    public final int c;
    public boolean c0;
    public final krd d;
    public boolean d0;
    public final ImageReceiver e;
    public r8b e0;
    public final TextPaint f;
    public boolean f0;
    public final TextPaint g;
    public final TextPaint h;
    public vh7 i;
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

    public s71(ac2 ac2Var, int i, krd krdVar) {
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
        this.a = ac2Var;
        this.c = i;
        this.d = krdVar;
        this.e = ac2Var.getPhotoImage();
        this.F = new go(ac2Var, 0L, 320L, d93.h);
        textPaint.setTextSize(TypedValue.applyDimension(1, 16.0f, ac2Var.getResources().getDisplayMetrics()));
        textPaint3.setTextSize(TypedValue.applyDimension(1, 15.0f, ac2Var.getResources().getDisplayMetrics()));
        textPaint2.setTextSize(TypedValue.applyDimension(1, 15.0f, ac2Var.getResources().getDisplayMetrics()));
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
        return this instanceof b78;
    }

    public boolean D() {
        return false;
    }

    public boolean E(float f, float f2) {
        return false;
    }

    public boolean F(vh7 vh7Var) {
        if (vh7Var.D == 31) {
            return true;
        }
        return false;
    }

    public boolean G() {
        return false;
    }

    public abstract void I(vh7 vh7Var, wn1 wn1Var);

    public boolean J(float f, float f2, MotionEvent motionEvent) {
        return false;
    }

    public void K(vh7 vh7Var, wn1 wn1Var) {
        e06 e06Var;
        if (wn1Var == null) {
            return;
        }
        if (vh7Var.D == 21 && (e06Var = (e06) kq7.w1(this.c).t4.get(vh7Var.k.local_id)) != null && e06Var.a0 != 1.0f) {
            e06Var.a();
            return;
        }
        ac2 ac2Var = this.a;
        wn1Var.p(ac2Var);
        ac2Var.playSoundEffect(0);
    }

    public boolean L() {
        return !(this instanceof b78);
    }

    public final void M(boolean z) {
        ac2 ac2Var = this.a;
        View view = ac2Var.H0;
        this.d0 = z;
        view.setPressed(z);
        ac2Var.getBounce().c(z);
    }

    public final void N(TL_stars.StarGift starGift) {
        o85 o85Var = this.P;
        if (o85Var == null) {
            o85Var = new o85(this.d, this.a, false);
            this.P = o85Var;
        }
        o85Var.d((TL_stars.starGiftAttributeBackdrop) sgb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
        this.P.e((TL_stars.starGiftAttributePattern) sgb.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
    }

    public final void O(vh7 vh7Var, TLRPC.Document document, Object obj) {
        ImageReceiver imageReceiver = this.e;
        imageReceiver.y0 = true;
        j0c f = bw3.f(document, ord.U6, 0.3f, null);
        imageReceiver.L(0);
        oz5 b = oz5.b(document);
        Locale locale = Locale.US;
        this.e.c0(b, ayb.i(vh7Var.m1, "160_160_nr_messageId="), f, "tgs", obj, 1);
    }

    public abstract void P(vh7 vh7Var, boolean z);

    public final void Q(float f, float f2, float f3) {
        this.u = f;
        this.v = f2;
        this.x = f3;
        this.w = f3;
        this.e.h0(this.k + f, this.l + f2, f3, f3);
    }

    public final void R(boolean z) {
        meb mebVar = this.W;
        if (mebVar != null && z != mebVar.g) {
            mebVar.g = z;
            if (z) {
                mebVar.Q = System.currentTimeMillis();
                return;
            }
            for (int i = 0; i < this.W.n.size(); i++) {
                leb lebVar = (leb) this.W.n.get(i);
                lebVar.a = (System.currentTimeMillis() - this.W.Q) + lebVar.a;
            }
            this.a.invalidate();
        }
    }

    public boolean S() {
        return false;
    }

    public void T(vh7 vh7Var) {
        if (vh7Var.D == 31) {
            this.n = Math.min(this.n, an.M(192.0f));
            this.o = an.M(78.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s71.b(android.graphics.Canvas):void");
    }

    @Override
    public final void c() {
        r71 r71Var = this.H;
        if (r71Var != null) {
            ao.release(r71Var.i.a, r71Var.h);
        }
        R(true);
    }

    @Override
    public final void d(RectF rectF) {
        r71 r71Var;
        rectF.set(0.0f, 0.0f, this.n, getHeight());
        vh7 vh7Var = this.i;
        if (vh7Var != null && vh7Var.D == 18 && !this.D && (r71Var = this.H) != null && this.E > 0) {
            rectF.bottom -= (1.0f - this.F.e(!this.D)) * (r71Var.d.getHeight() - this.E);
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
        return i + an.M(f);
    }

    @Override
    public final boolean g(float f, float f2, MotionEvent motionEvent) {
        boolean z;
        r71 r71Var;
        r71 r71Var2;
        r71 r71Var3;
        vh7 vh7Var = this.i;
        boolean z2 = false;
        if (vh7Var == null) {
            return false;
        }
        float x = motionEvent.getX() - f;
        float y = motionEvent.getY() - f2;
        ac2 ac2Var = this.a;
        wn1 delegate = ac2Var.getDelegate();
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
                r71 r71Var4 = this.H;
                if (r71Var4 != null && this.D) {
                    RectF rectF3 = an.P;
                    float f3 = r71Var4.a;
                    rectF3.set(f3, r71Var4.b, r71Var4.d.getWidth() + f3, this.H.b + r71Var3.d.getHeight());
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
                    ac2Var.q();
                }
            }
            z = false;
        } else {
            if (motionEvent.getAction() != 2) {
                ac2Var.k();
            }
            if (this.c0) {
                int action2 = motionEvent.getAction();
                if (action2 != 1) {
                    if (action2 != 2) {
                        if (action2 == 3) {
                            this.c0 = false;
                            ac2Var.getBounce().c(false);
                        }
                    } else {
                        r71 r71Var5 = this.H;
                        if (r71Var5 != null && this.D) {
                            RectF rectF4 = an.P;
                            float f4 = r71Var5.a;
                            rectF4.set(f4, r71Var5.b, r71Var5.d.getWidth() + f4, this.H.b + r71Var.d.getHeight());
                            if (!rectF4.contains(x, y)) {
                                this.c0 = false;
                            }
                        } else {
                            this.c0 = false;
                        }
                        z = true;
                    }
                } else {
                    View view = ac2Var.H0;
                    this.c0 = false;
                    view.setPressed(false);
                    ac2Var.getBounce().c(false);
                    if (delegate != null && vh7Var.C != null && m()) {
                        delegate.G(ac2Var, vh7Var.R1());
                    } else if (this.D && !this.C && this.H != null) {
                        s(an.M(24.0f));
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
                    I(vh7Var, delegate);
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
                        s(an.M(16.0f));
                        return true;
                    }
                    K(vh7Var, delegate);
                }
            }
            z = false;
        }
        if (!z && (motionEvent.getAction() == 0 || (this.e0 != null && motionEvent.getAction() == 1))) {
            r71 r71Var6 = this.H;
            if (r71Var6 != null && !r71Var6.f.isEmpty() && !this.f0) {
                ArrayList arrayList = this.H.f;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    Object obj = arrayList.get(i);
                    i++;
                    r8b r8bVar = (r8b) obj;
                    Rect bounds = r8bVar.getBounds();
                    r71 r71Var7 = this.H;
                    if (bounds.contains((int) (x - r71Var7.a), (int) (y - r71Var7.b))) {
                        if (motionEvent.getAction() == 0) {
                            this.e0 = r8bVar;
                        } else {
                            r8b r8bVar2 = this.e0;
                            if (r8bVar == r8bVar2) {
                                this.f0 = true;
                                r8bVar2.q = new q71(this, this.H, (byte) 0);
                                this.e0.j((int) (x - r71Var2.a), (int) (y - r71Var2.b), (float) Math.sqrt(Math.pow(r71Var2.d.getHeight(), 2.0d) + Math.pow(r71Var2.d.getWidth(), 2.0d)), false);
                                ac2Var.invalidate();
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
        r71 r71Var = this.H;
        if (r71Var != null) {
            r71Var.h = ao.update(0, (View) r71Var.i.a, false, r71Var.h, r71Var.d);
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
            return an.M(6.0f);
        }
        return an.M(14.0f) - this.m;
    }

    @Override
    public void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.drawRoundRect(rectF, an.M(20.0f), an.M(20.0f), paint);
    }

    public abstract void l(CharSequence charSequence);

    public boolean m() {
        return false;
    }

    public final void n(CharSequence charSequence, SpannableStringBuilder spannableStringBuilder, CharSequence charSequence2, boolean z, CharSequence charSequence3, int i, String str, int i2, boolean z2) {
        CharSequence charSequence4 = charSequence2;
        int x = i2 - (x() + an.M(16.0f));
        if (charSequence != null) {
            TextPaint textPaint = this.f;
            textPaint.setTextSize(an.M(z()));
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
            valueOf.setSpan(new ice(an.o()), 0, valueOf.length(), 33);
            this.y = new StaticLayout(valueOf, textPaint, x, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            this.y = null;
        }
        this.B = null;
        if (spannableStringBuilder != null) {
            eod eodVar = new eod(spannableStringBuilder, 10.0f, null);
            this.A = eodVar;
            eodVar.a.linkColor = -1;
        } else {
            this.A = null;
        }
        float y = y();
        TextPaint textPaint2 = this.g;
        textPaint2.setTextSize(y);
        int a = a(x - an.M(12.0f), charSequence4);
        r71 r71Var = this.H;
        boolean z3 = true;
        if (charSequence4 == null) {
            if (r71Var != null) {
                ao.release(r71Var.i.a, r71Var.h);
                this.H = null;
            }
            this.D = false;
        } else {
            if (r71Var == null) {
                this.H = new r71(this);
            }
            try {
                charSequence4 = p24.m(charSequence4, textPaint2.getFontMetricsInt(), false, null, 0);
            } catch (Exception unused) {
            }
            this.H.a(a, textPaint2, charSequence4);
            if (z && this.H.d.getLineCount() > 3) {
                this.D = !this.C;
                this.E = this.H.d.getLineBottom(2);
                this.L = new eod(qo6.M0(2131750143, null), textPaint2.getTextSize() / an.p, an.o());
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
                r71 r71Var2 = this.H;
                if (lineEnd >= 0) {
                    charSequence4 = charSequence4.subSequence(0, lineEnd);
                }
                r71Var2.a(a, textPaint2, charSequence4);
            }
        }
        if (charSequence3 != null) {
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(charSequence3);
            valueOf2.setSpan(new ice(an.o()), 0, valueOf2.length(), 33);
            StaticLayout staticLayout = new StaticLayout(valueOf2, (TextPaint) this.a.Q("paintChatActionText"), x, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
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
                this.S = new CornerPathEffect(an.M(5.0f));
            }
            if (this.T == null) {
                Path path = new Path();
                this.T = path;
                u85.d(path, 1.35f, false);
            }
            eod eodVar2 = new eod(str, i, an.o());
            this.U = eodVar2;
            eodVar2.p = an.M(62.0f);
            return;
        }
        this.T = null;
        this.U = null;
    }

    public boolean p(Canvas canvas, vh7 vh7Var, float f, float f2) {
        return false;
    }

    public void q(Canvas canvas, vh7 vh7Var) {
        canvas.save();
        canvas.translate(-this.k, -this.l);
        this.e.g(canvas);
        canvas.restore();
    }

    public final void s(int i) {
        int height = this.H.d.getHeight() - this.E;
        this.C = true;
        zn1 zn1Var = this.a;
        wn1 delegate = zn1Var.getDelegate();
        if (delegate != null) {
            delegate.k(zn1Var);
            if (zn1Var.getParent() instanceof oo9) {
                ((oo9) zn1Var.getParent()).C0(0, height + i, null);
            }
        }
    }

    public int t(vh7 vh7Var) {
        if (this.j) {
            return an.M(78.0f);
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

    public float w(vh7 vh7Var) {
        if (!an.S1()) {
            int i = vh7Var.D;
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
        return an.M(13.0f);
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

    public void r(Canvas canvas, vh7 vh7Var) {
    }
}
