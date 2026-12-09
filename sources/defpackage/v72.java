package defpackage;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
public final class v72 {
    public TextPaint B;
    public TextPaint C;
    public final w72 O;
    public w72 a;
    public hu6 b;
    public ImageReceiver c;
    public ImageReceiver d;
    public boolean e;
    public float l;
    public float m;
    public float n;
    public float o;
    public vxa s;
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

    public v72(w72 w72Var) {
        this.O = w72Var;
        this.a = w72Var;
    }

    public final boolean a(android.graphics.Canvas r35, boolean r36) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v72.a(android.graphics.Canvas, boolean):boolean");
    }

    public final RectF b() {
        float f = 0.0f;
        if (this.g != null && this.c != null) {
            x72 x72Var = this.O.z;
            v72 v72Var = x72Var.Q.V;
            if (v72Var != null && v72Var.b == this.b) {
                f = x72Var.H;
            }
            float U1 = (((1.0f - f) * 0.2f) + 0.8f) * bm.U1(this.j, this.k, c());
            RectF e = e(c());
            float f2 = 1.0f - U1;
            float f3 = U1 + 1.0f;
            e.set(j07.d(e.width(), f2, 2.0f, e.left), ((e.height() * f2) / 2.0f) + e.top, j07.d(e.width(), f3, 2.0f, e.left), ((e.height() * f3) / 2.0f) + e.top);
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
        v72 v72Var = new v72(this.O);
        v72Var.g.set(this.g);
        v72Var.c = this.c;
        v72Var.b = this.b;
        return v72Var;
    }

    public final void d(s72 s72Var, ha7 ha7Var, boolean z) {
        float f;
        float f2;
        float f3;
        RectF rectF = this.g;
        if (s72Var != null && ha7Var != null) {
            this.i = ha7Var.l;
            RectF rectF2 = this.q;
            if (z) {
                float c = c();
                RectF rectF3 = this.f;
                if (rectF3 != null) {
                    bm.Y1(c, rectF3, rectF, rectF3);
                }
                RectF rectF4 = this.p;
                if (rectF4 != null) {
                    bm.Y1(c, rectF4, rectF2, rectF4);
                }
                this.j = bm.U1(this.j, this.k, c);
                this.h = SystemClock.elapsedRealtime();
            }
            float f4 = ha7Var.o;
            float f5 = s72Var.b;
            float f6 = f4 / f5;
            float f7 = ha7Var.n;
            float f8 = s72Var.a;
            float f9 = f7 / f8;
            this.k = 1.0f;
            rectF.set(f6, f9, (ha7Var.e / f5) + f6, (ha7Var.f / f8) + f9);
            float M = bm.M(2.0f);
            float M2 = bm.M(bna.T0 - 1);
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
            this.j = bm.U1(this.j, this.k, c());
            RectF rectF7 = this.f;
            if (rectF7 != null) {
                bm.Y1(c(), rectF7, rectF, this.f);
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
        w72 w72Var = this.O;
        int i = w72Var.m;
        RectF rectF2 = this.y;
        RectF rectF3 = this.g;
        if (rectF3 != null && this.c != null) {
            float f2 = (rectF3.left * w72Var.r) + w72Var.n;
            float f3 = (rectF3.top * w72Var.s) + w72Var.p;
            float width = rectF3.width() * w72Var.r;
            float height = rectF3.height() * w72Var.s;
            if (f < 1.0f && (rectF = this.f) != null) {
                f2 = bm.U1((rectF.left * w72Var.r) + w72Var.n, f2, f);
                f3 = bm.U1((this.f.top * w72Var.s) + w72Var.p, f3, f);
                width = bm.U1(this.f.width() * w72Var.r, width, f);
                height = bm.U1(this.f.height() * w72Var.s, height, f);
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

    public final void f(hu6 hu6Var) {
        x72 x72Var = this.O.z;
        this.b = hu6Var;
        if (hu6Var.b) {
            this.r = bm.h0(hu6Var.E, false, false);
        } else {
            this.r = null;
        }
        ImageReceiver imageReceiver = this.c;
        if (imageReceiver == null) {
            this.c = new ImageReceiver(x72Var);
            this.d = new ImageReceiver(x72Var);
            imageReceiver = this.c;
            imageReceiver.h1 = new q11(this, hu6Var, (byte) 27);
        }
        ImageReceiver imageReceiver2 = imageReceiver;
        int i = hu6Var.C;
        String str = hu6Var.c;
        if (str != null) {
            imageReceiver2.Z(ws5.g(str), null, null, null, nwb.R4, 0L, null, null, 0);
        } else if (hu6Var.I != null) {
            if (hu6Var.b) {
                StringBuilder m = op9.m(i, "vthumb://", ":");
                m.append(hu6Var.I);
                imageReceiver2.Z(ws5.g(m.toString()), null, null, null, nwb.R4, 0L, null, null, 0);
                this.c.u0 = true;
                return;
            }
            imageReceiver2.o0(hu6Var.J, 0, true);
            ImageReceiver imageReceiver3 = this.c;
            StringBuilder m2 = op9.m(i, "thumb://", ":");
            m2.append(hu6Var.I);
            imageReceiver3.Z(ws5.g(m2.toString()), null, null, null, nwb.R4, 0L, null, null, 0);
        } else {
            imageReceiver2.g0(nwb.R4);
        }
    }
}
