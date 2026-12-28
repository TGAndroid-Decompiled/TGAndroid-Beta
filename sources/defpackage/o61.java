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
public abstract class o61 implements o8 {
    public qfe A;
    public StaticLayout B;
    public boolean C;
    public boolean D;
    public int E;
    public final sn F;
    public bl2 G;
    public n61 H;
    public int I;
    public int J;
    public int K;
    public qfe L;
    public StaticLayout M;
    public float N;
    public boolean O;
    public m45 P;
    public boolean Q;
    public ColorMatrixColorFilter R;
    public CornerPathEffect S;
    private Path T;
    public qfe U;
    private final Path V;
    public i3b W;
    public int X;
    public RadialProgressView Y;
    public float Z;
    public final y92 a;
    public qh6 a0;
    public final Paint b = new Paint(1);
    public boolean b0;
    public final int c;
    public boolean c0;
    public final wie d;
    public boolean d0;
    public final ImageReceiver e;
    public pxa e0;
    public final TextPaint f;
    public boolean f0;
    public final TextPaint g;
    public final TextPaint h;
    public xa7 i;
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

    public o61(y92 y92Var, int i, wie wieVar) {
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
        this.a = y92Var;
        this.c = i;
        this.d = wieVar;
        this.e = y92Var.getPhotoImage();
        this.F = new sn(y92Var, 0L, 320L, h63.h);
        textPaint.setTextSize(TypedValue.applyDimension(1, 16.0f, y92Var.getResources().getDisplayMetrics()));
        textPaint3.setTextSize(TypedValue.applyDimension(1, 15.0f, y92Var.getResources().getDisplayMetrics()));
        textPaint2.setTextSize(TypedValue.applyDimension(1, 15.0f, y92Var.getResources().getDisplayMetrics()));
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
        return this instanceof uz7;
    }

    public boolean D() {
        return false;
    }

    public boolean E(float f, float f2) {
        return false;
    }

    public boolean F(xa7 xa7Var) {
        if (xa7Var.D == 31) {
            return true;
        }
        return false;
    }

    public boolean G() {
        return false;
    }

    public abstract void I(xa7 xa7Var, lm1 lm1Var);

    public boolean J(float f, float f2, MotionEvent motionEvent) {
        return false;
    }

    public void K(xa7 xa7Var, lm1 lm1Var) {
        ou5 ou5Var;
        if (lm1Var == null) {
            return;
        }
        if (xa7Var.D == 21 && (ou5Var = (ou5) gj7.w1(this.c).t4.get(xa7Var.k.local_id)) != null && ou5Var.a0 != 1.0f) {
            ou5Var.a();
            return;
        }
        y92 y92Var = this.a;
        lm1Var.q(y92Var);
        y92Var.playSoundEffect(0);
    }

    public boolean L() {
        return !(this instanceof uz7);
    }

    public final void M(boolean z) {
        y92 y92Var = this.a;
        View view = y92Var.H0;
        this.d0 = z;
        view.setPressed(z);
        y92Var.getBounce().c(z);
    }

    public final void N(TL_stars.StarGift starGift) {
        m45 m45Var = this.P;
        if (m45Var == null) {
            m45Var = new m45(this.d, this.a, false);
            this.P = m45Var;
        }
        m45Var.d((rpc) o5b.i(starGift.attributes, rpc.class));
        this.P.e((xpc) o5b.i(starGift.attributes, xpc.class));
    }

    public final void O(xa7 xa7Var, TLRPC.Document document, Object obj) {
        ImageReceiver imageReceiver = this.e;
        imageReceiver.y0 = true;
        lob f = at3.f(document, aje.U6, 0.3f, null);
        imageReceiver.L(0);
        yt5 b = yt5.b(document);
        Locale locale = Locale.US;
        this.e.b0(b, emb.j(xa7Var.m1, "160_160_nr_messageId="), f, "tgs", obj, 1);
    }

    public abstract void P(xa7 xa7Var, boolean z);

    public final void Q(float f, float f2, float f3) {
        this.u = f;
        this.v = f2;
        this.x = f3;
        this.w = f3;
        this.e.g0(this.k + f, this.l + f2, f3, f3);
    }

    public final void R(boolean z) {
        i3b i3bVar = this.W;
        if (i3bVar != null && z != i3bVar.g) {
            i3bVar.g = z;
            if (z) {
                i3bVar.Q = System.currentTimeMillis();
                return;
            }
            for (int i = 0; i < this.W.n.size(); i++) {
                h3b h3bVar = (h3b) this.W.n.get(i);
                h3bVar.a = (System.currentTimeMillis() - this.W.Q) + h3bVar.a;
            }
            this.a.invalidate();
        }
    }

    public boolean S() {
        return false;
    }

    public void T(xa7 xa7Var) {
        if (xa7Var.D == 31) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o61.b(android.graphics.Canvas):void");
    }

    @Override
    public final void c() {
        n61 n61Var = this.H;
        if (n61Var != null) {
            nn.release(n61Var.i.a, n61Var.h);
        }
        R(true);
    }

    @Override
    public final void d(RectF rectF) {
        n61 n61Var;
        rectF.set(0.0f, 0.0f, this.n, getHeight());
        xa7 xa7Var = this.i;
        if (xa7Var != null && xa7Var.D == 18 && !this.D && (n61Var = this.H) != null && this.E > 0) {
            rectF.bottom -= (1.0f - this.F.e(!this.D)) * (n61Var.d.getHeight() - this.E);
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
        n61 n61Var;
        n61 n61Var2;
        n61 n61Var3;
        xa7 xa7Var = this.i;
        boolean z2 = false;
        if (xa7Var == null) {
            return false;
        }
        float x = motionEvent.getX() - f;
        float y = motionEvent.getY() - f2;
        y92 y92Var = this.a;
        lm1 delegate = y92Var.getDelegate();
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
                n61 n61Var4 = this.H;
                if (n61Var4 != null && this.D) {
                    RectF rectF3 = nm.P;
                    float f3 = n61Var4.a;
                    rectF3.set(f3, n61Var4.b, n61Var4.d.getWidth() + f3, this.H.b + n61Var3.d.getHeight());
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
                    y92Var.t();
                }
            }
            z = false;
        } else {
            if (motionEvent.getAction() != 2) {
                y92Var.m();
            }
            if (this.c0) {
                int action2 = motionEvent.getAction();
                if (action2 != 1) {
                    if (action2 != 2) {
                        if (action2 == 3) {
                            this.c0 = false;
                            y92Var.getBounce().c(false);
                        }
                    } else {
                        n61 n61Var5 = this.H;
                        if (n61Var5 != null && this.D) {
                            RectF rectF4 = nm.P;
                            float f4 = n61Var5.a;
                            rectF4.set(f4, n61Var5.b, n61Var5.d.getWidth() + f4, this.H.b + n61Var.d.getHeight());
                            if (!rectF4.contains(x, y)) {
                                this.c0 = false;
                            }
                        } else {
                            this.c0 = false;
                        }
                        z = true;
                    }
                } else {
                    View view = y92Var.H0;
                    this.c0 = false;
                    view.setPressed(false);
                    y92Var.getBounce().c(false);
                    if (delegate != null && xa7Var.C != null && m()) {
                        delegate.M(y92Var, xa7Var.S1());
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
                    I(xa7Var, delegate);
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
                    K(xa7Var, delegate);
                }
            }
            z = false;
        }
        if (!z && (motionEvent.getAction() == 0 || (this.e0 != null && motionEvent.getAction() == 1))) {
            n61 n61Var6 = this.H;
            if (n61Var6 != null && !n61Var6.f.isEmpty() && !this.f0) {
                ArrayList arrayList = this.H.f;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    Object obj = arrayList.get(i);
                    i++;
                    pxa pxaVar = (pxa) obj;
                    Rect bounds = pxaVar.getBounds();
                    n61 n61Var7 = this.H;
                    if (bounds.contains((int) (x - n61Var7.a), (int) (y - n61Var7.b))) {
                        if (motionEvent.getAction() == 0) {
                            this.e0 = pxaVar;
                        } else {
                            pxa pxaVar2 = this.e0;
                            if (pxaVar == pxaVar2) {
                                this.f0 = true;
                                pxaVar2.q = new m61(this, this.H, (byte) 0);
                                this.e0.j((int) (x - n61Var2.a), (int) (y - n61Var2.b), (float) Math.sqrt(Math.pow(n61Var2.d.getHeight(), 2.0d) + Math.pow(n61Var2.d.getWidth(), 2.0d)), false);
                                y92Var.invalidate();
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
        n61 n61Var = this.H;
        if (n61Var != null) {
            n61Var.h = nn.update(0, (View) n61Var.i.a, false, n61Var.h, n61Var.d);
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
            valueOf.setSpan(new a3f(nm.o()), 0, valueOf.length(), 33);
            this.y = new StaticLayout(valueOf, textPaint, x, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            this.y = null;
        }
        this.B = null;
        if (spannableStringBuilder != null) {
            qfe qfeVar = new qfe(spannableStringBuilder, 10.0f, null);
            this.A = qfeVar;
            qfeVar.a.linkColor = -1;
        } else {
            this.A = null;
        }
        float y = y();
        TextPaint textPaint2 = this.g;
        textPaint2.setTextSize(y);
        int a = a(x - nm.M(12.0f), charSequence4);
        n61 n61Var = this.H;
        boolean z3 = true;
        if (charSequence4 == null) {
            if (n61Var != null) {
                nn.release(n61Var.i.a, n61Var.h);
                this.H = null;
            }
            this.D = false;
        } else {
            if (n61Var == null) {
                this.H = new n61(this);
            }
            try {
                charSequence4 = nz3.m(charSequence4, textPaint2.getFontMetricsInt(), false, null, 0);
            } catch (Exception unused) {
            }
            this.H.a(a, textPaint2, charSequence4);
            if (z && this.H.d.getLineCount() > 3) {
                this.D = !this.C;
                this.E = this.H.d.getLineBottom(2);
                this.L = new qfe(ki6.M0(2131750143, null), textPaint2.getTextSize() / nm.p, nm.o());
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
                n61 n61Var2 = this.H;
                if (lineEnd >= 0) {
                    charSequence4 = charSequence4.subSequence(0, lineEnd);
                }
                n61Var2.a(a, textPaint2, charSequence4);
            }
        }
        if (charSequence3 != null) {
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(charSequence3);
            valueOf2.setSpan(new a3f(nm.o()), 0, valueOf2.length(), 33);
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
                t45.d(path, 1.35f, false);
            }
            qfe qfeVar2 = new qfe(str, i, nm.o());
            this.U = qfeVar2;
            qfeVar2.p = nm.M(62.0f);
            return;
        }
        this.T = null;
        this.U = null;
    }

    public boolean p(Canvas canvas, xa7 xa7Var, float f, float f2) {
        return false;
    }

    public void q(Canvas canvas, xa7 xa7Var) {
        canvas.save();
        canvas.translate(-this.k, -this.l);
        this.e.g(canvas);
        canvas.restore();
    }

    public final void s(int i) {
        int height = this.H.d.getHeight() - this.E;
        this.C = true;
        om1 om1Var = this.a;
        lm1 delegate = om1Var.getDelegate();
        if (delegate != null) {
            delegate.k(om1Var);
            if (om1Var.getParent() instanceof kf9) {
                ((kf9) om1Var.getParent()).C0(0, height + i, null);
            }
        }
    }

    public int t(xa7 xa7Var) {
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

    public float w(xa7 xa7Var) {
        if (!nm.S1()) {
            int i = xa7Var.D;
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

    public void r(Canvas canvas, xa7 xa7Var) {
    }
}
