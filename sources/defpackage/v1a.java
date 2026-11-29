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
public final class v1a extends Drawable {
    public final boolean a;
    public final Runnable b;
    public final Paint c = new Paint(1);
    public final Paint d;
    public q49 e;
    private final Path f;
    public final qnb g;
    private final Path h;
    private final Path i;
    public boolean j;
    public int k;
    public final mn l;
    public final mn m;
    public final mn n;
    public final mn o;
    public final yk4 p;
    public boolean q;
    public final RectF r;
    public final RectF s;
    public float t;
    public long u;
    public float v;
    public boolean w;
    public final xy9 x;

    public v1a(Runnable runnable, boolean z) {
        boolean z2 = true;
        Paint paint = new Paint(1);
        this.d = paint;
        Path path = new Path();
        this.f = path;
        this.g = new qnb(nd6.M0(2131745377, null), 14.0f, null);
        Path path2 = new Path();
        this.h = path2;
        Path path3 = new Path();
        this.i = path3;
        this.k = 1;
        this.r = new RectF();
        this.s = new RectF();
        this.x = new xy9(this, (byte) 7);
        this.b = runnable;
        this.a = z;
        r53 r53Var = r53.h;
        mn mnVar = new mn(runnable, 360L, r53Var, 0);
        this.l = mnVar;
        mnVar.e(true, 0.0f);
        this.m = new mn(runnable, 320L, r53Var, 0);
        this.n = new mn(runnable, 200L, r53Var, 0);
        mn mnVar2 = new mn(runnable, 360L, r53Var, 0);
        this.o = mnVar2;
        mnVar2.e(true, 0.0f);
        yk4 yk4Var = new yk4(runnable);
        this.p = yk4Var;
        yk4Var.B = 0.3f;
        yk4Var.m(0.4f, 650L, 1.6f, r53Var);
        yk4Var.x(hm.n1("fonts/num.otf"));
        yk4Var.w(hm.L(16.0f));
        c(false, 2.0f);
        yk4Var.u(-1);
        yk4Var.b = 17;
        paint.setPathEffect(new CornerPathEffect(hm.L(1.66f)));
        path2.moveTo(hm.L(8.66f), -hm.L(6.33f));
        path2.lineTo(0.0f, 0.0f);
        path2.lineTo(hm.L(8.66f), hm.L(6.33f));
        path2.close();
        path3.moveTo(0.0f, -hm.L(6.33f));
        path3.lineTo(hm.L(8.66f), 0.0f);
        path3.lineTo(0.0f, hm.L(6.33f));
        path3.close();
        this.q = (z || ye7.f1().getBoolean("seekSpeedHintShowed", false)) ? false : z2;
        path.moveTo(-hm.L(6.5f), 0.0f);
        path.lineTo(0.0f, -hm.L(6.33f));
        path.lineTo(hm.L(6.5f), 0.0f);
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
        q49 q49Var = this.e;
        if (q49Var != null && this.q) {
            if (z) {
                q49Var.C(false);
            } else {
                q49Var.stop();
            }
        }
    }

    public final void c(boolean z, float f) {
        int i;
        if (Math.floor(this.v * 10.0f) != Math.floor(10.0f * f)) {
            yk4 yk4Var = this.p;
            yk4Var.a();
            yk4Var.t(String.format(Locale.US, "%.1fx", Float.valueOf(Math.abs(f))), z, true);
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
            hm.d3(this.x, 2500L);
            ye7.f1().edit().putBoolean("seekSpeedHintShowed", true).apply();
        }
    }

    @Override
    public final void draw(Canvas canvas) {
        boolean z;
        Rect bounds = getBounds();
        float c = this.p.c() + hm.L(46.0f);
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
            this.r.set(bounds.centerX() - f, hm.L(9.0f) + bounds.top, bounds.centerX() + f, hm.L(37.0f) + bounds.top);
            canvas.save();
            float f2 = d * 0.4f;
            float f3 = 0.6f + f2;
            if (bounds.width() < hm.q.x * 0.7f) {
                f3 *= 0.75f;
                if (this.a) {
                    canvas.translate(-hm.L(45.0f), 0.0f);
                }
            }
            canvas.scale(f3, f3, this.r.centerX(), this.r.top);
            canvas.translate(0.0f, (1.0f - d) * (-hm.L(15.0f)));
            canvas.clipRect(this.r);
            this.c.setColor(brb.p1(f2, -16777216));
            RectF rectF = this.r;
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, this.r.height() / 2.0f, this.c);
            this.p.p(this.r);
            canvas.save();
            float f4 = -e;
            canvas.translate(((this.r.centerX() - f) + hm.L(9.0f)) - ((1.0f - Math.max(0.0f, f4)) * hm.L(30.0f)), this.r.centerY());
            this.d.setColor(brb.p1(((((((float) Math.sin(this.t * 3.141592653589793d)) / 2.0f) + 1.0f) * 0.75f) + 0.2f) * Math.max(0.0f, f4) * d, -1));
            canvas.drawPath(this.h, this.d);
            canvas.translate(hm.L(10.66f), 0.0f);
            this.d.setColor(brb.p1(((((((float) Math.sin((this.t + 0.17f) * 3.141592653589793d)) / 2.0f) + 1.0f) * 0.75f) + 0.2f) * Math.max(0.0f, f4) * d, -1));
            canvas.drawPath(this.h, this.d);
            canvas.restore();
            canvas.save();
            canvas.translate(((-hm.L(28.0f)) / 2.0f) * e, 0.0f);
            yk4 yk4Var = this.p;
            yk4Var.C = (int) (d * 255.0f);
            yk4Var.draw(canvas);
            canvas.restore();
            canvas.save();
            canvas.translate(((1.0f - Math.max(0.0f, e)) * hm.L(30.0f)) + ((this.r.centerX() + f) - hm.L(30.0f)), this.r.centerY());
            this.d.setColor(brb.p1(((((((float) Math.sin(this.t * 3.141592653589793d)) / 2.0f) + 1.0f) * 0.75f) + 0.2f) * Math.max(0.0f, e) * d, -1));
            canvas.drawPath(this.i, this.d);
            canvas.translate(hm.L(10.66f), 0.0f);
            this.d.setColor(brb.p1(((((((float) Math.sin((this.t - 0.17f) * 3.141592653589793d)) / 2.0f) + 1.0f) * 0.75f) + 0.2f) * Math.max(0.0f, e) * d, -1));
            canvas.drawPath(this.i, this.d);
            canvas.restore();
            canvas.restore();
            mn mnVar = this.o;
            if (this.q && this.j) {
                z = true;
            } else {
                z = false;
            }
            float d2 = mnVar.d(z);
            if (d2 > 0.0f) {
                if (this.e == null) {
                    q49 q49Var = new q49(2131624186, hm.L(24.0f), hm.L(24.0f), true, null);
                    this.e = q49Var;
                    q49Var.E(true);
                    this.e.setCallback(new ko(this, (byte) 10));
                    this.e.F(1);
                    this.e.start();
                }
                float L = this.g.c + hm.L(54.0f);
                RectF rectF2 = this.s;
                float f5 = L / 2.0f;
                float centerX = bounds.centerX() - f5;
                RectF rectF3 = this.r;
                float height = (rectF3.height() * d) + rectF3.top + hm.L(11.0f);
                float centerX2 = bounds.centerX() + f5;
                RectF rectF4 = this.r;
                rectF2.set(centerX, height, centerX2, (rectF4.height() * d) + rectF4.top + hm.L(11.0f) + hm.L(32.0f));
                canvas.save();
                float f6 = (0.25f * d2) + 0.75f;
                canvas.scale(f6, f6, this.s.centerX(), this.s.top);
                this.c.setColor(brb.p1(d2 * 0.4f, -16777216));
                canvas.save();
                canvas.translate(this.s.centerX(), this.s.top);
                canvas.drawPath(this.f, this.c);
                canvas.restore();
                canvas.drawRoundRect(this.s, hm.L(8.0f), hm.L(8.0f), this.c);
                this.e.setBounds(hm.L(11.0f) + ((int) this.s.left), ((int) this.s.centerY()) - (hm.L(24.0f) / 2), hm.L(35.0f) + ((int) this.s.left), (hm.L(24.0f) / 2) + ((int) this.s.centerY()));
                this.e.setAlpha((int) (255.0f * d2));
                if (!this.e.l0) {
                    this.e.C(true);
                }
                this.e.draw(canvas);
                this.g.c(this.s.left + hm.L(39.0f), this.s.centerY(), d2, -1, canvas);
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
