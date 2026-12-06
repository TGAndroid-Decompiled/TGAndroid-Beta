package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class ra8 {
    public boolean f;
    public boolean g;
    public boolean h;
    private Path i;
    public Paint j;
    public Drawable k;
    public final z51 l;
    public boolean m;
    public final zm n;
    public int o;
    public final sa8 r;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final Paint c = new Paint(1);
    private final Path d = new Path();
    private final Path e = new Path();
    public final RectF p = new RectF();
    public final RectF q = new RectF();

    public ra8(sa8 sa8Var) {
        this.r = sa8Var;
        this.l = new z51(sa8Var);
        this.n = new zm(sa8Var, 0L, 320L, n63.h);
    }

    public final void a(Canvas canvas) {
        sa8 sa8Var = this.r;
        Paint paint = sa8Var.b;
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
            RectF rectF2 = ul.P;
            float width = (rectF.width() * 0.315f) / 2.0f;
            rectF2.set(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width);
            canvas.rotate(45.0f, rectF.centerX(), rectF.centerY());
            canvas.drawRoundRect(rectF2, ul.M(2.33f), ul.M(2.33f), this.c);
            canvas.restore();
        }
        float d = this.n.d(this.m);
        if (d > 0.0f) {
            paint.setStrokeWidth(ul.O(2.0f));
            paint.setColor(svb.w0(svb.d6, sa8Var.a));
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), (ul.T1(0.5f, -2.0f, d) * paint.getStrokeWidth()) + Math.min(rectF.height() / 2.0f, rectF.width() / 2.0f), paint);
        }
        if (this.h) {
            if (sa8Var.e) {
                if (this.k == null) {
                    Drawable drawable = sa8Var.getContext().getResources().getDrawable(2131232251);
                    this.k = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                this.k.setBounds((int) to9.x(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) to9.x(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()), (int) f10.B(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) f10.B(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()));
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
                this.j.setStrokeWidth(ul.M(2.0f));
                this.i.rewind();
                float W1 = ul.W1(d, ul.M(5.0f), ul.M(4.0f));
                this.i.moveTo(rectF.centerX() - W1, rectF.centerY() - W1);
                this.i.lineTo(rectF.centerX() + W1, rectF.centerY() + W1);
                this.i.moveTo(rectF.centerX() + W1, rectF.centerY() - W1);
                this.i.lineTo(rectF.centerX() - W1, rectF.centerY() + W1);
                canvas.drawPath(this.i, this.j);
            }
        }
        canvas.restore();
    }

    public final void b(gh7 gh7Var) {
        boolean b;
        int e;
        int[] iArr;
        boolean z;
        sa8 sa8Var = this.r;
        nvb nvbVar = sa8Var.a;
        if (gh7Var == null) {
            return;
        }
        int[] iArr2 = gh7Var.g;
        int[] iArr3 = gh7Var.h;
        if (nvbVar == null) {
            b = svb.I.o();
        } else {
            b = nvbVar.b();
        }
        byte b2 = sa8Var.c;
        Paint paint = this.b;
        Paint paint2 = this.a;
        boolean z2 = true;
        if (b2 == 1) {
            if (b && gh7Var.g() != gh7Var.f() && gh7Var.i() == gh7Var.f()) {
                paint2.setColor(gh7Var.e(1, nvbVar));
                paint.setColor(gh7Var.e(0, nvbVar));
            } else {
                paint2.setColor(gh7Var.e(0, nvbVar));
                paint.setColor(gh7Var.e(1, nvbVar));
            }
            this.c.setColor(gh7Var.e(2, nvbVar));
            int h = gh7Var.h(b);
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
            int j = gh7Var.j(b);
            if (b) {
                iArr2 = iArr3;
            }
            if (j == iArr2[0]) {
                z2 = false;
            }
            this.g = z2;
            return;
        }
        paint2.setColor(gh7Var.e(0, nvbVar));
        if (gh7Var.o(b)) {
            e = gh7Var.e(1, nvbVar);
        } else {
            e = gh7Var.e(0, nvbVar);
        }
        paint.setColor(e);
        this.f = gh7Var.o(b);
        this.g = false;
    }
}
