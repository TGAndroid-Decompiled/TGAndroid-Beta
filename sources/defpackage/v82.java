package defpackage;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.SystemClock;
import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
public final class v82 {
    public TextPaint B;
    public TextPaint C;
    public final w82 O;
    public w82 a;
    public p07 b;
    public ImageReceiver c;
    public ImageReceiver d;
    public boolean e;
    public float l;
    public float m;
    public float n;
    public float o;
    public a7b s;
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

    public v82(w82 w82Var) {
        this.O = w82Var;
        this.a = w82Var;
    }

    public final boolean a(android.graphics.Canvas r34, boolean r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v82.a(android.graphics.Canvas, boolean):boolean");
    }

    public final RectF b() {
        float f = 0.0f;
        if (this.g != null && this.c != null) {
            x82 x82Var = this.O.z;
            v82 v82Var = x82Var.T.b0;
            if (v82Var != null && v82Var.b == this.b) {
                f = x82Var.K;
            }
            float U1 = (((1.0f - f) * 0.2f) + 0.8f) * cm.U1(this.j, this.k, c());
            RectF e = e(c());
            float f2 = 1.0f - U1;
            float f3 = U1 + 1.0f;
            e.set(ny6.b(e.width(), f2, 2.0f, e.left), ((e.height() * f2) / 2.0f) + e.top, ny6.b(e.width(), f3, 2.0f, e.left), ((e.height() * f3) / 2.0f) + e.top);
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
        v82 v82Var = new v82(this.O);
        v82Var.g.set(this.g);
        v82Var.c = this.c;
        v82Var.b = this.b;
        return v82Var;
    }

    public final void d(s82 s82Var, mg7 mg7Var, boolean z) {
        float f;
        float f2;
        float f3;
        RectF rectF = this.g;
        if (s82Var != null && mg7Var != null) {
            this.i = mg7Var.l;
            RectF rectF2 = this.q;
            if (z) {
                float c = c();
                RectF rectF3 = this.f;
                if (rectF3 != null) {
                    cm.Y1(c, rectF3, rectF, rectF3);
                }
                RectF rectF4 = this.p;
                if (rectF4 != null) {
                    cm.Y1(c, rectF4, rectF2, rectF4);
                }
                this.j = cm.U1(this.j, this.k, c);
                this.h = SystemClock.elapsedRealtime();
            }
            float f4 = mg7Var.o;
            float f5 = s82Var.b;
            float f6 = f4 / f5;
            float f7 = mg7Var.n;
            float f8 = s82Var.a;
            float f9 = f7 / f8;
            this.k = 1.0f;
            rectF.set(f6, f9, (mg7Var.e / f5) + f6, (mg7Var.f / f8) + f9);
            float M = cm.M(2.0f);
            float M2 = cm.M(hwa.U0 - 1);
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
            this.j = cm.U1(this.j, this.k, c());
            RectF rectF7 = this.f;
            if (rectF7 != null) {
                cm.Y1(c(), rectF7, rectF, this.f);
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
        w82 w82Var = this.O;
        int i = w82Var.m;
        RectF rectF2 = this.y;
        RectF rectF3 = this.g;
        if (rectF3 != null && this.c != null) {
            float f2 = (rectF3.left * w82Var.r) + w82Var.n;
            float f3 = (rectF3.top * w82Var.s) + w82Var.p;
            float width = rectF3.width() * w82Var.r;
            float height = rectF3.height() * w82Var.s;
            if (f < 1.0f && (rectF = this.f) != null) {
                f2 = cm.U1((rectF.left * w82Var.r) + w82Var.n, f2, f);
                f3 = cm.U1((this.f.top * w82Var.s) + w82Var.p, f3, f);
                width = cm.U1(this.f.width() * w82Var.r, width, f);
                height = cm.U1(this.f.height() * w82Var.s, height, f);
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

    public final void f(p07 p07Var) {
        x82 x82Var = this.O.z;
        this.b = p07Var;
        if (p07Var.b) {
            this.r = cm.h0(p07Var.E, false, false);
        } else {
            this.r = null;
        }
        ImageReceiver imageReceiver = this.c;
        if (imageReceiver == null) {
            this.c = new ImageReceiver(x82Var);
            this.d = new ImageReceiver(x82Var);
            imageReceiver = this.c;
            imageReceiver.k1 = new g21(this, p07Var, (byte) 27);
        }
        ImageReceiver imageReceiver2 = imageReceiver;
        int i = p07Var.C;
        String str = p07Var.c;
        if (str != null) {
            imageReceiver2.Y(qy5.g(str), null, null, null, j6c.L4, 0L, null, null, 0);
        } else if (p07Var.I != null) {
            if (p07Var.b) {
                StringBuilder m = le9.m(i, "vthumb://", ":");
                m.append(p07Var.I);
                imageReceiver2.Y(qy5.g(m.toString()), null, null, null, j6c.L4, 0L, null, null, 0);
                this.c.x0 = true;
                return;
            }
            imageReceiver2.n0(p07Var.J, 0, true);
            ImageReceiver imageReceiver3 = this.c;
            StringBuilder m2 = le9.m(i, "thumb://", ":");
            m2.append(p07Var.I);
            imageReceiver3.Y(qy5.g(m2.toString()), null, null, null, j6c.L4, 0L, null, null, 0);
        } else {
            imageReceiver2.f0(j6c.L4);
        }
    }
}
