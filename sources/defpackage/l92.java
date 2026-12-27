package defpackage;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
public final class l92 {
    public TextPaint B;
    public TextPaint C;
    public final m92 O;
    public m92 a;
    public t17 b;
    public ImageReceiver c;
    public ImageReceiver d;
    public boolean e;
    public float l;
    public float m;
    public float n;
    public float o;
    public q8b s;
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

    public l92(m92 m92Var) {
        this.O = m92Var;
        this.a = m92Var;
    }

    public final boolean a(android.graphics.Canvas r34, boolean r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l92.a(android.graphics.Canvas, boolean):boolean");
    }

    public final RectF b() {
        float f = 0.0f;
        if (this.g != null && this.c != null) {
            n92 n92Var = this.O.z;
            l92 l92Var = n92Var.T.b0;
            if (l92Var != null && l92Var.b == this.b) {
                f = n92Var.K;
            }
            float V1 = (((1.0f - f) * 0.2f) + 0.8f) * an.V1(this.j, this.k, c());
            RectF e = e(c());
            float f2 = 1.0f - V1;
            float f3 = V1 + 1.0f;
            e.set(qz6.c(e.width(), f2, 2.0f, e.left), ((e.height() * f2) / 2.0f) + e.top, qz6.c(e.width(), f3, 2.0f, e.left), ((e.height() * f3) / 2.0f) + e.top);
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
        l92 l92Var = new l92(this.O);
        l92Var.g.set(this.g);
        l92Var.c = this.c;
        l92Var.b = this.b;
        return l92Var;
    }

    public final void d(i92 i92Var, nh7 nh7Var, boolean z) {
        float f;
        float f2;
        float f3;
        RectF rectF = this.g;
        if (i92Var != null && nh7Var != null) {
            this.i = nh7Var.l;
            RectF rectF2 = this.q;
            if (z) {
                float c = c();
                RectF rectF3 = this.f;
                if (rectF3 != null) {
                    an.Z1(c, rectF3, rectF, rectF3);
                }
                RectF rectF4 = this.p;
                if (rectF4 != null) {
                    an.Z1(c, rectF4, rectF2, rectF4);
                }
                this.j = an.V1(this.j, this.k, c);
                this.h = SystemClock.elapsedRealtime();
            }
            float f4 = nh7Var.o;
            float f5 = i92Var.b;
            float f6 = f4 / f5;
            float f7 = nh7Var.n;
            float f8 = i92Var.a;
            float f9 = f7 / f8;
            this.k = 1.0f;
            rectF.set(f6, f9, (nh7Var.e / f5) + f6, (nh7Var.f / f8) + f9);
            float M = an.M(2.0f);
            float M2 = an.M(pxa.U0 - 1);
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
            this.j = an.V1(this.j, this.k, c());
            RectF rectF7 = this.f;
            if (rectF7 != null) {
                an.Z1(c(), rectF7, rectF, this.f);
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
        m92 m92Var = this.O;
        int i = m92Var.m;
        RectF rectF2 = this.y;
        RectF rectF3 = this.g;
        if (rectF3 != null && this.c != null) {
            float f2 = (rectF3.left * m92Var.r) + m92Var.n;
            float f3 = (rectF3.top * m92Var.s) + m92Var.p;
            float width = rectF3.width() * m92Var.r;
            float height = rectF3.height() * m92Var.s;
            if (f < 1.0f && (rectF = this.f) != null) {
                f2 = an.V1((rectF.left * m92Var.r) + m92Var.n, f2, f);
                f3 = an.V1((this.f.top * m92Var.s) + m92Var.p, f3, f);
                width = an.V1(this.f.width() * m92Var.r, width, f);
                height = an.V1(this.f.height() * m92Var.s, height, f);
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

    public final void f(t17 t17Var) {
        n92 n92Var = this.O.z;
        this.b = t17Var;
        if (t17Var.b) {
            this.r = an.h0(t17Var.E, false, false);
        } else {
            this.r = null;
        }
        ImageReceiver imageReceiver = this.c;
        if (imageReceiver == null) {
            this.c = new ImageReceiver(n92Var);
            this.d = new ImageReceiver(n92Var);
            imageReceiver = this.c;
            imageReceiver.k1 = new a31(this, t17Var, (byte) 27);
        }
        ImageReceiver imageReceiver2 = imageReceiver;
        int i = t17Var.C;
        String str = t17Var.c;
        if (str != null) {
            imageReceiver2.Y(oz5.g(str), null, null, null, ord.L4, 0L, null, null, 0);
        } else if (t17Var.I != null) {
            if (t17Var.b) {
                StringBuilder l = ayb.l(i, "vthumb://", ":");
                l.append(t17Var.I);
                imageReceiver2.Y(oz5.g(l.toString()), null, null, null, ord.L4, 0L, null, null, 0);
                this.c.x0 = true;
                return;
            }
            imageReceiver2.n0(t17Var.J, 0, true);
            ImageReceiver imageReceiver3 = this.c;
            StringBuilder l2 = ayb.l(i, "thumb://", ":");
            l2.append(t17Var.I);
            imageReceiver3.Y(oz5.g(l2.toString()), null, null, null, ord.L4, 0L, null, null, 0);
        } else {
            imageReceiver2.f0(ord.L4);
        }
    }
}
