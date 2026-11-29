package defpackage;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
public final class c72 {
    public TextPaint B;
    public TextPaint C;
    public final d72 O;
    public d72 a;
    public lq6 b;
    public ImageReceiver c;
    public ImageReceiver d;
    public boolean e;
    public float l;
    public float m;
    public float n;
    public float o;
    public hsa s;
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

    public c72(d72 d72Var) {
        this.O = d72Var;
        this.a = d72Var;
    }

    public final boolean a(android.graphics.Canvas r35, boolean r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c72.a(android.graphics.Canvas, boolean):boolean");
    }

    public final RectF b() {
        float f = 0.0f;
        if (this.g != null && this.c != null) {
            e72 e72Var = this.O.z;
            c72 c72Var = e72Var.Q.K;
            if (c72Var != null && c72Var.b == this.b) {
                f = e72Var.H;
            }
            float R1 = (((1.0f - f) * 0.2f) + 0.8f) * hm.R1(this.j, this.k, c());
            RectF e = e(c());
            float f2 = 1.0f - R1;
            float f3 = R1 + 1.0f;
            e.set(ow6.d(e.width(), f2, 2.0f, e.left), ((e.height() * f2) / 2.0f) + e.top, ow6.d(e.width(), f3, 2.0f, e.left), ((e.height() * f3) / 2.0f) + e.top);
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
        c72 c72Var = new c72(this.O);
        c72Var.g.set(this.g);
        c72Var.c = this.c;
        c72Var.b = this.b;
        return c72Var;
    }

    public final void d(z62 z62Var, k67 k67Var, boolean z) {
        float f;
        float f2;
        float f3;
        RectF rectF = this.g;
        if (z62Var != null && k67Var != null) {
            this.i = k67Var.l;
            RectF rectF2 = this.q;
            if (z) {
                float c = c();
                RectF rectF3 = this.f;
                if (rectF3 != null) {
                    hm.X1(rectF3, rectF, c, rectF3);
                }
                RectF rectF4 = this.p;
                if (rectF4 != null) {
                    hm.X1(rectF4, rectF2, c, rectF4);
                }
                this.j = hm.R1(this.j, this.k, c);
                this.h = SystemClock.elapsedRealtime();
            }
            float f4 = k67Var.o;
            float f5 = z62Var.b;
            float f6 = f4 / f5;
            float f7 = k67Var.n;
            float f8 = z62Var.a;
            float f9 = f7 / f8;
            this.k = 1.0f;
            rectF.set(f6, f9, (k67Var.e / f5) + f6, (k67Var.f / f8) + f9);
            float L = hm.L(2.0f);
            float L2 = hm.L(rha.U0 - 1);
            int i = this.i;
            if ((i & 5) == 5) {
                f = L2;
            } else {
                f = L;
            }
            if ((i & 6) == 6) {
                f2 = L2;
            } else {
                f2 = L;
            }
            if ((i & 10) == 10) {
                f3 = L2;
            } else {
                f3 = L;
            }
            if ((i & 9) == 9) {
                L = L2;
            }
            rectF2.set(f, f2, f3, L);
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
            this.j = hm.R1(this.j, this.k, c());
            RectF rectF7 = this.f;
            if (rectF7 != null) {
                hm.X1(rectF7, rectF, c(), this.f);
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
        d72 d72Var = this.O;
        int i = d72Var.m;
        RectF rectF2 = this.y;
        RectF rectF3 = this.g;
        if (rectF3 != null && this.c != null) {
            float f2 = (rectF3.left * d72Var.r) + d72Var.n;
            float f3 = (rectF3.top * d72Var.s) + d72Var.p;
            float width = rectF3.width() * d72Var.r;
            float height = rectF3.height() * d72Var.s;
            if (f < 1.0f && (rectF = this.f) != null) {
                f2 = hm.R1((rectF.left * d72Var.r) + d72Var.n, f2, f);
                f3 = hm.R1((this.f.top * d72Var.s) + d72Var.p, f3, f);
                width = hm.R1(this.f.width() * d72Var.r, width, f);
                height = hm.R1(this.f.height() * d72Var.s, height, f);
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

    public final void f(lq6 lq6Var) {
        e72 e72Var = this.O.z;
        this.b = lq6Var;
        if (lq6Var.b) {
            this.r = hm.g0(lq6Var.E, false, false);
        } else {
            this.r = null;
        }
        ImageReceiver imageReceiver = this.c;
        if (imageReceiver == null) {
            this.c = new ImageReceiver(e72Var);
            this.d = new ImageReceiver(e72Var);
            imageReceiver = this.c;
            imageReceiver.h1 = new h11(this, lq6Var, (byte) 27);
        }
        ImageReceiver imageReceiver2 = imageReceiver;
        int i = lq6Var.C;
        String str = lq6Var.c;
        if (str != null) {
            imageReceiver2.Z(ep5.g(str), null, null, null, brb.R4, 0L, null, null, 0);
        } else if (lq6Var.I != null) {
            if (lq6Var.b) {
                StringBuilder m = mk9.m(i, "vthumb://", ":");
                m.append(lq6Var.I);
                imageReceiver2.Z(ep5.g(m.toString()), null, null, null, brb.R4, 0L, null, null, 0);
                this.c.u0 = true;
                return;
            }
            imageReceiver2.o0(lq6Var.J, 0, true);
            ImageReceiver imageReceiver3 = this.c;
            StringBuilder m2 = mk9.m(i, "thumb://", ":");
            m2.append(lq6Var.I);
            imageReceiver3.Z(ep5.g(m2.toString()), null, null, null, brb.R4, 0L, null, null, 0);
        } else {
            imageReceiver2.g0(brb.R4);
        }
    }
}
