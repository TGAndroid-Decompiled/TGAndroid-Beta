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
    public final u51 l;
    public boolean m;
    public final um n;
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
        this.l = new u51(d98Var);
        this.n = new um(d98Var, 0L, 320L, k63.h);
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
            RectF rectF2 = pl.P;
            float width = (rectF.width() * 0.315f) / 2.0f;
            rectF2.set(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width);
            canvas.rotate(45.0f, rectF.centerX(), rectF.centerY());
            canvas.drawRoundRect(rectF2, pl.M(2.33f), pl.M(2.33f), this.c);
            canvas.restore();
        }
        float d = this.n.d(this.m);
        if (d > 0.0f) {
            paint.setStrokeWidth(pl.O(2.0f));
            paint.setColor(wtb.v0(wtb.d6, d98Var.a));
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), (pl.T1(0.5f, -2.0f, d) * paint.getStrokeWidth()) + Math.min(rectF.height() / 2.0f, rectF.width() / 2.0f), paint);
        }
        if (this.h) {
            if (d98Var.e) {
                if (this.k == null) {
                    Drawable drawable = d98Var.getContext().getResources().getDrawable(2131232251);
                    this.k = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                this.k.setBounds((int) ep9.w(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) ep9.w(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()), (int) a10.B(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) a10.B(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()));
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
                this.j.setStrokeWidth(pl.M(2.0f));
                this.i.rewind();
                float W1 = pl.W1(d, pl.M(5.0f), pl.M(4.0f));
                this.i.moveTo(rectF.centerX() - W1, rectF.centerY() - W1);
                this.i.lineTo(rectF.centerX() + W1, rectF.centerY() + W1);
                this.i.moveTo(rectF.centerX() + W1, rectF.centerY() - W1);
                this.i.lineTo(rectF.centerX() - W1, rectF.centerY() + W1);
                canvas.drawPath(this.i, this.j);
            }
        }
        canvas.restore();
    }

    public final void b(qg7 qg7Var) {
        boolean b;
        int e;
        int[] iArr;
        boolean z;
        d98 d98Var = this.r;
        stb stbVar = d98Var.a;
        if (qg7Var == null) {
            return;
        }
        int[] iArr2 = qg7Var.g;
        int[] iArr3 = qg7Var.h;
        if (stbVar == null) {
            b = wtb.I.o();
        } else {
            b = stbVar.b();
        }
        byte b2 = d98Var.c;
        Paint paint = this.b;
        Paint paint2 = this.a;
        boolean z2 = true;
        if (b2 == 1) {
            if (b && qg7Var.g() != qg7Var.f() && qg7Var.i() == qg7Var.f()) {
                paint2.setColor(qg7Var.e(1, stbVar));
                paint.setColor(qg7Var.e(0, stbVar));
            } else {
                paint2.setColor(qg7Var.e(0, stbVar));
                paint.setColor(qg7Var.e(1, stbVar));
            }
            this.c.setColor(qg7Var.e(2, stbVar));
            int h = qg7Var.h(b);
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
            int j = qg7Var.j(b);
            if (b) {
                iArr2 = iArr3;
            }
            if (j == iArr2[0]) {
                z2 = false;
            }
            this.g = z2;
            return;
        }
        paint2.setColor(qg7Var.e(0, stbVar));
        if (qg7Var.o(b)) {
            e = qg7Var.e(1, stbVar);
        } else {
            e = qg7Var.e(0, stbVar);
        }
        paint.setColor(e);
        this.f = qg7Var.o(b);
        this.g = false;
    }
}
