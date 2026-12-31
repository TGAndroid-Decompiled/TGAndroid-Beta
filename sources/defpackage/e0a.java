package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class e0a extends Drawable {
    public final Paint b;
    public boolean f;
    public byte j;
    public boolean m;
    public qv6 o;
    public float p;
    public float q;
    public float r;
    public int a = 255;
    private Path c = new Path();
    public final RectF d = new RectF();
    public long e = -1;
    public float g = 0.0f;
    public float h = 0.0f;
    public final float[] i = new float[2];
    public byte k = 0;
    public boolean l = false;
    public final un n = new un(1.0f, new jj9(this, (byte) 21), 0, 350, t43.h);

    public e0a() {
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeWidth(pm.M(1.333f));
    }

    public final void a(int i) {
        Paint paint = this.b;
        paint.setColor(i);
        this.a = paint.getAlpha();
        paint.setAlpha(255);
    }

    public final void b(int i) {
        c(i, true, false);
    }

    public final void c(int i, boolean z, boolean z2) {
        if (this.k == i) {
            if (i != 2) {
                pm.r(this.o);
                this.o = null;
            }
        } else if (!z2 && i == 2) {
            if (this.o == null) {
                qv6 qv6Var = new qv6(this, i, z);
                this.o = qv6Var;
                pm.i3(qv6Var, 65L);
            }
        } else {
            qv6 qv6Var2 = this.o;
            if (qv6Var2 != null) {
                pm.r(qv6Var2);
            }
            un unVar = this.n;
            boolean z3 = false;
            if (unVar.c < 1.0f && z) {
                c(this.k, false, false);
            }
            if (i == 2) {
                this.g = 180.0f;
                this.e = -1L;
            } else if (this.k == 2) {
                if (i == 0) {
                    this.h = -45.0f;
                } else {
                    this.h = 0.0f;
                }
            }
            if (z) {
                byte b = this.k;
                this.j = b;
                this.k = i;
                if (b == 2 && i != 2) {
                    z3 = true;
                }
                this.l = z3;
                unVar.f(true, 0.0f);
            } else {
                this.k = i;
                this.j = i;
                this.l = false;
                unVar.f(true, 1.0f);
            }
            invalidateSelf();
        }
    }

    public final float d(float f) {
        return dd8.u(0.5f, f, this.p, this.q);
    }

    @Override
    public final void draw(Canvas canvas) {
        Canvas canvas2;
        float f;
        float f2;
        float f3;
        float f4;
        ?? r19;
        float f5;
        float d;
        ?? r23;
        float d2;
        float f6;
        float f7;
        float f8;
        float f9;
        boolean z;
        boolean z2;
        float d3;
        Rect bounds = getBounds();
        this.p = Math.min(bounds.width(), bounds.height());
        this.q = bounds.centerX();
        this.r = bounds.centerY();
        int i = this.a;
        if (i < 255) {
            float f10 = bounds.bottom;
            canvas2 = canvas;
            canvas2.saveLayerAlpha(bounds.left, bounds.top, bounds.right, f10, i, 31);
        } else {
            canvas2 = canvas;
        }
        if (this.l) {
            f = 0.0f;
        } else {
            f = 1.0f;
        }
        float f11 = this.n.f(false, f);
        byte b = this.k;
        byte b2 = this.j;
        if (b == 0) {
            if (b2 == 0) {
                f2 = 1.0f;
            } else {
                f2 = f11;
            }
        } else if (b2 == 0) {
            f2 = 1.0f - f11;
        } else {
            f2 = 0.0f;
        }
        if (b == 1) {
            if (b2 == 1) {
                f3 = 1.0f;
            } else {
                f3 = f11;
            }
        } else if (b2 == 1) {
            f3 = 1.0f - f11;
        } else {
            f3 = 0.0f;
        }
        if (b == 2) {
            if (b2 == 2) {
                f4 = 1.0f;
            } else {
                f4 = f11;
            }
        } else if (b2 == 2) {
            f4 = 1.0f - f11;
        } else {
            f4 = 0.0f;
        }
        int i2 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
        Paint paint = this.b;
        if (i2 > 0) {
            boolean z3 = true;
            float V1 = pm.V1(d(0.25f), d(0.444f), f2);
            float V12 = pm.V1(e(0.5f), e(0.444f), f2);
            float V13 = pm.V1(0.0f, this.p * 0.208f, f2);
            r19 = z3;
            if (V13 >= this.p * 0.075f) {
                canvas2.drawCircle(V1, V12, V13, paint);
                r19 = z3;
            }
        } else {
            r19 = 1;
        }
        if (i2 <= 0 && f3 <= 0.0f) {
            f5 = 45.0f;
            f7 = 0.0f;
            r23 = 0;
            f9 = 0.25f;
            f6 = f4;
            f8 = 0.5f;
        } else {
            canvas2.save();
            f5 = 45.0f;
            canvas2.rotate(f2 * 45.0f, this.q, this.r);
            float d4 = d(0.914f);
            float d5 = d(0.7638f);
            if (this.j == 2) {
                d = d(0.75f);
            } else {
                d = d(0.2409f);
            }
            float f12 = (d * f4) + (d5 * f3) + (d4 * f2);
            float e = e(0.5f);
            float d6 = d(0.658f);
            float d7 = d(0.2409f);
            r23 = 0;
            if (this.j == 2) {
                d2 = d(0.75f);
            } else {
                d2 = d(0.2409f);
            }
            float f13 = (d2 * f4) + (d7 * f3) + (d6 * f2);
            float e2 = e(0.5f);
            if (n3i.a(f12, e, f13, e2) <= this.p * 0.075f) {
                f6 = f4;
                f7 = 0.0f;
                f8 = 0.5f;
                f9 = 0.25f;
            } else {
                f6 = f4;
                f7 = 0.0f;
                f8 = 0.5f;
                f9 = 0.25f;
                canvas2.drawLine(f12, e, f13, e2, paint);
            }
            canvas2.restore();
        }
        if (f3 > f7) {
            if (this.j == 2) {
                d3 = pm.V1(d(0.75f), d(0.2409f), f3);
            } else {
                d3 = d(0.2409f);
            }
            canvas2.save();
            canvas2.rotate(f2 * f5, this.q, this.r);
            float d8 = (d(0.2452f) * f3) + d3;
            float V14 = pm.V1(e(f8), e(f9), f3);
            float e3 = e(f8);
            float d9 = (d(0.2452f) * f3) + d3;
            float V15 = pm.V1(e(f8), e(0.75f), f3);
            if (Math.max(n3i.a(d8, V14, d3, e3), n3i.a(d9, V15, d3, e3)) > this.p * 0.075f) {
                this.c.rewind();
                this.c.moveTo(d8, V14);
                this.c.lineTo(d3, e3);
                this.c.lineTo(d9, V15);
                canvas2.drawPath(this.c, paint);
            }
            canvas2.restore();
        }
        if (f6 > f7) {
            long j = this.e;
            if (j < 0 && f6 > 0.8f) {
                j = System.currentTimeMillis();
                this.e = j;
                this.m = this.l;
            }
            if (j > 0) {
                float[] fArr = this.i;
                mi2.a(((float) (System.currentTimeMillis() - this.e)) % 5400.0f, fArr);
                float f14 = fArr[r23];
                float f15 = fArr[r19];
                if (this.k != 2 && !this.l) {
                    float max = Math.max(f7, (((float) Math.floor((f14 - 180.0f) / 360.0f)) * 360.0f) + 180.0f);
                    f15 = Math.min(f15, this.h + max);
                    f14 = pm.V1(f15, Math.min(f14, max + this.h), f6);
                }
                float f16 = this.h;
                float f17 = this.g;
                float f18 = f17 + f14;
                float f19 = f17 + f15;
                float f20 = f18 % 360.0f;
                if (f20 < 0.0f) {
                    f20 += 360.0f;
                }
                float f21 = f19 % 360.0f;
                if (f21 < 0.0f) {
                    f21 += 360.0f;
                }
                if (f20 <= f21 ? !(f16 < f20 || f16 > f21) : !(f16 < f20 && f16 > f21)) {
                    z = r19;
                } else {
                    z = r23;
                }
                boolean z4 = this.l;
                if (z4 && !this.m) {
                    this.m = z4;
                    this.f = z;
                }
                boolean z5 = this.f;
                if (z5 && !z) {
                    z2 = r23;
                    this.f = z2;
                    z5 = z2;
                } else {
                    z2 = r23;
                }
                if (z4 && z && !z5) {
                    this.l = z2;
                }
                float d10 = d(f9);
                float e4 = e(f9);
                float d11 = d(0.75f);
                float e5 = e(0.75f);
                float f22 = f14;
                RectF rectF = this.d;
                rectF.set(d10, e4, d11, e5);
                canvas2.drawArc(rectF, this.g + f22, f15 - f22, false, paint);
                invalidateSelf();
            }
        }
        if (this.a < 255) {
            canvas.restore();
        }
        if (f11 < 1.0f) {
            invalidateSelf();
        }
    }

    public final float e(float f) {
        return dd8.u(0.5f, f, this.p, this.r);
    }

    @Override
    public final int getIntrinsicHeight() {
        return pm.M(24.0f);
    }

    @Override
    public final int getIntrinsicWidth() {
        return pm.M(24.0f);
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
        this.a = i;
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
        this.b.setColorFilter(colorFilter);
    }
}
