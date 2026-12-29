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
public final class e9a extends Drawable {
    public final boolean a;
    public final Runnable b;
    public final Paint c = new Paint(1);
    public final Paint d;
    public ic9 e;
    private final Path f;
    public final mie g;
    private final Path h;
    private final Path i;
    public boolean j;
    public int k;
    public final sn l;
    public final sn m;
    public final sn n;
    public final sn o;
    public final no4 p;
    public boolean q;
    public final RectF r;
    public final RectF s;
    public float t;
    public long u;
    public float v;
    public boolean w;
    public final l8a x;

    public e9a(Runnable runnable, boolean z) {
        boolean z2 = true;
        Paint paint = new Paint(1);
        this.d = paint;
        Path path = new Path();
        this.f = path;
        this.g = new mie(fj6.M0(2131745204, null), 14.0f, null);
        Path path2 = new Path();
        this.h = path2;
        Path path3 = new Path();
        this.i = path3;
        this.k = 1;
        this.r = new RectF();
        this.s = new RectF();
        this.x = new l8a(this, (byte) 2);
        this.b = runnable;
        this.a = z;
        i63 i63Var = i63.h;
        sn snVar = new sn(runnable, 360L, i63Var, 0);
        this.l = snVar;
        snVar.f(true, 0.0f);
        this.m = new sn(runnable, 320L, i63Var, 0);
        this.n = new sn(runnable, 200L, i63Var, 0);
        sn snVar2 = new sn(runnable, 360L, i63Var, 0);
        this.o = snVar2;
        snVar2.f(true, 0.0f);
        no4 no4Var = new no4(runnable);
        this.p = no4Var;
        no4Var.B = 0.3f;
        no4Var.m(0.4f, 650L, 1.6f, i63Var);
        no4Var.x(nm.r1("fonts/num.otf"));
        no4Var.w(nm.M(16.0f));
        c(false, 2.0f);
        no4Var.u(-1);
        no4Var.b = 17;
        paint.setPathEffect(new CornerPathEffect(nm.M(1.66f)));
        path2.moveTo(nm.M(8.66f), -nm.M(6.33f));
        path2.lineTo(0.0f, 0.0f);
        path2.lineTo(nm.M(8.66f), nm.M(6.33f));
        path2.close();
        path3.moveTo(0.0f, -nm.M(6.33f));
        path3.lineTo(nm.M(8.66f), 0.0f);
        path3.lineTo(0.0f, nm.M(6.33f));
        path3.close();
        this.q = (z || mk7.g1().getBoolean("seekSpeedHintShowed", false)) ? false : z2;
        path.moveTo(-nm.M(6.5f), 0.0f);
        path.lineTo(0.0f, -nm.M(6.33f));
        path.lineTo(nm.M(6.5f), 0.0f);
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
        ic9 ic9Var = this.e;
        if (ic9Var != null && this.q) {
            if (z) {
                ic9Var.D(false);
            } else {
                ic9Var.stop();
            }
        }
    }

    public final void c(boolean z, float f) {
        int i;
        if (Math.floor(this.v * 10.0f) != Math.floor(10.0f * f)) {
            no4 no4Var = this.p;
            no4Var.a();
            no4Var.t(String.format(Locale.US, "%.1fx", Float.valueOf(Math.abs(f))), z, true);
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
            nm.i3(this.x, 2500L);
            mk7.g1().edit().putBoolean("seekSpeedHintShowed", true).apply();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        boolean z;
        Rect bounds = getBounds();
        float c = this.p.c() + nm.M(46.0f);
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
            this.r.set(bounds.centerX() - f3, nm.M(9.0f) + bounds.top, bounds.centerX() + f3, nm.M(37.0f) + bounds.top);
            canvas.save();
            float f4 = e * 0.4f;
            float f5 = 0.6f + f4;
            if (bounds.width() < nm.q.x * 0.7f) {
                f5 *= 0.75f;
                if (this.a) {
                    canvas.translate(-nm.M(45.0f), 0.0f);
                }
            }
            canvas.scale(f5, f5, this.r.centerX(), this.r.top);
            canvas.translate(0.0f, (1.0f - e) * (-nm.M(15.0f)));
            canvas.clipRect(this.r);
            this.c.setColor(yle.q1(f4, -16777216));
            RectF rectF = this.r;
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, this.r.height() / 2.0f, this.c);
            this.p.p(this.r);
            canvas.save();
            float f6 = -f;
            canvas.translate(((this.r.centerX() - f3) + nm.M(9.0f)) - ((1.0f - Math.max(0.0f, f6)) * nm.M(30.0f)), this.r.centerY());
            this.d.setColor(yle.q1(((((((float) Math.sin(this.t * 3.141592653589793d)) / 2.0f) + 1.0f) * 0.75f) + 0.2f) * Math.max(0.0f, f6) * e, -1));
            canvas.drawPath(this.h, this.d);
            canvas.translate(nm.M(10.66f), 0.0f);
            this.d.setColor(yle.q1(((((((float) Math.sin((this.t + 0.17f) * 3.141592653589793d)) / 2.0f) + 1.0f) * 0.75f) + 0.2f) * Math.max(0.0f, f6) * e, -1));
            canvas.drawPath(this.h, this.d);
            canvas.restore();
            canvas.save();
            canvas.translate(((-nm.M(28.0f)) / 2.0f) * f, 0.0f);
            no4 no4Var = this.p;
            no4Var.C = (int) (e * 255.0f);
            no4Var.draw(canvas);
            canvas.restore();
            canvas.save();
            canvas.translate(((1.0f - Math.max(0.0f, f)) * nm.M(30.0f)) + ((this.r.centerX() + f3) - nm.M(30.0f)), this.r.centerY());
            this.d.setColor(yle.q1(((((((float) Math.sin(this.t * 3.141592653589793d)) / 2.0f) + 1.0f) * 0.75f) + 0.2f) * Math.max(0.0f, f) * e, -1));
            canvas.drawPath(this.i, this.d);
            canvas.translate(nm.M(10.66f), 0.0f);
            this.d.setColor(yle.q1(((((((float) Math.sin((this.t - 0.17f) * 3.141592653589793d)) / 2.0f) + 1.0f) * 0.75f) + 0.2f) * Math.max(0.0f, f) * e, -1));
            canvas.drawPath(this.i, this.d);
            canvas.restore();
            canvas.restore();
            sn snVar = this.o;
            if (this.q && this.j) {
                z = true;
            } else {
                z = false;
            }
            float e2 = snVar.e(z);
            if (e2 > 0.0f) {
                if (this.e == null) {
                    ic9 ic9Var = new ic9(2131624203, nm.M(24.0f), nm.M(24.0f), true, null);
                    this.e = ic9Var;
                    ic9Var.F(true);
                    this.e.setCallback(new wo(this, (byte) 10));
                    this.e.G(1);
                    this.e.start();
                }
                float M = this.g.c + nm.M(54.0f);
                RectF rectF2 = this.s;
                float f7 = M / 2.0f;
                float centerX = bounds.centerX() - f7;
                RectF rectF3 = this.r;
                float height = (rectF3.height() * e) + rectF3.top + nm.M(11.0f);
                float centerX2 = bounds.centerX() + f7;
                RectF rectF4 = this.r;
                rectF2.set(centerX, height, centerX2, (rectF4.height() * e) + rectF4.top + nm.M(11.0f) + nm.M(32.0f));
                canvas.save();
                float f8 = (0.25f * e2) + 0.75f;
                canvas.scale(f8, f8, this.s.centerX(), this.s.top);
                this.c.setColor(yle.q1(e2 * 0.4f, -16777216));
                canvas.save();
                canvas.translate(this.s.centerX(), this.s.top);
                canvas.drawPath(this.f, this.c);
                canvas.restore();
                canvas.drawRoundRect(this.s, nm.M(8.0f), nm.M(8.0f), this.c);
                this.e.setBounds(nm.M(11.0f) + ((int) this.s.left), ((int) this.s.centerY()) - (nm.M(24.0f) / 2), nm.M(35.0f) + ((int) this.s.left), (nm.M(24.0f) / 2) + ((int) this.s.centerY()));
                this.e.setAlpha((int) (255.0f * e2));
                if (!this.e.m0) {
                    this.e.D(true);
                }
                this.e.draw(canvas);
                this.g.c(this.s.left + nm.M(39.0f), this.s.centerY(), e2, -1, canvas);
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
