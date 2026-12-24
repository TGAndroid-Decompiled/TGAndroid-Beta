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
public abstract class e61 implements q8 {
    public dxb A;
    public StaticLayout B;
    public boolean C;
    public boolean D;
    public int E;
    public final gn F;
    public ue3 G;
    public d61 H;
    public int I;
    public int J;
    public int K;
    public dxb L;
    public StaticLayout M;
    public float N;
    public boolean O;
    public r35 P;
    public boolean Q;
    public ColorMatrixColorFilter R;
    public CornerPathEffect S;
    private Path T;
    public dxb U;
    private final Path V;
    public u6b W;
    public int X;
    public RadialProgressView Y;
    public float Z;
    public final da2 a;
    public ci6 a0;
    public final Paint b = new Paint(1);
    public boolean b0;
    public final int c;
    public boolean c0;
    public final k0c d;
    public boolean d0;
    public final ImageReceiver e;
    public d1b e0;
    public final TextPaint f;
    public boolean f0;
    public final TextPaint g;
    public final TextPaint h;
    public fc7 i;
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

    public e61(da2 da2Var, int i, k0c k0cVar) {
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
        this.a = da2Var;
        this.c = i;
        this.d = k0cVar;
        this.e = da2Var.getPhotoImage();
        this.F = new gn(da2Var, 0L, 320L, a73.h);
        textPaint.setTextSize(TypedValue.applyDimension(1, 16.0f, da2Var.getResources().getDisplayMetrics()));
        textPaint3.setTextSize(TypedValue.applyDimension(1, 15.0f, da2Var.getResources().getDisplayMetrics()));
        textPaint2.setTextSize(TypedValue.applyDimension(1, 15.0f, da2Var.getResources().getDisplayMetrics()));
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
        return this instanceof u08;
    }

    public boolean D() {
        return false;
    }

    public boolean E(float f, float f2) {
        return false;
    }

    public boolean F(fc7 fc7Var) {
        if (fc7Var.D == 31) {
            return true;
        }
        return false;
    }

    public boolean G() {
        return false;
    }

    public abstract void I(fc7 fc7Var, fm1 fm1Var);

    public boolean J(float f, float f2, MotionEvent motionEvent) {
        return false;
    }

    public void K(fc7 fc7Var, fm1 fm1Var) {
        vu5 vu5Var;
        if (fm1Var == null) {
            return;
        }
        if (fc7Var.D == 21 && (vu5Var = (vu5) pk7.u1(this.c).p4.get(fc7Var.k.local_id)) != null && vu5Var.X != 1.0f) {
            vu5Var.a();
            return;
        }
        da2 da2Var = this.a;
        fm1Var.n(da2Var);
        da2Var.playSoundEffect(0);
    }

    public boolean L() {
        return !(this instanceof u08);
    }

    public final void M(boolean z) {
        da2 da2Var = this.a;
        View view = da2Var.E0;
        this.d0 = z;
        view.setPressed(z);
        da2Var.getBounce().c(z);
    }

    public final void N(TL_stars.StarGift starGift) {
        r35 r35Var = this.P;
        if (r35Var == null) {
            r35Var = new r35(this.d, this.a, false);
            this.P = r35Var;
        }
        r35Var.d((TL_stars.starGiftAttributeBackdrop) a9b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
        this.P.e((TL_stars.starGiftAttributePattern) a9b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
    }

    public final void O(fc7 fc7Var, TLRPC.Document document, Object obj) {
        ImageReceiver imageReceiver = this.e;
        imageReceiver.v0 = true;
        tsb f = os3.f(document, p0c.U6, 0.3f, null);
        imageReceiver.L(0);
        gu5 b = gu5.b(document);
        Locale locale = Locale.US;
        this.e.b0(b, nu9.k(fc7Var.m1, "160_160_nr_messageId="), f, "tgs", obj, 1);
    }

    public abstract void P(fc7 fc7Var, boolean z);

    public final void Q(float f, float f2, float f3) {
        this.u = f;
        this.v = f2;
        this.x = f3;
        this.w = f3;
        this.e.g0(this.k + f, this.l + f2, f3, f3);
    }

    public final void R(boolean z) {
        u6b u6bVar = this.W;
        if (u6bVar != null && z != u6bVar.g) {
            u6bVar.g = z;
            if (z) {
                u6bVar.Q = System.currentTimeMillis();
                return;
            }
            for (int i = 0; i < this.W.n.size(); i++) {
                t6b t6bVar = (t6b) this.W.n.get(i);
                t6bVar.a = (System.currentTimeMillis() - this.W.Q) + t6bVar.a;
            }
            this.a.invalidate();
        }
    }

    public boolean S() {
        return false;
    }

    public void T(fc7 fc7Var) {
        if (fc7Var.D == 31) {
            this.n = Math.min(this.n, bm.M(192.0f));
            this.o = bm.M(78.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e61.b(android.graphics.Canvas):void");
    }

    @Override
    public final void c() {
        d61 d61Var = this.H;
        if (d61Var != null) {
            bn.release(d61Var.i.a, d61Var.h);
        }
        R(true);
    }

    @Override
    public final void d(RectF rectF) {
        d61 d61Var;
        rectF.set(0.0f, 0.0f, this.n, getHeight());
        fc7 fc7Var = this.i;
        if (fc7Var != null && fc7Var.D == 18 && !this.D && (d61Var = this.H) != null && this.E > 0) {
            rectF.bottom -= (1.0f - this.F.e(!this.D)) * (d61Var.d.getHeight() - this.E);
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
        return i + bm.M(f);
    }

    @Override
    public final boolean g(float f, float f2, MotionEvent motionEvent) {
        boolean z;
        d61 d61Var;
        d61 d61Var2;
        d61 d61Var3;
        fc7 fc7Var = this.i;
        boolean z2 = false;
        if (fc7Var == null) {
            return false;
        }
        float x = motionEvent.getX() - f;
        float y = motionEvent.getY() - f2;
        da2 da2Var = this.a;
        fm1 delegate = da2Var.getDelegate();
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
                d61 d61Var4 = this.H;
                if (d61Var4 != null && this.D) {
                    RectF rectF3 = bm.P;
                    float f3 = d61Var4.a;
                    rectF3.set(f3, d61Var4.b, d61Var4.d.getWidth() + f3, this.H.b + d61Var3.d.getHeight());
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
                    da2Var.t();
                }
            }
            z = false;
        } else {
            if (motionEvent.getAction() != 2) {
                da2Var.n();
            }
            if (this.c0) {
                int action2 = motionEvent.getAction();
                if (action2 != 1) {
                    if (action2 != 2) {
                        if (action2 == 3) {
                            this.c0 = false;
                            da2Var.getBounce().c(false);
                        }
                    } else {
                        d61 d61Var5 = this.H;
                        if (d61Var5 != null && this.D) {
                            RectF rectF4 = bm.P;
                            float f4 = d61Var5.a;
                            rectF4.set(f4, d61Var5.b, d61Var5.d.getWidth() + f4, this.H.b + d61Var.d.getHeight());
                            if (!rectF4.contains(x, y)) {
                                this.c0 = false;
                            }
                        } else {
                            this.c0 = false;
                        }
                        z = true;
                    }
                } else {
                    View view = da2Var.E0;
                    this.c0 = false;
                    view.setPressed(false);
                    da2Var.getBounce().c(false);
                    if (delegate != null && fc7Var.C != null && m()) {
                        delegate.v(da2Var, fc7Var.R1());
                    } else if (this.D && !this.C && this.H != null) {
                        s(bm.M(24.0f));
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
                    I(fc7Var, delegate);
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
                        s(bm.M(16.0f));
                        return true;
                    }
                    K(fc7Var, delegate);
                }
            }
            z = false;
        }
        if (!z && (motionEvent.getAction() == 0 || (this.e0 != null && motionEvent.getAction() == 1))) {
            d61 d61Var6 = this.H;
            if (d61Var6 != null && !d61Var6.f.isEmpty() && !this.f0) {
                ArrayList arrayList = this.H.f;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    Object obj = arrayList.get(i);
                    i++;
                    d1b d1bVar = (d1b) obj;
                    Rect bounds = d1bVar.getBounds();
                    d61 d61Var7 = this.H;
                    if (bounds.contains((int) (x - d61Var7.a), (int) (y - d61Var7.b))) {
                        if (motionEvent.getAction() == 0) {
                            this.e0 = d1bVar;
                        } else {
                            d1b d1bVar2 = this.e0;
                            if (d1bVar == d1bVar2) {
                                this.f0 = true;
                                d1bVar2.q = new c61(this, this.H, (byte) 0);
                                this.e0.j((int) (x - d61Var2.a), (int) (y - d61Var2.b), (float) Math.sqrt(Math.pow(d61Var2.d.getHeight(), 2.0d) + Math.pow(d61Var2.d.getWidth(), 2.0d)), false);
                                da2Var.invalidate();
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
        d61 d61Var = this.H;
        if (d61Var != null) {
            d61Var.h = bn.update(0, (View) d61Var.i.a, false, d61Var.h, d61Var.d);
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
            return bm.M(6.0f);
        }
        return bm.M(14.0f) - this.m;
    }

    @Override
    public void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.drawRoundRect(rectF, bm.M(20.0f), bm.M(20.0f), paint);
    }

    public abstract void l(CharSequence charSequence);

    public boolean m() {
        return false;
    }

    public final void n(CharSequence charSequence, SpannableStringBuilder spannableStringBuilder, CharSequence charSequence2, boolean z, CharSequence charSequence3, int i, String str, int i2, boolean z2) {
        CharSequence charSequence4 = charSequence2;
        int x = i2 - (x() + bm.M(16.0f));
        if (charSequence != null) {
            TextPaint textPaint = this.f;
            textPaint.setTextSize(bm.M(z()));
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
            valueOf.setSpan(new vkc(bm.o()), 0, valueOf.length(), 33);
            this.y = new StaticLayout(valueOf, textPaint, x, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            this.y = null;
        }
        this.B = null;
        if (spannableStringBuilder != null) {
            dxb dxbVar = new dxb(spannableStringBuilder, 10.0f, null);
            this.A = dxbVar;
            dxbVar.a.linkColor = -1;
        } else {
            this.A = null;
        }
        float y = y();
        TextPaint textPaint2 = this.g;
        textPaint2.setTextSize(y);
        int a = a(x - bm.M(12.0f), charSequence4);
        d61 d61Var = this.H;
        boolean z3 = true;
        if (charSequence4 == null) {
            if (d61Var != null) {
                bn.release(d61Var.i.a, d61Var.h);
                this.H = null;
            }
            this.D = false;
        } else {
            if (d61Var == null) {
                this.H = new d61(this);
            }
            try {
                charSequence4 = sy3.m(charSequence4, textPaint2.getFontMetricsInt(), false, null, 0);
            } catch (Exception unused) {
            }
            this.H.a(a, textPaint2, charSequence4);
            if (z && this.H.d.getLineCount() > 3) {
                this.D = !this.C;
                this.E = this.H.d.getLineBottom(2);
                this.L = new dxb(wi6.M0(2131750177, null), textPaint2.getTextSize() / bm.p, bm.o());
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
                d61 d61Var2 = this.H;
                if (lineEnd >= 0) {
                    charSequence4 = charSequence4.subSequence(0, lineEnd);
                }
                d61Var2.a(a, textPaint2, charSequence4);
            }
        }
        if (charSequence3 != null) {
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(charSequence3);
            valueOf2.setSpan(new vkc(bm.o()), 0, valueOf2.length(), 33);
            StaticLayout staticLayout = new StaticLayout(valueOf2, (TextPaint) this.a.T("paintChatActionText"), x, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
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
                this.S = new CornerPathEffect(bm.M(5.0f));
            }
            if (this.T == null) {
                Path path = new Path();
                this.T = path;
                x35.d(path, 1.35f, false);
            }
            dxb dxbVar2 = new dxb(str, i, bm.o());
            this.U = dxbVar2;
            dxbVar2.p = bm.M(62.0f);
            return;
        }
        this.T = null;
        this.U = null;
    }

    public boolean p(Canvas canvas, fc7 fc7Var, float f, float f2) {
        return false;
    }

    public void q(Canvas canvas, fc7 fc7Var) {
        canvas.save();
        canvas.translate(-this.k, -this.l);
        this.e.g(canvas);
        canvas.restore();
    }

    public final void s(int i) {
        int height = this.H.d.getHeight() - this.E;
        this.C = true;
        im1 im1Var = this.a;
        fm1 delegate = im1Var.getDelegate();
        if (delegate != null) {
            delegate.j(im1Var);
            if (im1Var.getParent() instanceof bi9) {
                ((bi9) im1Var.getParent()).C0(0, height + i, null);
            }
        }
    }

    public int t(fc7 fc7Var) {
        if (this.j) {
            return bm.M(78.0f);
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

    public float w(fc7 fc7Var) {
        if (!bm.S1()) {
            int i = fc7Var.D;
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
        return bm.M(13.0f);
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

    public void r(Canvas canvas, fc7 fc7Var) {
    }
}
