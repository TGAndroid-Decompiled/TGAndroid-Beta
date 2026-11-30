package defpackage;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
public final class g62 {
    public TextPaint B;
    public TextPaint C;
    public final h62 O;
    public h62 a;
    public uq6 b;
    public ImageReceiver c;
    public ImageReceiver d;
    public boolean e;
    public float l;
    public float m;
    public float n;
    public float o;
    public gta s;
    public Bitmap v;
    public RectF f = null;
    public final RectF g = new RectF();
    public long h = 0;
    public int i = 0;
    public float j = 1.0f;
    public float k = 0.0f;
    public RectF p = null;
    public final RectF q = new RectF();
    public String r = null;
    private Path t = new Path();
    public final float[] u = new float[8];
    public float w = 1.0f;
    public final Paint x = new Paint(1);
    public final RectF y = new RectF();
    public final Paint z = new Paint(1);
    public final Paint A = new Paint(1);
    public final Paint D = new Paint(1);
    public Bitmap E = null;
    public String F = null;
    public Bitmap G = null;
    public String H = null;
    public final Rect I = new Rect();
    public final Rect J = new Rect();
    public final Rect K = new Rect();
    public final Rect L = new Rect();
    public float M = 1.0f;
    public long N = 0;

    public g62(h62 h62Var) {
        this.O = h62Var;
        this.a = h62Var;
    }

    public final boolean a(android.graphics.Canvas r35, boolean r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g62.a(android.graphics.Canvas, boolean):boolean");
    }

    public final RectF b() {
        float f = 0.0f;
        if (this.g != null && this.c != null) {
            i62 i62Var = this.O.z;
            g62 g62Var = i62Var.Q.K;
            if (g62Var != null && g62Var.b == this.b) {
                f = i62Var.H;
            }
            float S1 = (((1.0f - f) * 0.2f) + 0.8f) * hl.S1(this.j, this.k, c());
            RectF e = e(c());
            float f2 = 1.0f - S1;
            float f3 = S1 + 1.0f;
            e.set(uv6.d(e.width(), f2, 2.0f, e.left), ((e.height() * f2) / 2.0f) + e.top, uv6.d(e.width(), f3, 2.0f, e.left), ((e.height() * f3) / 2.0f) + e.top);
            return e;
        }
        RectF rectF = this.y;
        rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
        return rectF;
    }

    public final float c() {
        return this.O.j.getInterpolation(Math.min(1.0f, ((float) (SystemClock.elapsedRealtime() - this.h)) / 200.0f));
    }

    public final Object clone() {
        g62 g62Var = new g62(this.O);
        g62Var.g.set(this.g);
        g62Var.c = this.c;
        g62Var.b = this.b;
        return g62Var;
    }

    public final void d(d62 d62Var, s67 s67Var, boolean z) {
        float f;
        float f2;
        float f3;
        RectF rectF = this.g;
        if (d62Var != null && s67Var != null) {
            this.i = s67Var.l;
            RectF rectF2 = this.q;
            if (z) {
                float c = c();
                RectF rectF3 = this.f;
                if (rectF3 != null) {
                    hl.W1(c, rectF3, rectF, rectF3);
                }
                RectF rectF4 = this.p;
                if (rectF4 != null) {
                    hl.W1(c, rectF4, rectF2, rectF4);
                }
                this.j = hl.S1(this.j, this.k, c);
                this.h = SystemClock.elapsedRealtime();
            }
            float f4 = s67Var.o;
            float f5 = d62Var.b;
            float f6 = f4 / f5;
            float f7 = s67Var.n;
            float f8 = d62Var.a;
            float f9 = f7 / f8;
            this.k = 1.0f;
            rectF.set(f6, f9, (s67Var.e / f5) + f6, (s67Var.f / f8) + f9);
            float M = hl.M(2.0f);
            float M2 = hl.M(qia.U0 - 1);
            int i = this.i;
            if ((i & 5) == 5) {
                f = M2;
            } else {
                f = M;
            }
            if ((i & 6) == 6) {
                f2 = M2;
            } else {
                f2 = M;
            }
            if ((i & 10) == 10) {
                f3 = M2;
            } else {
                f3 = M;
            }
            if ((i & 9) == 9) {
                M = M2;
            }
            rectF2.set(f, f2, f3, M);
            if (this.f == null) {
                RectF rectF5 = new RectF();
                this.f = rectF5;
                rectF5.set(rectF);
            }
            if (this.p == null) {
                RectF rectF6 = new RectF();
                this.p = rectF6;
                rectF6.set(rectF2);
            }
        } else if (z) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            this.j = hl.S1(this.j, this.k, c());
            RectF rectF7 = this.f;
            if (rectF7 != null) {
                hl.W1(c(), rectF7, rectF, this.f);
            }
            this.k = 0.0f;
            this.h = elapsedRealtime;
        } else {
            this.j = 0.0f;
            this.k = 0.0f;
        }
    }

    public final RectF e(float f) {
        RectF rectF;
        h62 h62Var = this.O;
        int i = h62Var.m;
        RectF rectF2 = this.y;
        RectF rectF3 = this.g;
        if (rectF3 != null && this.c != null) {
            float f2 = (rectF3.left * h62Var.r) + h62Var.n;
            float f3 = (rectF3.top * h62Var.s) + h62Var.p;
            float width = rectF3.width() * h62Var.r;
            float height = rectF3.height() * h62Var.s;
            if (f < 1.0f && (rectF = this.f) != null) {
                f2 = hl.S1((rectF.left * h62Var.r) + h62Var.n, f2, f);
                f3 = hl.S1((this.f.top * h62Var.s) + h62Var.p, f3, f);
                width = hl.S1(this.f.width() * h62Var.r, width, f);
                height = hl.S1(this.f.height() * h62Var.s, height, f);
            }
            int i2 = this.i;
            if ((i2 & 4) == 0) {
                float f4 = i;
                f3 += f4;
                height -= f4;
            }
            if ((i2 & 8) == 0) {
                height -= i;
            }
            if ((i2 & 1) == 0) {
                float f5 = i;
                f2 += f5;
                width -= f5;
            }
            if ((i2 & 2) == 0) {
                width -= i;
            }
            rectF2.set(f2, f3, width + f2, height + f3);
            return rectF2;
        }
        rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
        return rectF2;
    }

    public final void f(uq6 uq6Var) {
        i62 i62Var = this.O.z;
        this.b = uq6Var;
        if (uq6Var.b) {
            this.r = hl.h0(uq6Var.E, false, false);
        } else {
            this.r = null;
        }
        ImageReceiver imageReceiver = this.c;
        if (imageReceiver == null) {
            this.c = new ImageReceiver(i62Var);
            this.d = new ImageReceiver(i62Var);
            imageReceiver = this.c;
            imageReceiver.h1 = new i01(this, uq6Var, (byte) 27);
        }
        ImageReceiver imageReceiver2 = imageReceiver;
        int i = uq6Var.C;
        String str = uq6Var.c;
        if (str != null) {
            imageReceiver2.Z(mp5.g(str), null, null, null, xrb.R4, 0L, null, null, 0);
        } else if (uq6Var.I != null) {
            if (uq6Var.b) {
                StringBuilder l = jl9.l(i, "vthumb://", ":");
                l.append(uq6Var.I);
                imageReceiver2.Z(mp5.g(l.toString()), null, null, null, xrb.R4, 0L, null, null, 0);
                this.c.u0 = true;
                return;
            }
            imageReceiver2.o0(uq6Var.J, 0, true);
            ImageReceiver imageReceiver3 = this.c;
            StringBuilder l2 = jl9.l(i, "thumb://", ":");
            l2.append(uq6Var.I);
            imageReceiver3.Z(mp5.g(l2.toString()), null, null, null, xrb.R4, 0L, null, null, 0);
        } else {
            imageReceiver2.g0(xrb.R4);
        }
    }
}
