package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import java.util.Locale;
public final class d3a extends Drawable {
    public final boolean a;
    public final Runnable b;
    public final Paint c = new Paint(1);
    public final Paint d;
    public a79 e;
    private final Path f;
    public final ore g;
    private final Path h;
    private final Path i;
    public boolean j;
    public int k;
    public final un l;
    public final un m;
    public final un n;
    public final un o;
    public final am4 p;
    public boolean q;
    public final RectF r;
    public final RectF s;
    public float t;
    public long u;
    public float v;
    public boolean w;
    public final jj9 x;

    public d3a(Runnable runnable, boolean z) {
        boolean z2 = true;
        Paint paint = new Paint(1);
        this.d = paint;
        Path path = new Path();
        this.f = path;
        this.g = new ore(rf6.M0(2131745204, null), 14.0f, null);
        Path path2 = new Path();
        this.h = path2;
        Path path3 = new Path();
        this.i = path3;
        this.k = 1;
        this.r = new RectF();
        this.s = new RectF();
        this.x = new jj9(this, (byte) 29);
        this.b = runnable;
        this.a = z;
        t43 t43Var = t43.h;
        un unVar = new un(runnable, 360L, t43Var, 0);
        this.l = unVar;
        unVar.f(true, 0.0f);
        this.m = new un(runnable, 320L, t43Var, 0);
        this.n = new un(runnable, 200L, t43Var, 0);
        un unVar2 = new un(runnable, 360L, t43Var, 0);
        this.o = unVar2;
        unVar2.f(true, 0.0f);
        am4 am4Var = new am4(runnable);
        this.p = am4Var;
        am4Var.B = 0.3f;
        am4Var.m(0.4f, 650L, 1.6f, t43Var);
        am4Var.x(pm.r1("fonts/num.otf"));
        am4Var.w(pm.M(16.0f));
        c(false, 2.0f);
        am4Var.u(-1);
        am4Var.b = 17;
        paint.setPathEffect(new CornerPathEffect(pm.M(1.66f)));
        path2.moveTo(pm.M(8.66f), -pm.M(6.33f));
        path2.lineTo(0.0f, 0.0f);
        path2.lineTo(pm.M(8.66f), pm.M(6.33f));
        path2.close();
        path3.moveTo(0.0f, -pm.M(6.33f));
        path3.lineTo(pm.M(8.66f), 0.0f);
        path3.lineTo(0.0f, pm.M(6.33f));
        path3.close();
        this.q = (z || gg7.g1().getBoolean("seekSpeedHintShowed", false)) ? false : z2;
        path.moveTo(-pm.M(6.5f), 0.0f);
        path.lineTo(0.0f, -pm.M(6.33f));
        path.lineTo(pm.M(6.5f), 0.0f);
        path.close();
    }

    public final boolean a() {
        if (!this.j && this.l.c <= 0.0f) {
            return false;
        }
        return true;
    }

    public final void b(boolean z) {
        this.j = z;
        this.b.run();
        a79 a79Var = this.e;
        if (a79Var != null && this.q) {
            if (z) {
                a79Var.D(false);
            } else {
                a79Var.stop();
            }
        }
    }

    public final void c(boolean z, float f) {
        int i;
        if (Math.floor(this.v * 10.0f) != Math.floor(10.0f * f)) {
            am4 am4Var = this.p;
            am4Var.a();
            am4Var.t(String.format(Locale.US, "%.1fx", Float.valueOf(Math.abs(f))), z, true);
            this.v = f;
        }
        if (f > 0.0f) {
            i = 1;
        } else {
            i = -1;
        }
        this.k = i;
        if (!z) {
            this.m.f(true, i);
        }
        this.b.run();
        if (this.q && Math.abs(f) > 3.0f && !this.w) {
            this.w = true;
            pm.i3(this.x, 2500L);
            gg7.g1().edit().putBoolean("seekSpeedHintShowed", true).apply();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        boolean z;
        Rect bounds = getBounds();
        float c = this.p.c() + pm.M(46.0f);
        float e = this.l.e(this.j);
        float f = this.m.f(false, this.k);
        if (e > 0.0f) {
            float f2 = this.n.f(false, Math.abs(this.v));
            long currentTimeMillis = System.currentTimeMillis();
            float min = Math.min(0.016f, ((float) (currentTimeMillis - this.u)) / 1000.0f);
            this.u = currentTimeMillis;
            this.t = (Math.min(f2, 4.0f) * 1.5f * min) + this.t;
            this.b.run();
            float f3 = c / 2.0f;
            this.r.set(bounds.centerX() - f3, pm.M(9.0f) + bounds.top, bounds.centerX() + f3, pm.M(37.0f) + bounds.top);
            canvas.save();
            float f4 = e * 0.4f;
            float f5 = 0.6f + f4;
            if (bounds.width() < pm.q.x * 0.7f) {
                f5 *= 0.75f;
                if (this.a) {
                    canvas.translate(-pm.M(45.0f), 0.0f);
                }
            }
            canvas.scale(f5, f5, this.r.centerX(), this.r.top);
            canvas.translate(0.0f, (1.0f - e) * (-pm.M(15.0f)));
            canvas.clipRect(this.r);
            this.c.setColor(ave.q1(f4, -16777216));
            RectF rectF = this.r;
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, this.r.height() / 2.0f, this.c);
            this.p.p(this.r);
            canvas.save();
            float f6 = -f;
            canvas.translate(((this.r.centerX() - f3) + pm.M(9.0f)) - ((1.0f - Math.max(0.0f, f6)) * pm.M(30.0f)), this.r.centerY());
            this.d.setColor(ave.q1(((((((float) Math.sin(this.t * 3.141592653589793d)) / 2.0f) + 1.0f) * 0.75f) + 0.2f) * Math.max(0.0f, f6) * e, -1));
            canvas.drawPath(this.h, this.d);
            canvas.translate(pm.M(10.66f), 0.0f);
            this.d.setColor(ave.q1(((((((float) Math.sin((this.t + 0.17f) * 3.141592653589793d)) / 2.0f) + 1.0f) * 0.75f) + 0.2f) * Math.max(0.0f, f6) * e, -1));
            canvas.drawPath(this.h, this.d);
            canvas.restore();
            canvas.save();
            canvas.translate(((-pm.M(28.0f)) / 2.0f) * f, 0.0f);
            am4 am4Var = this.p;
            am4Var.C = (int) (e * 255.0f);
            am4Var.draw(canvas);
            canvas.restore();
            canvas.save();
            canvas.translate(((1.0f - Math.max(0.0f, f)) * pm.M(30.0f)) + ((this.r.centerX() + f3) - pm.M(30.0f)), this.r.centerY());
            this.d.setColor(ave.q1(((((((float) Math.sin(this.t * 3.141592653589793d)) / 2.0f) + 1.0f) * 0.75f) + 0.2f) * Math.max(0.0f, f) * e, -1));
            canvas.drawPath(this.i, this.d);
            canvas.translate(pm.M(10.66f), 0.0f);
            this.d.setColor(ave.q1(((((((float) Math.sin((this.t - 0.17f) * 3.141592653589793d)) / 2.0f) + 1.0f) * 0.75f) + 0.2f) * Math.max(0.0f, f) * e, -1));
            canvas.drawPath(this.i, this.d);
            canvas.restore();
            canvas.restore();
            un unVar = this.o;
            if (this.q && this.j) {
                z = true;
            } else {
                z = false;
            }
            float e2 = unVar.e(z);
            if (e2 > 0.0f) {
                if (this.e == null) {
                    a79 a79Var = new a79(2131624203, pm.M(24.0f), pm.M(24.0f), true, null);
                    this.e = a79Var;
                    a79Var.F(true);
                    this.e.setCallback(new yo(this, (byte) 10));
                    this.e.G(1);
                    this.e.start();
                }
                float M = this.g.c + pm.M(54.0f);
                RectF rectF2 = this.s;
                float f7 = M / 2.0f;
                float centerX = bounds.centerX() - f7;
                RectF rectF3 = this.r;
                float height = (rectF3.height() * e) + rectF3.top + pm.M(11.0f);
                float centerX2 = bounds.centerX() + f7;
                RectF rectF4 = this.r;
                rectF2.set(centerX, height, centerX2, (rectF4.height() * e) + rectF4.top + pm.M(11.0f) + pm.M(32.0f));
                canvas.save();
                float f8 = (0.25f * e2) + 0.75f;
                canvas.scale(f8, f8, this.s.centerX(), this.s.top);
                this.c.setColor(ave.q1(e2 * 0.4f, -16777216));
                canvas.save();
                canvas.translate(this.s.centerX(), this.s.top);
                canvas.drawPath(this.f, this.c);
                canvas.restore();
                canvas.drawRoundRect(this.s, pm.M(8.0f), pm.M(8.0f), this.c);
                this.e.setBounds(pm.M(11.0f) + ((int) this.s.left), ((int) this.s.centerY()) - (pm.M(24.0f) / 2), pm.M(35.0f) + ((int) this.s.left), (pm.M(24.0f) / 2) + ((int) this.s.centerY()));
                this.e.setAlpha((int) (255.0f * e2));
                if (!this.e.m0) {
                    this.e.D(true);
                }
                this.e.draw(canvas);
                this.g.c(this.s.left + pm.M(39.0f), this.s.centerY(), e2, -1, canvas);
                canvas.restore();
            }
        }
    }

    @Override
    public final int getOpacity() {
        return -2;
    }

    @Override
    public final void setAlpha(int i) {
    }

    @Override
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
