package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
public final class d5f {
    public final int a;
    public final View b;
    public final wue c;
    public final qca d;
    public final boolean e;
    public ore f;
    public final ImageReceiver h;
    public en i;
    public wq4 j;
    public int l;
    public int m;
    public boolean n;
    public boolean o;
    public final Paint p;
    private final Path q;
    public final RectF r;
    public final a61 s;
    public Runnable t;
    public long u;
    public final nd0 g = new nd0((wue) null);
    private final Path k = new Path();

    public d5f(int i, View view, wue wueVar, qca qcaVar, boolean z) {
        Paint paint = new Paint(1);
        this.p = paint;
        Path path = new Path();
        this.q = path;
        this.r = new RectF();
        this.a = i;
        this.b = view;
        this.c = wueVar;
        this.d = qcaVar;
        this.e = z;
        this.s = new a61(view);
        this.h = new ImageReceiver(view);
        path.rewind();
        path.moveTo(-pm.M(1.75f), -pm.M(4.0f));
        path.lineTo(pm.M(1.75f), 0.0f);
        path.lineTo(-pm.M(1.75f), pm.M(4.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    public final void a() {
        this.h.H();
        en enVar = this.i;
        if (enVar != null) {
            enVar.b(this.b);
        }
    }

    public final void b() {
        this.h.J();
        en enVar = this.i;
        if (enVar != null) {
            enVar.o(this.b);
        }
    }

    public final void c(Canvas canvas, int i, float f, float f2, float f3, float f4, boolean z) {
        float f5;
        float f6;
        int i2;
        ore oreVar = this.f;
        if (oreVar != null) {
            oreVar.p = i - pm.M(144.66f);
            float j = this.f.j() + pm.M(48.66f);
            float f7 = i;
            float f8 = (f7 - j) / 2.0f;
            int i3 = this.m;
            int i4 = (int) j;
            boolean z2 = this.e;
            if (i3 == i4 && this.l == i && this.o == z && this.n == z2) {
                f6 = j;
                f5 = 2.0f;
            } else {
                this.k.rewind();
                RectF rectF = pm.P;
                rectF.set(f8, pm.M(4.5f), f8 + j, pm.M(28.5f));
                if (z) {
                    f5 = 2.0f;
                    this.k.addRoundRect(rectF, pm.M(12.0f), pm.M(12.0f), Path.Direction.CW);
                } else {
                    f5 = 2.0f;
                }
                if (z2) {
                    float f9 = f7 / f5;
                    float f10 = 1.833f;
                    float M = f9 - pm.M(1.833f);
                    while (M > 0.0f) {
                        RectF rectF2 = pm.P;
                        rectF2.set(M - pm.M(3.66f), pm.M(15.5f), M, pm.M(17.5f));
                        this.k.addRoundRect(rectF2, pm.M(1.0f), pm.M(1.0f), Path.Direction.CW);
                        M -= pm.M(8.33f);
                        f10 = f10;
                        f7 = f7;
                        j = j;
                    }
                    float f11 = f7;
                    f6 = j;
                    int M2 = pm.M(f10);
                    while (true) {
                        f9 += M2;
                        if (f9 >= f11) {
                            break;
                        }
                        RectF rectF3 = pm.P;
                        rectF3.set(f9, pm.M(15.5f), pm.M(3.66f) + f9, pm.M(17.5f));
                        this.k.addRoundRect(rectF3, pm.M(1.0f), pm.M(1.0f), Path.Direction.CW);
                        M2 = pm.M(8.33f);
                    }
                } else {
                    f6 = j;
                }
                this.m = i4;
                this.l = i;
                this.n = z2;
                this.o = z;
            }
            canvas.save();
            float f12 = f / f5;
            canvas.translate(f12, f2);
            canvas.drawPath(this.k, this.d.b(f4 * f3, 1));
            canvas.restore();
            float f13 = f12 + f8;
            float f14 = f13 + f6;
            this.r.set(f13 - pm.M(4.0f), f2 - pm.M(4.0f), pm.M(4.0f) + f14, pm.M(32.0f) + f2);
            if (z) {
                en enVar = this.i;
                wue wueVar = this.c;
                if (enVar != null) {
                    enVar.setBounds((int) (pm.M(2.66f) + f13), (int) (pm.M(6.5f) + f2), (int) (pm.M(22.66f) + f13), (int) (pm.M(26.5f) + f2));
                    this.i.setAlpha((int) (255.0f * f4));
                    this.i.draw(canvas);
                } else {
                    wq4 wq4Var = this.j;
                    if (wq4Var != null) {
                        wq4Var.a(ave.u0(ave.p8, wueVar));
                    }
                    ImageReceiver imageReceiver = this.h;
                    imageReceiver.g0(pm.M(2.66f) + f13, pm.M(6.5f) + f2, pm.M(20.0f), pm.M(20.0f));
                    imageReceiver.setAlpha(f4);
                    imageReceiver.g(canvas);
                }
                if (ave.h1(wueVar)) {
                    i2 = ave.ta;
                } else {
                    i2 = ave.Tc;
                }
                int u0 = ave.u0(i2, wueVar);
                this.f.c(f13 + pm.M(27.66f), pm.M(16.5f) + f2, f4, u0, canvas);
                canvas.save();
                canvas.translate(f14 - pm.M(11.25f), pm.M(16.5f) + f2);
                int q1 = ave.q1(0.75f * f4, u0);
                Paint paint = this.p;
                paint.setColor(q1);
                paint.setStrokeWidth(pm.M(1.66f));
                canvas.drawPath(this.q, paint);
                canvas.restore();
            }
        }
    }

    public final boolean d(android.view.MotionEvent r6, boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d5f.d(android.view.MotionEvent, boolean):boolean");
    }

    public final boolean e(z77 z77Var) {
        en enVar = this.i;
        View view = this.b;
        ore oreVar = null;
        if (enVar != null) {
            enVar.o(view);
            this.i = null;
        }
        this.m = 0;
        this.u = 0L;
        this.j = null;
        if (z77Var == null) {
            this.f = null;
            this.u = 0L;
        } else {
            int i = this.a;
            boolean p0 = gd2.p0(gg7.w1(i).O0(Long.valueOf(-z77.E0(z77Var.k))));
            ImageReceiver imageReceiver = this.h;
            if (p0) {
                imageReceiver.o0(pm.M(10.0f));
                long z1 = z77.z1(z77Var.k);
                TLObject f2 = gg7.w1(i).f2(z1);
                this.u = z1;
                if (f2 == null) {
                    this.f = null;
                    return false;
                }
                nd0 nd0Var = this.g;
                nd0Var.n(f2);
                imageReceiver.S(f2, nd0Var, null);
                oreVar = new ore(nth.l(f2), 14.0f, pm.o());
                this.f = oreVar;
            } else {
                imageReceiver.o0(0);
                long g2 = z77Var.g2();
                this.u = g2;
                fyb g = gg7.w1(i).m4.g(-z77.E0(z77Var.k), g2);
                if (g == null) {
                    this.f = null;
                    return false;
                }
                if (g2 == 1) {
                    wq4 c = xq4.c(view.getContext(), 0.75f, ave.u0(ave.p8, this.c), false);
                    this.j = c;
                    imageReceiver.e0(c);
                } else if (g.icon_emoji_id != 0) {
                    this.i = new en(0, i, g.icon_emoji_id);
                    imageReceiver.J();
                    this.i.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                } else {
                    imageReceiver.e0(xq4.e(g));
                }
                oreVar = new ore(g.title, 14.0f, pm.o());
                this.f = oreVar;
            }
        }
        if (oreVar == null) {
            return false;
        }
        return true;
    }
}
