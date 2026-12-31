package defpackage;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
public final class h62 {
    public TextPaint B;
    public TextPaint C;
    public final i62 O;
    public i62 a;
    public ds6 b;
    public ImageReceiver c;
    public ImageReceiver d;
    public boolean e;
    public float l;
    public float m;
    public float n;
    public float o;
    public rsa s;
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

    public h62(i62 i62Var) {
        this.O = i62Var;
        this.a = i62Var;
    }

    public final boolean a(android.graphics.Canvas r34, boolean r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h62.a(android.graphics.Canvas, boolean):boolean");
    }

    public final RectF b() {
        float f = 0.0f;
        if (this.g != null && this.c != null) {
            j62 j62Var = this.O.z;
            h62 h62Var = j62Var.T.b0;
            if (h62Var != null && h62Var.b == this.b) {
                f = j62Var.K;
            }
            float V1 = (((1.0f - f) * 0.2f) + 0.8f) * pm.V1(this.j, this.k, c());
            RectF e = e(c());
            float f2 = 1.0f - V1;
            float f3 = V1 + 1.0f;
            e.set(zo6.e(e.width(), f2, 2.0f, e.left), ((e.height() * f2) / 2.0f) + e.top, zo6.e(e.width(), f3, 2.0f, e.left), ((e.height() * f3) / 2.0f) + e.top);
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
        h62 h62Var = new h62(this.O);
        h62Var.g.set(this.g);
        h62Var.c = this.c;
        h62Var.b = this.b;
        return h62Var;
    }

    public final void d(e62 e62Var, r77 r77Var, boolean z) {
        float f;
        float f2;
        float f3;
        RectF rectF = this.g;
        if (e62Var != null && r77Var != null) {
            this.i = r77Var.l;
            RectF rectF2 = this.q;
            if (z) {
                float c = c();
                RectF rectF3 = this.f;
                if (rectF3 != null) {
                    pm.Z1(c, rectF3, rectF, rectF3);
                }
                RectF rectF4 = this.p;
                if (rectF4 != null) {
                    pm.Z1(c, rectF4, rectF2, rectF4);
                }
                this.j = pm.V1(this.j, this.k, c);
                this.h = SystemClock.elapsedRealtime();
            }
            float f4 = r77Var.o;
            float f5 = e62Var.b;
            float f6 = f4 / f5;
            float f7 = r77Var.n;
            float f8 = e62Var.a;
            float f9 = f7 / f8;
            this.k = 1.0f;
            rectF.set(f6, f9, (r77Var.e / f5) + f6, (r77Var.f / f8) + f9);
            float M = pm.M(2.0f);
            float M2 = pm.M(oia.U0 - 1);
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
            this.j = pm.V1(this.j, this.k, c());
            RectF rectF7 = this.f;
            if (rectF7 != null) {
                pm.Z1(c(), rectF7, rectF, this.f);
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
        i62 i62Var = this.O;
        int i = i62Var.m;
        RectF rectF2 = this.y;
        RectF rectF3 = this.g;
        if (rectF3 != null && this.c != null) {
            float f2 = (rectF3.left * i62Var.r) + i62Var.n;
            float f3 = (rectF3.top * i62Var.s) + i62Var.p;
            float width = rectF3.width() * i62Var.r;
            float height = rectF3.height() * i62Var.s;
            if (f < 1.0f && (rectF = this.f) != null) {
                f2 = pm.V1((rectF.left * i62Var.r) + i62Var.n, f2, f);
                f3 = pm.V1((this.f.top * i62Var.s) + i62Var.p, f3, f);
                width = pm.V1(this.f.width() * i62Var.r, width, f);
                height = pm.V1(this.f.height() * i62Var.s, height, f);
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

    public final void f(ds6 ds6Var) {
        j62 j62Var = this.O.z;
        this.b = ds6Var;
        if (ds6Var.b) {
            this.r = pm.h0(ds6Var.E, false, false);
        } else {
            this.r = null;
        }
        ImageReceiver imageReceiver = this.c;
        if (imageReceiver == null) {
            this.c = new ImageReceiver(j62Var);
            this.d = new ImageReceiver(j62Var);
            imageReceiver = this.c;
            imageReceiver.k1 = new o11(this, ds6Var, (byte) 27);
        }
        ImageReceiver imageReceiver2 = imageReceiver;
        int i = ds6Var.C;
        String str = ds6Var.c;
        if (str != null) {
            imageReceiver2.X(tq5.g(str), null, null, null, ave.L4, 0L, null, null, 0);
        } else if (ds6Var.I != null) {
            if (ds6Var.b) {
                StringBuilder n = loa.n(i, "vthumb://", ":");
                n.append(ds6Var.I);
                imageReceiver2.X(tq5.g(n.toString()), null, null, null, ave.L4, 0L, null, null, 0);
                this.c.x0 = true;
                return;
            }
            imageReceiver2.m0(ds6Var.J, 0, true);
            ImageReceiver imageReceiver3 = this.c;
            StringBuilder n2 = loa.n(i, "thumb://", ":");
            n2.append(ds6Var.I);
            imageReceiver3.X(tq5.g(n2.toString()), null, null, null, ave.L4, 0L, null, null, 0);
        } else {
            imageReceiver2.e0(ave.L4);
        }
    }
}
