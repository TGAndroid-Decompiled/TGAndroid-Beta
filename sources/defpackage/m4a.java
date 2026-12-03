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
public final class m4a extends Drawable {
    public final boolean a;
    public final Runnable b;
    public final Paint c = new Paint(1);
    public final Paint d;
    public k79 e;
    private final Path f;
    public final mqb g;
    private final Path h;
    private final Path i;
    public boolean j;
    public int k;
    public final tm l;
    public final tm m;
    public final tm n;
    public final tm o;
    public final mm4 p;
    public boolean q;
    public final RectF r;
    public final RectF s;
    public float t;
    public long u;
    public float v;
    public boolean w;
    public final e1a x;

    public m4a(Runnable runnable, boolean z) {
        boolean z2 = true;
        Paint paint = new Paint(1);
        this.d = paint;
        Path path = new Path();
        this.f = path;
        this.g = new mqb(of6.M0(2131745396, null), 14.0f, null);
        Path path2 = new Path();
        this.h = path2;
        Path path3 = new Path();
        this.i = path3;
        this.k = 1;
        this.r = new RectF();
        this.s = new RectF();
        this.x = new e1a(this, (byte) 9);
        this.b = runnable;
        this.a = z;
        j63 j63Var = j63.h;
        tm tmVar = new tm(runnable, 360L, j63Var, 0);
        this.l = tmVar;
        tmVar.e(true, 0.0f);
        this.m = new tm(runnable, 320L, j63Var, 0);
        this.n = new tm(runnable, 200L, j63Var, 0);
        tm tmVar2 = new tm(runnable, 360L, j63Var, 0);
        this.o = tmVar2;
        tmVar2.e(true, 0.0f);
        mm4 mm4Var = new mm4(runnable);
        this.p = mm4Var;
        mm4Var.B = 0.3f;
        mm4Var.m(0.4f, 650L, 1.6f, j63Var);
        mm4Var.x(ol.o1("fonts/num.otf"));
        mm4Var.w(ol.M(16.0f));
        c(false, 2.0f);
        mm4Var.u(-1);
        mm4Var.b = 17;
        paint.setPathEffect(new CornerPathEffect(ol.M(1.66f)));
        path2.moveTo(ol.M(8.66f), -ol.M(6.33f));
        path2.lineTo(0.0f, 0.0f);
        path2.lineTo(ol.M(8.66f), ol.M(6.33f));
        path2.close();
        path3.moveTo(0.0f, -ol.M(6.33f));
        path3.lineTo(ol.M(8.66f), 0.0f);
        path3.lineTo(0.0f, ol.M(6.33f));
        path3.close();
        this.q = (z || yg7.e1().getBoolean("seekSpeedHintShowed", false)) ? false : z2;
        path.moveTo(-ol.M(6.5f), 0.0f);
        path.lineTo(0.0f, -ol.M(6.33f));
        path.lineTo(ol.M(6.5f), 0.0f);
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
        k79 k79Var = this.e;
        if (k79Var != null && this.q) {
            if (z) {
                k79Var.D(false);
            } else {
                k79Var.stop();
            }
        }
    }

    public final void c(boolean z, float f) {
        int i;
        if (Math.floor(this.v * 10.0f) != Math.floor(10.0f * f)) {
            mm4 mm4Var = this.p;
            mm4Var.a();
            mm4Var.t(String.format(Locale.US, "%.1fx", Float.valueOf(Math.abs(f))), z, true);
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
            ol.e3(this.x, 2500L);
            yg7.e1().edit().putBoolean("seekSpeedHintShowed", true).apply();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        boolean z;
        Rect bounds = getBounds();
        float c = this.p.c() + ol.M(46.0f);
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
            this.r.set(bounds.centerX() - f, ol.M(9.0f) + bounds.top, bounds.centerX() + f, ol.M(37.0f) + bounds.top);
            canvas.save();
            float f2 = d * 0.4f;
            float f3 = 0.6f + f2;
            if (bounds.width() < ol.q.x * 0.7f) {
                f3 *= 0.75f;
                if (this.a) {
                    canvas.translate(-ol.M(45.0f), 0.0f);
                }
            }
            canvas.scale(f3, f3, this.r.centerX(), this.r.top);
            canvas.translate(0.0f, (1.0f - d) * (-ol.M(15.0f)));
            canvas.clipRect(this.r);
            this.c.setColor(wtb.p1(f2, -16777216));
            RectF rectF = this.r;
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, this.r.height() / 2.0f, this.c);
            this.p.p(this.r);
            canvas.save();
            float f4 = -e;
            canvas.translate(((this.r.centerX() - f) + ol.M(9.0f)) - ((1.0f - Math.max(0.0f, f4)) * ol.M(30.0f)), this.r.centerY());
            this.d.setColor(wtb.p1(((((((float) Math.sin(this.t * 3.141592653589793d)) / 2.0f) + 1.0f) * 0.75f) + 0.2f) * Math.max(0.0f, f4) * d, -1));
            canvas.drawPath(this.h, this.d);
            canvas.translate(ol.M(10.66f), 0.0f);
            this.d.setColor(wtb.p1(((((((float) Math.sin((this.t + 0.17f) * 3.141592653589793d)) / 2.0f) + 1.0f) * 0.75f) + 0.2f) * Math.max(0.0f, f4) * d, -1));
            canvas.drawPath(this.h, this.d);
            canvas.restore();
            canvas.save();
            canvas.translate(((-ol.M(28.0f)) / 2.0f) * e, 0.0f);
            mm4 mm4Var = this.p;
            mm4Var.C = (int) (d * 255.0f);
            mm4Var.draw(canvas);
            canvas.restore();
            canvas.save();
            canvas.translate(((1.0f - Math.max(0.0f, e)) * ol.M(30.0f)) + ((this.r.centerX() + f) - ol.M(30.0f)), this.r.centerY());
            this.d.setColor(wtb.p1(((((((float) Math.sin(this.t * 3.141592653589793d)) / 2.0f) + 1.0f) * 0.75f) + 0.2f) * Math.max(0.0f, e) * d, -1));
            canvas.drawPath(this.i, this.d);
            canvas.translate(ol.M(10.66f), 0.0f);
            this.d.setColor(wtb.p1(((((((float) Math.sin((this.t - 0.17f) * 3.141592653589793d)) / 2.0f) + 1.0f) * 0.75f) + 0.2f) * Math.max(0.0f, e) * d, -1));
            canvas.drawPath(this.i, this.d);
            canvas.restore();
            canvas.restore();
            tm tmVar = this.o;
            if (this.q && this.j) {
                z = true;
            } else {
                z = false;
            }
            float d2 = tmVar.d(z);
            if (d2 > 0.0f) {
                if (this.e == null) {
                    k79 k79Var = new k79(2131624188, ol.M(24.0f), ol.M(24.0f), true, null);
                    this.e = k79Var;
                    k79Var.F(true);
                    this.e.setCallback(new vn(this, (byte) 10));
                    this.e.G(1);
                    this.e.start();
                }
                float M = this.g.c + ol.M(54.0f);
                RectF rectF2 = this.s;
                float f5 = M / 2.0f;
                float centerX = bounds.centerX() - f5;
                RectF rectF3 = this.r;
                float height = (rectF3.height() * d) + rectF3.top + ol.M(11.0f);
                float centerX2 = bounds.centerX() + f5;
                RectF rectF4 = this.r;
                rectF2.set(centerX, height, centerX2, (rectF4.height() * d) + rectF4.top + ol.M(11.0f) + ol.M(32.0f));
                canvas.save();
                float f6 = (0.25f * d2) + 0.75f;
                canvas.scale(f6, f6, this.s.centerX(), this.s.top);
                this.c.setColor(wtb.p1(d2 * 0.4f, -16777216));
                canvas.save();
                canvas.translate(this.s.centerX(), this.s.top);
                canvas.drawPath(this.f, this.c);
                canvas.restore();
                canvas.drawRoundRect(this.s, ol.M(8.0f), ol.M(8.0f), this.c);
                this.e.setBounds(ol.M(11.0f) + ((int) this.s.left), ((int) this.s.centerY()) - (ol.M(24.0f) / 2), ol.M(35.0f) + ((int) this.s.left), (ol.M(24.0f) / 2) + ((int) this.s.centerY()));
                this.e.setAlpha((int) (255.0f * d2));
                if (!this.e.l0) {
                    this.e.D(true);
                }
                this.e.draw(canvas);
                this.g.c(this.s.left + ol.M(39.0f), this.s.centerY(), d2, -1, canvas);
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
