package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class c98 {
    public boolean f;
    public boolean g;
    public boolean h;
    private Path i;
    public Paint j;
    public Drawable k;
    public final t51 l;
    public boolean m;
    public final tm n;
    public int o;
    public final d98 r;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final Paint c = new Paint(1);
    private final Path d = new Path();
    private final Path e = new Path();
    public final RectF p = new RectF();
    public final RectF q = new RectF();

    public c98(d98 d98Var) {
        this.r = d98Var;
        this.l = new t51(d98Var);
        this.n = new tm(d98Var, 0L, 320L, j63.h);
    }

    public final void a(Canvas canvas) {
        d98 d98Var = this.r;
        Paint paint = d98Var.b;
        canvas.save();
        float a = this.l.a(0.05f);
        RectF rectF = this.p;
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        canvas.save();
        this.d.rewind();
        this.d.addCircle(rectF.centerX(), rectF.centerY(), Math.min(rectF.height() / 2.0f, rectF.width() / 2.0f), Path.Direction.CW);
        canvas.clipPath(this.d);
        canvas.drawPaint(this.a);
        if (this.f) {
            this.e.rewind();
            this.e.moveTo(rectF.right, rectF.top);
            this.e.lineTo(rectF.right, rectF.bottom);
            this.e.lineTo(rectF.left, rectF.bottom);
            this.e.close();
            canvas.drawPath(this.e, this.b);
        }
        canvas.restore();
        if (this.g) {
            canvas.save();
            RectF rectF2 = ol.P;
            float width = (rectF.width() * 0.315f) / 2.0f;
            rectF2.set(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width);
            canvas.rotate(45.0f, rectF.centerX(), rectF.centerY());
            canvas.drawRoundRect(rectF2, ol.M(2.33f), ol.M(2.33f), this.c);
            canvas.restore();
        }
        float d = this.n.d(this.m);
        if (d > 0.0f) {
            paint.setStrokeWidth(ol.O(2.0f));
            paint.setColor(xtb.v0(xtb.d6, d98Var.a));
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), (ol.S1(0.5f, -2.0f, d) * paint.getStrokeWidth()) + Math.min(rectF.height() / 2.0f, rectF.width() / 2.0f), paint);
        }
        if (this.h) {
            if (d98Var.e) {
                if (this.k == null) {
                    Drawable drawable = d98Var.getContext().getResources().getDrawable(2131232251);
                    this.k = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                this.k.setBounds((int) dn9.x(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) dn9.x(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()), (int) z00.B(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) z00.B(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()));
                this.k.draw(canvas);
            } else {
                if (this.i == null) {
                    this.i = new Path();
                }
                if (this.j == null) {
                    Paint paint2 = new Paint(1);
                    this.j = paint2;
                    paint2.setColor(-1);
                    this.j.setStyle(Paint.Style.STROKE);
                    this.j.setStrokeCap(Paint.Cap.ROUND);
                }
                this.j.setStrokeWidth(ol.M(2.0f));
                this.i.rewind();
                float V1 = ol.V1(d, ol.M(5.0f), ol.M(4.0f));
                this.i.moveTo(rectF.centerX() - V1, rectF.centerY() - V1);
                this.i.lineTo(rectF.centerX() + V1, rectF.centerY() + V1);
                this.i.moveTo(rectF.centerX() + V1, rectF.centerY() - V1);
                this.i.lineTo(rectF.centerX() - V1, rectF.centerY() + V1);
                canvas.drawPath(this.i, this.j);
            }
        }
        canvas.restore();
    }

    public final void b(pg7 pg7Var) {
        boolean b;
        int e;
        int[] iArr;
        boolean z;
        d98 d98Var = this.r;
        stb stbVar = d98Var.a;
        if (pg7Var == null) {
            return;
        }
        int[] iArr2 = pg7Var.g;
        int[] iArr3 = pg7Var.h;
        if (stbVar == null) {
            b = xtb.I.o();
        } else {
            b = stbVar.b();
        }
        byte b2 = d98Var.c;
        Paint paint = this.b;
        Paint paint2 = this.a;
        boolean z2 = true;
        if (b2 == 1) {
            if (b && pg7Var.g() != pg7Var.f() && pg7Var.i() == pg7Var.f()) {
                paint2.setColor(pg7Var.e(1, stbVar));
                paint.setColor(pg7Var.e(0, stbVar));
            } else {
                paint2.setColor(pg7Var.e(0, stbVar));
                paint.setColor(pg7Var.e(1, stbVar));
            }
            this.c.setColor(pg7Var.e(2, stbVar));
            int h = pg7Var.h(b);
            if (b) {
                iArr = iArr3;
            } else {
                iArr = iArr2;
            }
            if (h != iArr[0]) {
                z = true;
            } else {
                z = false;
            }
            this.f = z;
            int j = pg7Var.j(b);
            if (b) {
                iArr2 = iArr3;
            }
            if (j == iArr2[0]) {
                z2 = false;
            }
            this.g = z2;
            return;
        }
        paint2.setColor(pg7Var.e(0, stbVar));
        if (pg7Var.o(b)) {
            e = pg7Var.e(1, stbVar);
        } else {
            e = pg7Var.e(0, stbVar);
        }
        paint.setColor(e);
        this.f = pg7Var.o(b);
        this.g = false;
    }
}
