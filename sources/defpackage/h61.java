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
public abstract class h61 implements q8 {
    public mub A;
    public StaticLayout B;
    public boolean C;
    public boolean D;
    public int E;
    public final gn F;
    public jp3 G;
    public g61 H;
    public int I;
    public int J;
    public int K;
    public mub L;
    public StaticLayout M;
    public float N;
    public boolean O;
    public e35 P;
    public boolean Q;
    public ColorMatrixColorFilter R;
    public CornerPathEffect S;
    private Path T;
    public mub U;
    private final Path V;
    public v4b W;
    public int X;
    public RadialProgressView Y;
    public float Z;
    public final ea2 a;
    public lh6 a0;
    public final Paint b = new Paint(1);
    public boolean b0;
    public final int c;
    public boolean c0;
    public final rxb d;
    public boolean d0;
    public final ImageReceiver e;
    public zya e0;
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

    public h61(ea2 ea2Var, int i, rxb rxbVar) {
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
        this.a = ea2Var;
        this.c = i;
        this.d = rxbVar;
        this.e = ea2Var.getPhotoImage();
        this.F = new gn(ea2Var, 0L, 320L, f73.h);
        textPaint.setTextSize(TypedValue.applyDimension(1, 16.0f, ea2Var.getResources().getDisplayMetrics()));
        textPaint3.setTextSize(TypedValue.applyDimension(1, 15.0f, ea2Var.getResources().getDisplayMetrics()));
        textPaint2.setTextSize(TypedValue.applyDimension(1, 15.0f, ea2Var.getResources().getDisplayMetrics()));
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
        return this instanceof kz7;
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

    public abstract void I(xa7 xa7Var, im1 im1Var);

    public boolean J(float f, float f2, MotionEvent motionEvent) {
        return false;
    }

    public void K(xa7 xa7Var, im1 im1Var) {
        gu5 gu5Var;
        if (im1Var == null) {
            return;
        }
        if (xa7Var.D == 21 && (gu5Var = (gu5) ij7.s1(this.c).p4.get(xa7Var.k.local_id)) != null && gu5Var.X != 1.0f) {
            gu5Var.a();
            return;
        }
        ea2 ea2Var = this.a;
        im1Var.s(ea2Var);
        ea2Var.playSoundEffect(0);
    }

    public boolean L() {
        return !(this instanceof kz7);
    }

    public final void M(boolean z) {
        ea2 ea2Var = this.a;
        View view = ea2Var.E0;
        this.d0 = z;
        view.setPressed(z);
        ea2Var.getBounce().c(z);
    }

    public final void N(TL_stars.StarGift starGift) {
        e35 e35Var = this.P;
        if (e35Var == null) {
            e35Var = new e35(this.d, this.a, false);
            this.P = e35Var;
        }
        e35Var.e((TL_stars.starGiftAttributeBackdrop) a7b.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class));
        this.P.f((TL_stars.starGiftAttributePattern) a7b.i(starGift.attributes, TL_stars.starGiftAttributePattern.class));
    }

    public final void O(xa7 xa7Var, TLRPC.Document document, Object obj) {
        ImageReceiver imageReceiver = this.e;
        imageReceiver.v0 = true;
        aqb f = is3.f(document, vxb.U6, 0.3f, null);
        imageReceiver.M(0);
        qt5 b = qt5.b(document);
        Locale locale = Locale.US;
        this.e.d0(b, ms9.j(xa7Var.m1, "160_160_nr_messageId="), f, "tgs", obj, 1);
    }

    public abstract void P(xa7 xa7Var, boolean z);

    public final void Q(float f, float f2, float f3) {
        this.u = f;
        this.v = f2;
        this.x = f3;
        this.w = f3;
        this.e.i0(this.k + f, this.l + f2, f3, f3);
    }

    public final void R(boolean z) {
        v4b v4bVar = this.W;
        if (v4bVar != null && z != v4bVar.g) {
            v4bVar.g = z;
            if (z) {
                v4bVar.Q = System.currentTimeMillis();
                return;
            }
            for (int i = 0; i < this.W.n.size(); i++) {
                u4b u4bVar = (u4b) this.W.n.get(i);
                u4bVar.a = (System.currentTimeMillis() - this.W.Q) + u4bVar.a;
            }
            this.a.invalidate();
        }
    }

    public boolean S() {
        return false;
    }

    public void T(xa7 xa7Var) {
        if (xa7Var.D == 31) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h61.b(android.graphics.Canvas):void");
    }

    @Override
    public final void c() {
        g61 g61Var = this.H;
        if (g61Var != null) {
            bn.release(g61Var.i.a, g61Var.h);
        }
        R(true);
    }

    @Override
    public final void d(RectF rectF) {
        g61 g61Var;
        rectF.set(0.0f, 0.0f, this.n, getHeight());
        xa7 xa7Var = this.i;
        if (xa7Var != null && xa7Var.D == 18 && !this.D && (g61Var = this.H) != null && this.E > 0) {
            rectF.bottom -= (1.0f - this.F.d(!this.D)) * (g61Var.d.getHeight() - this.E);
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
        g61 g61Var;
        g61 g61Var2;
        g61 g61Var3;
        xa7 xa7Var = this.i;
        boolean z2 = false;
        if (xa7Var == null) {
            return false;
        }
        float x = motionEvent.getX() - f;
        float y = motionEvent.getY() - f2;
        ea2 ea2Var = this.a;
        im1 delegate = ea2Var.getDelegate();
        int action = motionEvent.getAction();
        ImageReceiver imageReceiver = this.e;
        RectF rectF = this.t;
        RectF rectF2 = this.s;
        if (action == 0) {
            if (delegate != null) {
                if (imageReceiver.H(this.k + x, this.l + y)) {
                    this.b0 = true;
                    z = true;
                } else {
                    z = false;
                }
                if (E(x, y)) {
                    this.b0 = true;
                    z = true;
                }
                g61 g61Var4 = this.H;
                if (g61Var4 != null && this.D) {
                    RectF rectF3 = bm.P;
                    float f3 = g61Var4.a;
                    rectF3.set(f3, g61Var4.b, g61Var4.d.getWidth() + f3, this.H.b + g61Var3.d.getHeight());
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
                    ea2Var.u();
                }
            }
            z = false;
        } else {
            if (motionEvent.getAction() != 2) {
                ea2Var.n();
            }
            if (this.c0) {
                int action2 = motionEvent.getAction();
                if (action2 != 1) {
                    if (action2 != 2) {
                        if (action2 == 3) {
                            this.c0 = false;
                            ea2Var.getBounce().c(false);
                        }
                    } else {
                        g61 g61Var5 = this.H;
                        if (g61Var5 != null && this.D) {
                            RectF rectF4 = bm.P;
                            float f4 = g61Var5.a;
                            rectF4.set(f4, g61Var5.b, g61Var5.d.getWidth() + f4, this.H.b + g61Var.d.getHeight());
                            if (!rectF4.contains(x, y)) {
                                this.c0 = false;
                            }
                        } else {
                            this.c0 = false;
                        }
                        z = true;
                    }
                } else {
                    View view = ea2Var.E0;
                    this.c0 = false;
                    view.setPressed(false);
                    ea2Var.getBounce().c(false);
                    if (delegate != null && xa7Var.C != null && m()) {
                        delegate.z(ea2Var, xa7Var.O1());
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
                    } else if (!imageReceiver.H(this.k + x, this.l + y)) {
                        this.b0 = false;
                    }
                } else {
                    this.b0 = false;
                    if (this.D && !this.C && this.H != null) {
                        s(bm.M(16.0f));
                        return true;
                    }
                    K(xa7Var, delegate);
                }
            }
            z = false;
        }
        if (!z && (motionEvent.getAction() == 0 || (this.e0 != null && motionEvent.getAction() == 1))) {
            g61 g61Var6 = this.H;
            if (g61Var6 != null && !g61Var6.f.isEmpty() && !this.f0) {
                ArrayList arrayList = this.H.f;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    Object obj = arrayList.get(i);
                    i++;
                    zya zyaVar = (zya) obj;
                    Rect bounds = zyaVar.getBounds();
                    g61 g61Var7 = this.H;
                    if (bounds.contains((int) (x - g61Var7.a), (int) (y - g61Var7.b))) {
                        if (motionEvent.getAction() == 0) {
                            this.e0 = zyaVar;
                        } else {
                            zya zyaVar2 = this.e0;
                            if (zyaVar == zyaVar2) {
                                this.f0 = true;
                                zyaVar2.q = new f61(this, this.H, (byte) 0);
                                this.e0.j((int) (x - g61Var2.a), (int) (y - g61Var2.b), (float) Math.sqrt(Math.pow(g61Var2.d.getHeight(), 2.0d) + Math.pow(g61Var2.d.getWidth(), 2.0d)), false);
                                ea2Var.invalidate();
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
        g61 g61Var = this.H;
        if (g61Var != null) {
            g61Var.h = bn.update(0, (View) g61Var.i.a, false, g61Var.h, g61Var.d);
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
            valueOf.setSpan(new whc(bm.o()), 0, valueOf.length(), 33);
            this.y = new StaticLayout(valueOf, textPaint, x, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            this.y = null;
        }
        this.B = null;
        if (spannableStringBuilder != null) {
            mub mubVar = new mub(spannableStringBuilder, 10.0f, null);
            this.A = mubVar;
            mubVar.a.linkColor = -1;
        } else {
            this.A = null;
        }
        float y = y();
        TextPaint textPaint2 = this.g;
        textPaint2.setTextSize(y);
        int a = a(x - bm.M(12.0f), charSequence4);
        g61 g61Var = this.H;
        boolean z3 = true;
        if (charSequence4 == null) {
            if (g61Var != null) {
                bn.release(g61Var.i.a, g61Var.h);
                this.H = null;
            }
            this.D = false;
        } else {
            if (g61Var == null) {
                this.H = new g61(this);
            }
            try {
                charSequence4 = oy3.m(charSequence4, textPaint2.getFontMetricsInt(), false, null, 0);
            } catch (Exception unused) {
            }
            this.H.a(a, textPaint2, charSequence4);
            if (z && this.H.d.getLineCount() > 3) {
                this.D = !this.C;
                this.E = this.H.d.getLineBottom(2);
                this.L = new mub(fi6.M0(2131750214, null), textPaint2.getTextSize() / bm.p, bm.o());
                int lineBottom = this.H.d.getLineBottom(2);
                this.J = lineBottom;
                this.K = lineBottom - this.H.d.getLineTop(2);
                this.I = (int) this.H.d.getLineRight(2);
            } else {
                this.D = false;
                this.F.f(true, true);
                this.E = 0;
            }
            if (this.D) {
                int lineEnd = this.H.d.getLineEnd(2) - 1;
                g61 g61Var2 = this.H;
                if (lineEnd >= 0) {
                    charSequence4 = charSequence4.subSequence(0, lineEnd);
                }
                g61Var2.a(a, textPaint2, charSequence4);
            }
        }
        if (charSequence3 != null) {
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(charSequence3);
            valueOf2.setSpan(new whc(bm.o()), 0, valueOf2.length(), 33);
            StaticLayout staticLayout = new StaticLayout(valueOf2, (TextPaint) this.a.U("paintChatActionText"), x, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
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
                k35.d(path, 1.35f, false);
            }
            mub mubVar2 = new mub(str, i, bm.o());
            this.U = mubVar2;
            mubVar2.p = bm.M(62.0f);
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
        this.e.h(canvas, null);
        canvas.restore();
    }

    public final void s(int i) {
        int height = this.H.d.getHeight() - this.E;
        this.C = true;
        lm1 lm1Var = this.a;
        im1 delegate = lm1Var.getDelegate();
        if (delegate != null) {
            delegate.n(lm1Var);
            if (lm1Var.getParent() instanceof ag9) {
                ((ag9) lm1Var.getParent()).B0(0, height + i, null);
            }
        }
    }

    public int t(xa7 xa7Var) {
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

    public float w(xa7 xa7Var) {
        if (!bm.R1()) {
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

    public void r(Canvas canvas, xa7 xa7Var) {
    }
}
