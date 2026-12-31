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
import org.telegram.ui.Components.RadialProgressView;
public abstract class d61 implements q8 {
    public ore A;
    public StaticLayout B;
    public boolean C;
    public boolean D;
    public int E;
    public final un F;
    public oh2 G;
    public c61 H;
    public int I;
    public int J;
    public int K;
    public ore L;
    public StaticLayout M;
    public float N;
    public boolean O;
    public u15 P;
    public boolean Q;
    public ColorMatrixColorFilter R;
    public CornerPathEffect S;
    private Path T;
    public ore U;
    private final Path V;
    public fya W;
    public int X;
    public RadialProgressView Y;
    public float Z;
    public final s82 a;
    public ge6 a0;
    public final Paint b = new Paint(1);
    public boolean b0;
    public final int c;
    public boolean c0;
    public final wue d;
    public boolean d0;
    public final ImageReceiver e;
    public ssa e0;
    public final TextPaint f;
    public boolean f0;
    public final TextPaint g;
    public final TextPaint h;
    public z77 i;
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

    public d61(s82 s82Var, int i, wue wueVar) {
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
        this.a = s82Var;
        this.c = i;
        this.d = wueVar;
        this.e = s82Var.getPhotoImage();
        this.F = new un(s82Var, 0L, 320L, t43.h);
        textPaint.setTextSize(TypedValue.applyDimension(1, 16.0f, s82Var.getResources().getDisplayMetrics()));
        textPaint3.setTextSize(TypedValue.applyDimension(1, 15.0f, s82Var.getResources().getDisplayMetrics()));
        textPaint2.setTextSize(TypedValue.applyDimension(1, 15.0f, s82Var.getResources().getDisplayMetrics()));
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
        return this instanceof tw7;
    }

    public boolean D() {
        return false;
    }

    public boolean E(float f, float f2) {
        return false;
    }

    public boolean F(z77 z77Var) {
        if (z77Var.D == 31) {
            return true;
        }
        return false;
    }

    public boolean G() {
        return false;
    }

    public abstract void I(z77 z77Var, tl1 tl1Var);

    public boolean J(float f, float f2, MotionEvent motionEvent) {
        return false;
    }

    public void K(z77 z77Var, tl1 tl1Var) {
        hr5 hr5Var;
        if (tl1Var == null) {
            return;
        }
        if (z77Var.D == 21 && (hr5Var = (hr5) gg7.w1(this.c).t4.get(z77Var.k.local_id)) != null && hr5Var.a0 != 1.0f) {
            hr5Var.a();
            return;
        }
        s82 s82Var = this.a;
        tl1Var.p(s82Var);
        s82Var.playSoundEffect(0);
    }

    public boolean L() {
        return !(this instanceof tw7);
    }

    public final void M(boolean z) {
        s82 s82Var = this.a;
        View view = s82Var.H0;
        this.d0 = z;
        view.setPressed(z);
        s82Var.getBounce().c(z);
    }

    public final void N(fwc fwcVar) {
        u15 u15Var = this.P;
        if (u15Var == null) {
            u15Var = new u15(this.d, this.a, false);
            this.P = u15Var;
        }
        u15Var.d((twc) l0b.i(fwcVar.attributes, twc.class));
        this.P.e((zwc) l0b.i(fwcVar.attributes, zwc.class));
    }

    public final void O(z77 z77Var, TLRPC.Document document, Object obj) {
        ImageReceiver imageReceiver = this.e;
        imageReceiver.y0 = true;
        ijb f = lr3.f(document, ave.U6, 0.3f, null);
        imageReceiver.L(0);
        tq5 c = tq5.c(document);
        Locale locale = Locale.US;
        this.e.b0(c, loa.k(z77Var.m1, "160_160_nr_messageId="), f, "tgs", obj, 1);
    }

    public abstract void P(z77 z77Var, boolean z);

    public final void Q(float f, float f2, float f3) {
        this.u = f;
        this.v = f2;
        this.x = f3;
        this.w = f3;
        this.e.g0(this.k + f, this.l + f2, f3, f3);
    }

    public final void R(boolean z) {
        fya fyaVar = this.W;
        if (fyaVar != null && z != fyaVar.g) {
            fyaVar.g = z;
            if (z) {
                fyaVar.Q = System.currentTimeMillis();
                return;
            }
            for (int i = 0; i < this.W.n.size(); i++) {
                eya eyaVar = (eya) this.W.n.get(i);
                eyaVar.a = (System.currentTimeMillis() - this.W.Q) + eyaVar.a;
            }
            this.a.invalidate();
        }
    }

    public boolean S() {
        return false;
    }

    public void T(z77 z77Var) {
        if (z77Var.D == 31) {
            this.n = Math.min(this.n, pm.M(192.0f));
            this.o = pm.M(78.0f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d61.b(android.graphics.Canvas):void");
    }

    @Override
    public final void c() {
        c61 c61Var = this.H;
        if (c61Var != null) {
            pn.release(c61Var.i.a, c61Var.h);
        }
        R(true);
    }

    @Override
    public final void d(RectF rectF) {
        c61 c61Var;
        rectF.set(0.0f, 0.0f, this.n, getHeight());
        z77 z77Var = this.i;
        if (z77Var != null && z77Var.D == 18 && !this.D && (c61Var = this.H) != null && this.E > 0) {
            rectF.bottom -= (1.0f - this.F.e(!this.D)) * (c61Var.d.getHeight() - this.E);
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
        return i + pm.M(f);
    }

    @Override
    public final boolean g(float f, float f2, MotionEvent motionEvent) {
        boolean z;
        c61 c61Var;
        c61 c61Var2;
        c61 c61Var3;
        z77 z77Var = this.i;
        boolean z2 = false;
        if (z77Var == null) {
            return false;
        }
        float x = motionEvent.getX() - f;
        float y = motionEvent.getY() - f2;
        s82 s82Var = this.a;
        tl1 delegate = s82Var.getDelegate();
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
                c61 c61Var4 = this.H;
                if (c61Var4 != null && this.D) {
                    RectF rectF3 = pm.P;
                    float f3 = c61Var4.a;
                    rectF3.set(f3, c61Var4.b, c61Var4.d.getWidth() + f3, this.H.b + c61Var3.d.getHeight());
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
                    s82Var.s();
                }
            }
            z = false;
        } else {
            if (motionEvent.getAction() != 2) {
                s82Var.n();
            }
            if (this.c0) {
                int action2 = motionEvent.getAction();
                if (action2 != 1) {
                    if (action2 != 2) {
                        if (action2 == 3) {
                            this.c0 = false;
                            s82Var.getBounce().c(false);
                        }
                    } else {
                        c61 c61Var5 = this.H;
                        if (c61Var5 != null && this.D) {
                            RectF rectF4 = pm.P;
                            float f4 = c61Var5.a;
                            rectF4.set(f4, c61Var5.b, c61Var5.d.getWidth() + f4, this.H.b + c61Var.d.getHeight());
                            if (!rectF4.contains(x, y)) {
                                this.c0 = false;
                            }
                        } else {
                            this.c0 = false;
                        }
                        z = true;
                    }
                } else {
                    View view = s82Var.H0;
                    this.c0 = false;
                    view.setPressed(false);
                    s82Var.getBounce().c(false);
                    if (delegate != null && z77Var.C != null && m()) {
                        delegate.Q(s82Var, z77Var.S1());
                    } else if (this.D && !this.C && this.H != null) {
                        s(pm.M(24.0f));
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
                    I(z77Var, delegate);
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
                        s(pm.M(16.0f));
                        return true;
                    }
                    K(z77Var, delegate);
                }
            }
            z = false;
        }
        if (!z && (motionEvent.getAction() == 0 || (this.e0 != null && motionEvent.getAction() == 1))) {
            c61 c61Var6 = this.H;
            if (c61Var6 != null && !c61Var6.f.isEmpty() && !this.f0) {
                ArrayList arrayList = this.H.f;
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    Object obj = arrayList.get(i);
                    i++;
                    ssa ssaVar = (ssa) obj;
                    Rect bounds = ssaVar.getBounds();
                    c61 c61Var7 = this.H;
                    if (bounds.contains((int) (x - c61Var7.a), (int) (y - c61Var7.b))) {
                        if (motionEvent.getAction() == 0) {
                            this.e0 = ssaVar;
                        } else {
                            ssa ssaVar2 = this.e0;
                            if (ssaVar == ssaVar2) {
                                this.f0 = true;
                                ssaVar2.q = new b61(this, this.H, (byte) 0);
                                this.e0.j((int) (x - c61Var2.a), (int) (y - c61Var2.b), (float) Math.sqrt(Math.pow(c61Var2.d.getHeight(), 2.0d) + Math.pow(c61Var2.d.getWidth(), 2.0d)), false);
                                s82Var.invalidate();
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
        c61 c61Var = this.H;
        if (c61Var != null) {
            c61Var.h = pn.update(0, (View) c61Var.i.a, false, c61Var.h, c61Var.d);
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
            return pm.M(6.0f);
        }
        return pm.M(14.0f) - this.m;
    }

    @Override
    public void k(Canvas canvas, RectF rectF, Paint paint, Paint paint2) {
        canvas.drawRoundRect(rectF, pm.M(20.0f), pm.M(20.0f), paint);
    }

    public abstract void l(CharSequence charSequence);

    public boolean m() {
        return false;
    }

    public final void n(CharSequence charSequence, SpannableStringBuilder spannableStringBuilder, CharSequence charSequence2, boolean z, CharSequence charSequence3, int i, String str, int i2, boolean z2) {
        CharSequence charSequence4 = charSequence2;
        int x = i2 - (x() + pm.M(16.0f));
        if (charSequence != null) {
            TextPaint textPaint = this.f;
            textPaint.setTextSize(pm.M(z()));
            SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(charSequence);
            valueOf.setSpan(new xef(pm.o()), 0, valueOf.length(), 33);
            this.y = new StaticLayout(valueOf, textPaint, x, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        } else {
            this.y = null;
        }
        this.B = null;
        if (spannableStringBuilder != null) {
            ore oreVar = new ore(spannableStringBuilder, 10.0f, null);
            this.A = oreVar;
            oreVar.a.linkColor = -1;
        } else {
            this.A = null;
        }
        float y = y();
        TextPaint textPaint2 = this.g;
        textPaint2.setTextSize(y);
        int a = a(x - pm.M(12.0f), charSequence4);
        c61 c61Var = this.H;
        boolean z3 = true;
        if (charSequence4 == null) {
            if (c61Var != null) {
                pn.release(c61Var.i.a, c61Var.h);
                this.H = null;
            }
            this.D = false;
        } else {
            if (c61Var == null) {
                this.H = new c61(this);
            }
            try {
                charSequence4 = wx3.m(charSequence4, textPaint2.getFontMetricsInt(), false, null, 0);
            } catch (Exception unused) {
            }
            this.H.a(a, textPaint2, charSequence4);
            if (z && this.H.d.getLineCount() > 3) {
                this.D = !this.C;
                this.E = this.H.d.getLineBottom(2);
                this.L = new ore(rf6.M0(2131750143, null), textPaint2.getTextSize() / pm.p, pm.o());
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
                c61 c61Var2 = this.H;
                if (lineEnd >= 0) {
                    charSequence4 = charSequence4.subSequence(0, lineEnd);
                }
                c61Var2.a(a, textPaint2, charSequence4);
            }
        }
        if (charSequence3 != null) {
            SpannableStringBuilder valueOf2 = SpannableStringBuilder.valueOf(charSequence3);
            valueOf2.setSpan(new xef(pm.o()), 0, valueOf2.length(), 33);
            StaticLayout staticLayout = new StaticLayout(valueOf2, (TextPaint) this.a.P("paintChatActionText"), x, Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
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
                this.S = new CornerPathEffect(pm.M(5.0f));
            }
            if (this.T == null) {
                Path path = new Path();
                this.T = path;
                a25.d(path, 1.35f, false);
            }
            ore oreVar2 = new ore(str, i, pm.o());
            this.U = oreVar2;
            oreVar2.p = pm.M(62.0f);
            return;
        }
        this.T = null;
        this.U = null;
    }

    public boolean p(Canvas canvas, z77 z77Var, float f, float f2) {
        return false;
    }

    public void q(Canvas canvas, z77 z77Var) {
        canvas.save();
        canvas.translate(-this.k, -this.l);
        this.e.g(canvas);
        canvas.restore();
    }

    public final void s(int i) {
        int height = this.H.d.getHeight() - this.E;
        this.C = true;
        wl1 wl1Var = this.a;
        tl1 delegate = wl1Var.getDelegate();
        if (delegate != null) {
            delegate.k(wl1Var);
            if (wl1Var.getParent() instanceof rb9) {
                ((rb9) wl1Var.getParent()).C0(0, height + i, null);
            }
        }
    }

    public int t(z77 z77Var) {
        if (this.j) {
            return pm.M(78.0f);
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

    public float w(z77 z77Var) {
        if (!pm.S1()) {
            int i = z77Var.D;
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
        return pm.M(13.0f);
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

    public void r(Canvas canvas, z77 z77Var) {
    }
}
