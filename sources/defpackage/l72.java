package defpackage;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
public final class l72 {
    public TextPaint B;
    public TextPaint C;
    public final m72 O;
    public m72 a;
    public uu6 b;
    public ImageReceiver c;
    public ImageReceiver d;
    public boolean e;
    public float l;
    public float m;
    public float n;
    public float o;
    public oxa s;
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

    public l72(m72 m72Var) {
        this.O = m72Var;
        this.a = m72Var;
    }

    public final boolean a(android.graphics.Canvas r34, boolean r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l72.a(android.graphics.Canvas, boolean):boolean");
    }

    public final RectF b() {
        float f = 0.0f;
        if (this.g != null && this.c != null) {
            n72 n72Var = this.O.z;
            l72 l72Var = n72Var.T.b0;
            if (l72Var != null && l72Var.b == this.b) {
                f = n72Var.K;
            }
            float V1 = (((1.0f - f) * 0.2f) + 0.8f) * nm.V1(this.j, this.k, c());
            RectF e = e(c());
            float f2 = 1.0f - V1;
            float f3 = V1 + 1.0f;
            e.set(ss6.d(e.width(), f2, 2.0f, e.left), ((e.height() * f2) / 2.0f) + e.top, ss6.d(e.width(), f3, 2.0f, e.left), ((e.height() * f3) / 2.0f) + e.top);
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
        l72 l72Var = new l72(this.O);
        l72Var.g.set(this.g);
        l72Var.c = this.c;
        l72Var.b = this.b;
        return l72Var;
    }

    public final void d(i72 i72Var, oa7 oa7Var, boolean z) {
        float f;
        float f2;
        float f3;
        RectF rectF = this.g;
        if (i72Var != null && oa7Var != null) {
            this.i = oa7Var.l;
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
            float f4 = oa7Var.o;
            float f5 = i72Var.b;
            float f6 = f4 / f5;
            float f7 = oa7Var.n;
            float f8 = i72Var.a;
            float f9 = f7 / f8;
            this.k = 1.0f;
            rectF.set(f6, f9, (oa7Var.e / f5) + f6, (oa7Var.f / f8) + f9);
            float M = nm.M(2.0f);
            float M2 = nm.M(fna.U0 - 1);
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
        m72 m72Var = this.O;
        int i = m72Var.m;
        RectF rectF2 = this.y;
        RectF rectF3 = this.g;
        if (rectF3 != null && this.c != null) {
            float f2 = (rectF3.left * m72Var.r) + m72Var.n;
            float f3 = (rectF3.top * m72Var.s) + m72Var.p;
            float width = rectF3.width() * m72Var.r;
            float height = rectF3.height() * m72Var.s;
            if (f < 1.0f && (rectF = this.f) != null) {
                f2 = nm.V1((rectF.left * m72Var.r) + m72Var.n, f2, f);
                f3 = nm.V1((this.f.top * m72Var.s) + m72Var.p, f3, f);
                width = nm.V1(this.f.width() * m72Var.r, width, f);
                height = nm.V1(this.f.height() * m72Var.s, height, f);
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

    public final void f(uu6 uu6Var) {
        n72 n72Var = this.O.z;
        this.b = uu6Var;
        if (uu6Var.b) {
            this.r = nm.h0(uu6Var.E, false, false);
        } else {
            this.r = null;
        }
        ImageReceiver imageReceiver = this.c;
        if (imageReceiver == null) {
            this.c = new ImageReceiver(n72Var);
            this.d = new ImageReceiver(n72Var);
            imageReceiver = this.c;
            imageReceiver.k1 = new y11(this, uu6Var, (byte) 27);
        }
        ImageReceiver imageReceiver2 = imageReceiver;
        int i = uu6Var.C;
        String str = uu6Var.c;
        if (str != null) {
            imageReceiver2.X(yt5.g(str), null, null, null, aje.L4, 0L, null, null, 0);
        } else if (uu6Var.I != null) {
            if (uu6Var.b) {
                StringBuilder m = emb.m(i, "vthumb://", ":");
                m.append(uu6Var.I);
                imageReceiver2.X(yt5.g(m.toString()), null, null, null, aje.L4, 0L, null, null, 0);
                this.c.x0 = true;
                return;
            }
            imageReceiver2.m0(uu6Var.J, 0, true);
            ImageReceiver imageReceiver3 = this.c;
            StringBuilder m2 = emb.m(i, "thumb://", ":");
            m2.append(uu6Var.I);
            imageReceiver3.X(yt5.g(m2.toString()), null, null, null, aje.L4, 0L, null, null, 0);
        } else {
            imageReceiver2.e0(aje.L4);
        }
    }
}
