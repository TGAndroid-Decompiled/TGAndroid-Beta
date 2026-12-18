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
public final class vfa extends Drawable {
    public final boolean a;
    public final Runnable b;
    public final Paint c = new Paint(1);
    public final Paint d;
    public bi9 e;
    private final Path f;
    public final y2c g;
    private final Path h;
    private final Path i;
    public boolean j;
    public int k;
    public final hn l;
    public final hn m;
    public final hn n;
    public final hn o;
    public final kr4 p;
    public boolean q;
    public final RectF r;
    public final RectF s;
    public float t;
    public long u;
    public float v;
    public boolean w;
    public final w0a x;

    public vfa(Runnable runnable, boolean z) {
        boolean z2 = true;
        Paint paint = new Paint(1);
        this.d = paint;
        Path path = new Path();
        this.f = path;
        this.g = new y2c(on6.M0(2131745279, null), 14.0f, null);
        Path path2 = new Path();
        this.h = path2;
        Path path3 = new Path();
        this.i = path3;
        this.k = 1;
        this.r = new RectF();
        this.s = new RectF();
        this.x = new w0a(this, (byte) 23);
        this.b = runnable;
        this.a = z;
        i83 i83Var = i83.h;
        hn hnVar = new hn(runnable, 360L, i83Var, 0);
        this.l = hnVar;
        hnVar.e(true, 0.0f);
        this.m = new hn(runnable, 320L, i83Var, 0);
        this.n = new hn(runnable, 200L, i83Var, 0);
        hn hnVar2 = new hn(runnable, 360L, i83Var, 0);
        this.o = hnVar2;
        hnVar2.e(true, 0.0f);
        kr4 kr4Var = new kr4(runnable);
        this.p = kr4Var;
        kr4Var.B = 0.3f;
        kr4Var.m(0.4f, 650L, 1.6f, i83Var);
        kr4Var.x(cm.q1("fonts/num.otf"));
        kr4Var.w(cm.M(16.0f));
        c(false, 2.0f);
        kr4Var.u(-1);
        kr4Var.b = 17;
        paint.setPathEffect(new CornerPathEffect(cm.M(1.66f)));
        path2.moveTo(cm.M(8.66f), -cm.M(6.33f));
        path2.lineTo(0.0f, 0.0f);
        path2.lineTo(cm.M(8.66f), cm.M(6.33f));
        path2.close();
        path3.moveTo(0.0f, -cm.M(6.33f));
        path3.lineTo(cm.M(8.66f), 0.0f);
        path3.lineTo(0.0f, cm.M(6.33f));
        path3.close();
        this.q = (z || ep7.e1().getBoolean("seekSpeedHintShowed", false)) ? false : z2;
        path.moveTo(-cm.M(6.5f), 0.0f);
        path.lineTo(0.0f, -cm.M(6.33f));
        path.lineTo(cm.M(6.5f), 0.0f);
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
        bi9 bi9Var = this.e;
        if (bi9Var != null && this.q) {
            if (z) {
                bi9Var.D(false);
            } else {
                bi9Var.stop();
            }
        }
    }

    public final void c(boolean z, float f) {
        int i;
        if (Math.floor(this.v * 10.0f) != Math.floor(10.0f * f)) {
            kr4 kr4Var = this.p;
            kr4Var.a();
            kr4Var.t(String.format(Locale.US, "%.1fx", Float.valueOf(Math.abs(f))), z, true);
            this.v = f;
        }
        if (f > 0.0f) {
            i = 1;
        } else {
            i = -1;
        }
        this.k = i;
        if (!z) {
            this.m.e(true, i);
        }
        this.b.run();
        if (this.q && Math.abs(f) > 3.0f && !this.w) {
            this.w = true;
            cm.g3(this.x, 2500L);
            ep7.e1().edit().putBoolean("seekSpeedHintShowed", true).apply();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        boolean z;
        Rect bounds = getBounds();
        float c = this.p.c() + cm.M(46.0f);
        float d = this.l.d(this.j);
        float e = this.m.e(false, this.k);
        if (d > 0.0f) {
            float e2 = this.n.e(false, Math.abs(this.v));
            long currentTimeMillis = System.currentTimeMillis();
            float min = Math.min(0.016f, ((float) (currentTimeMillis - this.u)) / 1000.0f);
            this.u = currentTimeMillis;
            this.t = (Math.min(e2, 4.0f) * 1.5f * min) + this.t;
            this.b.run();
            float f = c / 2.0f;
            this.r.set(bounds.centerX() - f, cm.M(9.0f) + bounds.top, bounds.centerX() + f, cm.M(37.0f) + bounds.top);
            canvas.save();
            float f2 = d * 0.4f;
            float f3 = 0.6f + f2;
            if (bounds.width() < cm.q.x * 0.7f) {
                f3 *= 0.75f;
                if (this.a) {
                    canvas.translate(-cm.M(45.0f), 0.0f);
                }
            }
            canvas.scale(f3, f3, this.r.centerX(), this.r.top);
            canvas.translate(0.0f, (1.0f - d) * (-cm.M(15.0f)));
            canvas.clipRect(this.r);
            this.c.setColor(j6c.p1(f2, -16777216));
            RectF rectF = this.r;
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, this.r.height() / 2.0f, this.c);
            this.p.p(this.r);
            canvas.save();
            float f4 = -e;
            canvas.translate(((this.r.centerX() - f) + cm.M(9.0f)) - ((1.0f - Math.max(0.0f, f4)) * cm.M(30.0f)), this.r.centerY());
            this.d.setColor(j6c.p1(((((((float) Math.sin(this.t * 3.141592653589793d)) / 2.0f) + 1.0f) * 0.75f) + 0.2f) * Math.max(0.0f, f4) * d, -1));
            canvas.drawPath(this.h, this.d);
            canvas.translate(cm.M(10.66f), 0.0f);
            this.d.setColor(j6c.p1(((((((float) Math.sin((this.t + 0.17f) * 3.141592653589793d)) / 2.0f) + 1.0f) * 0.75f) + 0.2f) * Math.max(0.0f, f4) * d, -1));
            canvas.drawPath(this.h, this.d);
            canvas.restore();
            canvas.save();
            canvas.translate(((-cm.M(28.0f)) / 2.0f) * e, 0.0f);
            kr4 kr4Var = this.p;
            kr4Var.C = (int) (d * 255.0f);
            kr4Var.draw(canvas);
            canvas.restore();
            canvas.save();
            canvas.translate(((1.0f - Math.max(0.0f, e)) * cm.M(30.0f)) + ((this.r.centerX() + f) - cm.M(30.0f)), this.r.centerY());
            this.d.setColor(j6c.p1(((((((float) Math.sin(this.t * 3.141592653589793d)) / 2.0f) + 1.0f) * 0.75f) + 0.2f) * Math.max(0.0f, e) * d, -1));
            canvas.drawPath(this.i, this.d);
            canvas.translate(cm.M(10.66f), 0.0f);
            this.d.setColor(j6c.p1(((((((float) Math.sin((this.t - 0.17f) * 3.141592653589793d)) / 2.0f) + 1.0f) * 0.75f) + 0.2f) * Math.max(0.0f, e) * d, -1));
            canvas.drawPath(this.i, this.d);
            canvas.restore();
            canvas.restore();
            hn hnVar = this.o;
            if (this.q && this.j) {
                z = true;
            } else {
                z = false;
            }
            float d2 = hnVar.d(z);
            if (d2 > 0.0f) {
                if (this.e == null) {
                    bi9 bi9Var = new bi9(2131624202, cm.M(24.0f), cm.M(24.0f), true, null);
                    this.e = bi9Var;
                    bi9Var.F(true);
                    this.e.setCallback(new lo(this, (byte) 10));
                    this.e.G(1);
                    this.e.start();
                }
                float M = this.g.c + cm.M(54.0f);
                RectF rectF2 = this.s;
                float f5 = M / 2.0f;
                float centerX = bounds.centerX() - f5;
                RectF rectF3 = this.r;
                float height = (rectF3.height() * d) + rectF3.top + cm.M(11.0f);
                float centerX2 = bounds.centerX() + f5;
                RectF rectF4 = this.r;
                rectF2.set(centerX, height, centerX2, (rectF4.height() * d) + rectF4.top + cm.M(11.0f) + cm.M(32.0f));
                canvas.save();
                float f6 = (0.25f * d2) + 0.75f;
                canvas.scale(f6, f6, this.s.centerX(), this.s.top);
                this.c.setColor(j6c.p1(d2 * 0.4f, -16777216));
                canvas.save();
                canvas.translate(this.s.centerX(), this.s.top);
                canvas.drawPath(this.f, this.c);
                canvas.restore();
                canvas.drawRoundRect(this.s, cm.M(8.0f), cm.M(8.0f), this.c);
                this.e.setBounds(cm.M(11.0f) + ((int) this.s.left), ((int) this.s.centerY()) - (cm.M(24.0f) / 2), cm.M(35.0f) + ((int) this.s.left), (cm.M(24.0f) / 2) + ((int) this.s.centerY()));
                this.e.setAlpha((int) (255.0f * d2));
                if (!this.e.m0) {
                    this.e.D(true);
                }
                this.e.draw(canvas);
                this.g.c(this.s.left + cm.M(39.0f), this.s.centerY(), d2, -1, canvas);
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
