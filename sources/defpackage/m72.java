package defpackage;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
public final class m72 {
    public TextPaint B;
    public TextPaint C;
    public final n72 O;
    public n72 a;
    public bw6 b;
    public ImageReceiver c;
    public ImageReceiver d;
    public boolean e;
    public float l;
    public float m;
    public float n;
    public float o;
    public jza s;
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

    public m72(n72 n72Var) {
        this.O = n72Var;
        this.a = n72Var;
    }

    public final boolean a(android.graphics.Canvas r34, boolean r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m72.a(android.graphics.Canvas, boolean):boolean");
    }

    public final RectF b() {
        float f = 0.0f;
        if (this.g != null && this.c != null) {
            o72 o72Var = this.O.z;
            m72 m72Var = o72Var.T.b0;
            if (m72Var != null && m72Var.b == this.b) {
                f = o72Var.K;
            }
            float V1 = (((1.0f - f) * 0.2f) + 0.8f) * nm.V1(this.j, this.k, c());
            RectF e = e(c());
            float f2 = 1.0f - V1;
            float f3 = V1 + 1.0f;
            e.set(zt6.d(e.width(), f2, 2.0f, e.left), ((e.height() * f2) / 2.0f) + e.top, zt6.d(e.width(), f3, 2.0f, e.left), ((e.height() * f3) / 2.0f) + e.top);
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
        m72 m72Var = new m72(this.O);
        m72Var.g.set(this.g);
        m72Var.c = this.c;
        m72Var.b = this.b;
        return m72Var;
    }

    public final void d(j72 j72Var, ub7 ub7Var, boolean z) {
        float f;
        float f2;
        float f3;
        RectF rectF = this.g;
        if (j72Var != null && ub7Var != null) {
            this.i = ub7Var.l;
            RectF rectF2 = this.q;
            if (z) {
                float c = c();
                RectF rectF3 = this.f;
                if (rectF3 != null) {
                    nm.Z1(c, rectF3, rectF, rectF3);
                }
                RectF rectF4 = this.p;
                if (rectF4 != null) {
                    nm.Z1(c, rectF4, rectF2, rectF4);
                }
                this.j = nm.V1(this.j, this.k, c);
                this.h = SystemClock.elapsedRealtime();
            }
            float f4 = ub7Var.o;
            float f5 = j72Var.b;
            float f6 = f4 / f5;
            float f7 = ub7Var.n;
            float f8 = j72Var.a;
            float f9 = f7 / f8;
            this.k = 1.0f;
            rectF.set(f6, f9, (ub7Var.e / f5) + f6, (ub7Var.f / f8) + f9);
            float M = nm.M(2.0f);
            float M2 = nm.M(apa.U0 - 1);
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
            this.j = nm.V1(this.j, this.k, c());
            RectF rectF7 = this.f;
            if (rectF7 != null) {
                nm.Z1(c(), rectF7, rectF, this.f);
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
        n72 n72Var = this.O;
        int i = n72Var.m;
        RectF rectF2 = this.y;
        RectF rectF3 = this.g;
        if (rectF3 != null && this.c != null) {
            float f2 = (rectF3.left * n72Var.r) + n72Var.n;
            float f3 = (rectF3.top * n72Var.s) + n72Var.p;
            float width = rectF3.width() * n72Var.r;
            float height = rectF3.height() * n72Var.s;
            if (f < 1.0f && (rectF = this.f) != null) {
                f2 = nm.V1((rectF.left * n72Var.r) + n72Var.n, f2, f);
                f3 = nm.V1((this.f.top * n72Var.s) + n72Var.p, f3, f);
                width = nm.V1(this.f.width() * n72Var.r, width, f);
                height = nm.V1(this.f.height() * n72Var.s, height, f);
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

    public final void f(bw6 bw6Var) {
        o72 o72Var = this.O.z;
        this.b = bw6Var;
        if (bw6Var.b) {
            this.r = nm.h0(bw6Var.E, false, false);
        } else {
            this.r = null;
        }
        ImageReceiver imageReceiver = this.c;
        if (imageReceiver == null) {
            this.c = new ImageReceiver(o72Var);
            this.d = new ImageReceiver(o72Var);
            imageReceiver = this.c;
            imageReceiver.k1 = new z11(this, bw6Var, (byte) 27);
        }
        ImageReceiver imageReceiver2 = imageReceiver;
        int i = bw6Var.C;
        String str = bw6Var.c;
        if (str != null) {
            imageReceiver2.X(au5.g(str), null, null, null, yle.L4, 0L, null, null, 0);
        } else if (bw6Var.I != null) {
            if (bw6Var.b) {
                StringBuilder m = mob.m(i, "vthumb://", ":");
                m.append(bw6Var.I);
                imageReceiver2.X(au5.g(m.toString()), null, null, null, yle.L4, 0L, null, null, 0);
                this.c.x0 = true;
                return;
            }
            imageReceiver2.m0(bw6Var.J, 0, true);
            ImageReceiver imageReceiver3 = this.c;
            StringBuilder m2 = mob.m(i, "thumb://", ":");
            m2.append(bw6Var.I);
            imageReceiver3.X(au5.g(m2.toString()), null, null, null, yle.L4, 0L, null, null, 0);
        } else {
            imageReceiver2.e0(yle.L4);
        }
    }
}
