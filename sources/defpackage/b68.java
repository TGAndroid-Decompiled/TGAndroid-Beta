package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class b68 {
    public boolean f;
    public boolean g;
    public boolean h;
    private Path i;
    public Paint j;
    public Drawable k;
    public final w41 l;
    public boolean m;
    public final lm n;
    public int o;
    public final c68 r;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final Paint c = new Paint(1);
    private final Path d = new Path();
    private final Path e = new Path();
    public final RectF p = new RectF();
    public final RectF q = new RectF();

    public b68(c68 c68Var) {
        this.r = c68Var;
        this.l = new w41(c68Var);
        this.n = new lm(c68Var, 0L, 320L, t43.h);
    }

    public final void a(Canvas canvas) {
        c68 c68Var = this.r;
        Paint paint = c68Var.b;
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
            RectF rectF2 = gl.P;
            float width = (rectF.width() * 0.315f) / 2.0f;
            rectF2.set(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width);
            canvas.rotate(45.0f, rectF.centerX(), rectF.centerY());
            canvas.drawRoundRect(rectF2, gl.M(2.33f), gl.M(2.33f), this.c);
            canvas.restore();
        }
        float d = this.n.d(this.m);
        if (d > 0.0f) {
            paint.setStrokeWidth(gl.O(2.0f));
            paint.setColor(pqb.v0(pqb.d6, c68Var.a));
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), (gl.S1(0.5f, -2.0f, d) * paint.getStrokeWidth()) + Math.min(rectF.height() / 2.0f, rectF.width() / 2.0f), paint);
        }
        if (this.h) {
            if (c68Var.e) {
                if (this.k == null) {
                    Drawable drawable = c68Var.getContext().getResources().getDrawable(2131232251);
                    this.k = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                this.k.setBounds((int) ck9.x(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) ck9.x(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()), (int) b00.B(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) b00.B(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()));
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
                this.j.setStrokeWidth(gl.M(2.0f));
                this.i.rewind();
                float V1 = gl.V1(d, gl.M(5.0f), gl.M(4.0f));
                this.i.moveTo(rectF.centerX() - V1, rectF.centerY() - V1);
                this.i.lineTo(rectF.centerX() + V1, rectF.centerY() + V1);
                this.i.moveTo(rectF.centerX() + V1, rectF.centerY() - V1);
                this.i.lineTo(rectF.centerX() - V1, rectF.centerY() + V1);
                canvas.drawPath(this.i, this.j);
            }
        }
        canvas.restore();
    }

    public final void b(sd7 sd7Var) {
        boolean a;
        int e;
        int[] iArr;
        boolean z;
        c68 c68Var = this.r;
        kqb kqbVar = c68Var.a;
        if (sd7Var == null) {
            return;
        }
        int[] iArr2 = sd7Var.g;
        int[] iArr3 = sd7Var.h;
        if (kqbVar == null) {
            a = pqb.I.o();
        } else {
            a = kqbVar.a();
        }
        byte b = c68Var.c;
        Paint paint = this.b;
        Paint paint2 = this.a;
        boolean z2 = true;
        if (b == 1) {
            if (a && sd7Var.g() != sd7Var.f() && sd7Var.i() == sd7Var.f()) {
                paint2.setColor(sd7Var.e(1, kqbVar));
                paint.setColor(sd7Var.e(0, kqbVar));
            } else {
                paint2.setColor(sd7Var.e(0, kqbVar));
                paint.setColor(sd7Var.e(1, kqbVar));
            }
            this.c.setColor(sd7Var.e(2, kqbVar));
            int h = sd7Var.h(a);
            if (a) {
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
            int j = sd7Var.j(a);
            if (a) {
                iArr2 = iArr3;
            }
            if (j == iArr2[0]) {
                z2 = false;
            }
            this.g = z2;
            return;
        }
        paint2.setColor(sd7Var.e(0, kqbVar));
        if (sd7Var.o(a)) {
            e = sd7Var.e(1, kqbVar);
        } else {
            e = sd7Var.e(0, kqbVar);
        }
        paint.setColor(e);
        this.f = sd7Var.o(a);
        this.g = false;
    }
}
