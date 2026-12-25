package defpackage;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
public final class q92 {
    public TextPaint B;
    public TextPaint C;
    public final r92 O;
    public r92 a;
    public l17 b;
    public ImageReceiver c;
    public ImageReceiver d;
    public boolean e;
    public float l;
    public float m;
    public float n;
    public float o;
    public y7b s;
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

    public q92(r92 r92Var) {
        this.O = r92Var;
        this.a = r92Var;
    }

    public final boolean a(android.graphics.Canvas r34, boolean r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q92.a(android.graphics.Canvas, boolean):boolean");
    }

    public final RectF b() {
        float f = 0.0f;
        if (this.g != null && this.c != null) {
            s92 s92Var = this.O.z;
            q92 q92Var = s92Var.T.b0;
            if (q92Var != null && q92Var.b == this.b) {
                f = s92Var.K;
            }
            float V1 = (((1.0f - f) * 0.2f) + 0.8f) * cn.V1(this.j, this.k, c());
            RectF e = e(c());
            float f2 = 1.0f - V1;
            float f3 = V1 + 1.0f;
            e.set(jz6.c(e.width(), f2, 2.0f, e.left), ((e.height() * f2) / 2.0f) + e.top, jz6.c(e.width(), f3, 2.0f, e.left), ((e.height() * f3) / 2.0f) + e.top);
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
        q92 q92Var = new q92(this.O);
        q92Var.g.set(this.g);
        q92Var.c = this.c;
        q92Var.b = this.b;
        return q92Var;
    }

    public final void d(n92 n92Var, ih7 ih7Var, boolean z) {
        float f;
        float f2;
        float f3;
        RectF rectF = this.g;
        if (n92Var != null && ih7Var != null) {
            this.i = ih7Var.l;
            RectF rectF2 = this.q;
            if (z) {
                float c = c();
                RectF rectF3 = this.f;
                if (rectF3 != null) {
                    cn.Z1(c, rectF3, rectF, rectF3);
                }
                RectF rectF4 = this.p;
                if (rectF4 != null) {
                    cn.Z1(c, rectF4, rectF2, rectF4);
                }
                this.j = cn.V1(this.j, this.k, c);
                this.h = SystemClock.elapsedRealtime();
            }
            float f4 = ih7Var.o;
            float f5 = n92Var.b;
            float f6 = f4 / f5;
            float f7 = ih7Var.n;
            float f8 = n92Var.a;
            float f9 = f7 / f8;
            this.k = 1.0f;
            rectF.set(f6, f9, (ih7Var.e / f5) + f6, (ih7Var.f / f8) + f9);
            float M = cn.M(2.0f);
            float M2 = cn.M(xwa.U0 - 1);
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
            this.j = cn.V1(this.j, this.k, c());
            RectF rectF7 = this.f;
            if (rectF7 != null) {
                cn.Z1(c(), rectF7, rectF, this.f);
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
        r92 r92Var = this.O;
        int i = r92Var.m;
        RectF rectF2 = this.y;
        RectF rectF3 = this.g;
        if (rectF3 != null && this.c != null) {
            float f2 = (rectF3.left * r92Var.r) + r92Var.n;
            float f3 = (rectF3.top * r92Var.s) + r92Var.p;
            float width = rectF3.width() * r92Var.r;
            float height = rectF3.height() * r92Var.s;
            if (f < 1.0f && (rectF = this.f) != null) {
                f2 = cn.V1((rectF.left * r92Var.r) + r92Var.n, f2, f);
                f3 = cn.V1((this.f.top * r92Var.s) + r92Var.p, f3, f);
                width = cn.V1(this.f.width() * r92Var.r, width, f);
                height = cn.V1(this.f.height() * r92Var.s, height, f);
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

    public final void f(l17 l17Var) {
        s92 s92Var = this.O.z;
        this.b = l17Var;
        if (l17Var.b) {
            this.r = cn.h0(l17Var.E, false, false);
        } else {
            this.r = null;
        }
        ImageReceiver imageReceiver = this.c;
        if (imageReceiver == null) {
            this.c = new ImageReceiver(s92Var);
            this.d = new ImageReceiver(s92Var);
            imageReceiver = this.c;
            imageReceiver.k1 = new e31(this, l17Var, (byte) 27);
        }
        ImageReceiver imageReceiver2 = imageReceiver;
        int i = l17Var.C;
        String str = l17Var.c;
        if (str != null) {
            imageReceiver2.Y(tz5.g(str), null, null, null, d7c.L4, 0L, null, null, 0);
        } else if (l17Var.I != null) {
            if (l17Var.b) {
                StringBuilder l = bxb.l(i, "vthumb://", ":");
                l.append(l17Var.I);
                imageReceiver2.Y(tz5.g(l.toString()), null, null, null, d7c.L4, 0L, null, null, 0);
                this.c.x0 = true;
                return;
            }
            imageReceiver2.n0(l17Var.J, 0, true);
            ImageReceiver imageReceiver3 = this.c;
            StringBuilder l2 = bxb.l(i, "thumb://", ":");
            l2.append(l17Var.I);
            imageReceiver3.Y(tz5.g(l2.toString()), null, null, null, d7c.L4, 0L, null, null, 0);
        } else {
            imageReceiver2.f0(d7c.L4);
        }
    }
}
