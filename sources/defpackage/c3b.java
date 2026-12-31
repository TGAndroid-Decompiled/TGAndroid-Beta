package defpackage;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
public final class c3b {
    public int a;
    public final RectF b = new RectF();
    public final un c;
    public final un d;
    public final un e;
    public LinearGradient f;
    public final Matrix g;
    public final Paint h;
    public final boolean i;
    public long j;
    public final ImageReceiver k;
    public final nd0 l;
    public final nd0 m;
    public ore n;
    public ore o;
    public boolean p;
    public final a61 q;
    public int r;
    public Drawable s;
    public Drawable t;
    public ore u;
    public int v;
    public final d3b w;

    public c3b(d3b d3bVar, boolean z, long j) {
        String str;
        this.w = d3bVar;
        t43 t43Var = t43.h;
        this.c = new un(d3bVar, 0L, 600L, t43Var);
        this.d = new un(d3bVar, 0L, 200L, t43Var);
        this.e = new un(d3bVar, 0L, 350L, t43Var);
        this.f = null;
        this.g = new Matrix();
        this.h = new Paint(1);
        ImageReceiver imageReceiver = new ImageReceiver(d3bVar);
        this.k = imageReceiver;
        nd0 nd0Var = new nd0((wue) null);
        this.l = nd0Var;
        nd0 nd0Var2 = new nd0((wue) null);
        this.m = nd0Var2;
        this.q = new a61(d3bVar);
        this.i = z;
        this.j = j;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        e3b e3bVar = d3bVar.w;
        if (i >= 0) {
            s8d b2 = gg7.w1(e3bVar.l1).b2(Long.valueOf(j));
            str = iif.l(b2);
            nd0Var.p(b2);
            imageReceiver.S(b2, nd0Var, null);
        } else {
            iqb O0 = gg7.w1(e3bVar.l1).O0(Long.valueOf(-j));
            if (O0 == null) {
                str = "";
            } else {
                str = O0.title;
            }
            nd0Var.o(O0);
            imageReceiver.S(O0, nd0Var, null);
        }
        imageReceiver.o0(pm.M(56.0f));
        imageReceiver.H();
        imageReceiver.E0 = true;
        nd0Var2.f(21);
        nd0Var2.g(ave.u0(ave.W7, e3bVar.k1));
        this.n = new ore(str, 12.0f, null);
    }

    public final void a(Canvas canvas) {
        float f;
        float f2;
        float f3;
        boolean z = false;
        float f4 = this.c.f(false, this.a);
        int i = this.a;
        d3b d3bVar = this.w;
        if (i >= 0 && i < d3bVar.d.size()) {
            z = true;
        }
        float e = this.d.e(z);
        canvas.save();
        float width = (d3bVar.getWidth() - pm.M(80.0f)) / Math.max(1.0f, d3bVar.n);
        float M = ((d3bVar.n - (f4 + 0.5f)) * width) + pm.M(40.0f);
        float M2 = pm.M(40.0f);
        float f5 = width / 2.0f;
        this.b.set(M - f5, M2 - pm.M(50.0f), f5 + M, pm.M(50.0f) + M2);
        float f6 = (0.3f * e) + 0.7f;
        canvas.scale(f6, f6, M, M2);
        float a = this.q.a(0.04f);
        canvas.scale(a, a, M, M2);
        if (e > 0.0f) {
            float e2 = this.e.e(this.p);
            if (e2 < 1.0f) {
                f3 = 255.0f;
                f = 40.0f;
                f2 = 2.0f;
                ImageReceiver imageReceiver = this.k;
                imageReceiver.g0(M - (pm.M(56.0f) / 2.0f), M2 - (pm.M(56.0f) / 2.0f), pm.M(56.0f), pm.M(56.0f));
                imageReceiver.setAlpha(e);
                imageReceiver.g(canvas);
                imageReceiver.setAlpha(1.0f);
            } else {
                f = 40.0f;
                f2 = 2.0f;
                f3 = 255.0f;
            }
            if (e2 > 0.0f) {
                int i2 = (int) M;
                int M3 = i2 - (pm.M(56.0f) / 2);
                int i3 = (int) M2;
                int M4 = i3 - (pm.M(56.0f) / 2);
                int M5 = (pm.M(56.0f) / 2) + i2;
                int M6 = (pm.M(56.0f) / 2) + i3;
                nd0 nd0Var = this.m;
                nd0Var.setBounds(M3, M4, M5, M6);
                nd0Var.y = (int) (e * f3 * e2);
                nd0Var.draw(canvas);
                nd0Var.y = 255;
            }
        } else {
            f = 40.0f;
            f2 = 2.0f;
            f3 = 255.0f;
        }
        RectF rectF = pm.P;
        rectF.set((M - (this.o.c / f2)) - pm.M(5.66f), (pm.M(23.0f) + M2) - (pm.M(16.0f) / f2), (this.o.c / f2) + M + pm.M(5.66f), (pm.M(16.0f) / f2) + pm.M(23.0f) + M2);
        canvas.drawRoundRect(rectF, rectF.height() / f2, rectF.height() / f2, d3bVar.f);
        int i4 = (int) (e * f3);
        Paint paint = this.h;
        paint.setAlpha(i4);
        if (this.f != null) {
            Matrix matrix = this.g;
            matrix.reset();
            matrix.postTranslate(0.0f, rectF.top);
            this.f.setLocalMatrix(matrix);
        }
        canvas.drawRoundRect(rectF, rectF.height() / f2, rectF.height() / f2, paint);
        ore oreVar = this.o;
        oreVar.c(M - (oreVar.c / f2), pm.M(23.0f) + M2, e, -1, canvas);
        ore oreVar2 = this.n;
        oreVar2.p = width - pm.M(4.0f);
        oreVar2.c(M - (this.n.j() / f2), pm.M(42.0f) + M2, e, ave.u0(ave.A6, d3bVar.w.k1), canvas);
        if (this.v > 0) {
            int i5 = (int) M;
            int i6 = (int) M2;
            this.t.setBounds(i5 - pm.M(12.0f), i6 - pm.M(f), pm.M(12.0f) + i5, i6 - pm.M(16.0f));
            this.s.setBounds(i5 - pm.M(12.0f), i6 - pm.M(f), pm.M(12.0f) + i5, i6 - pm.M(16.0f));
            this.t.setAlpha(i4);
            this.s.setAlpha(i4);
            this.t.draw(canvas);
            this.s.draw(canvas);
            ore oreVar3 = this.u;
            oreVar3.c(M - (oreVar3.c / f2), M2 - pm.M(27.0f), e, -1, canvas);
        }
        canvas.restore();
    }

    public final void b(long j) {
        long j2;
        boolean z;
        String str;
        String str2;
        d3b d3bVar = this.w;
        e3b e3bVar = d3bVar.w;
        if (this.i) {
            if (this.p) {
                j2 = 2666000;
            } else if (this.j == zhf.h(e3bVar.l1).e()) {
                j2 = 0;
            } else {
                j2 = this.j;
            }
            if (j2 != j) {
                int i = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                this.p = z;
                if (j == 0 || i == 0) {
                    j = zhf.h(e3bVar.l1).e();
                }
                this.j = j;
                if (this.p) {
                    str2 = rf6.M0(2131744466, null);
                } else {
                    int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    ImageReceiver imageReceiver = this.k;
                    nd0 nd0Var = this.l;
                    if (i2 >= 0) {
                        s8d b2 = gg7.w1(e3bVar.l1).b2(Long.valueOf(this.j));
                        str = iif.l(b2);
                        nd0Var.p(b2);
                        imageReceiver.S(b2, nd0Var, null);
                    } else {
                        iqb O0 = gg7.w1(e3bVar.l1).O0(Long.valueOf(-this.j));
                        if (O0 == null) {
                            str = "";
                        } else {
                            str = O0.title;
                        }
                        nd0Var.o(O0);
                        imageReceiver.S(O0, nd0Var, null);
                    }
                    str2 = str;
                }
                this.n = new ore(str2, 12.0f, null);
                d3bVar.invalidate();
            }
        }
    }
}
