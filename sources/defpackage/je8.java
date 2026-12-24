package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class je8 {
    public boolean f;
    public boolean g;
    public boolean h;
    private Path i;
    public Paint j;
    public Drawable k;
    public final b61 l;
    public boolean m;
    public final gn n;
    public int o;
    public final ke8 r;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final Paint c = new Paint(1);
    private final Path d = new Path();
    private final Path e = new Path();
    public final RectF p = new RectF();
    public final RectF q = new RectF();

    public je8(ke8 ke8Var) {
        this.r = ke8Var;
        this.l = new b61(ke8Var);
        this.n = new gn(ke8Var, 0L, 320L, a73.h);
    }

    public final void a(Canvas canvas) {
        ke8 ke8Var = this.r;
        Paint paint = ke8Var.b;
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
            RectF rectF2 = bm.P;
            float width = (rectF.width() * 0.315f) / 2.0f;
            rectF2.set(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width);
            canvas.rotate(45.0f, rectF.centerX(), rectF.centerY());
            canvas.drawRoundRect(rectF2, bm.M(2.33f), bm.M(2.33f), this.c);
            canvas.restore();
        }
        float e = this.n.e(this.m);
        if (e > 0.0f) {
            paint.setStrokeWidth(bm.O(2.0f));
            paint.setColor(p0c.u0(p0c.X5, ke8Var.a));
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), (bm.V1(0.5f, -2.0f, e) * paint.getStrokeWidth()) + Math.min(rectF.height() / 2.0f, rectF.width() / 2.0f), paint);
        }
        if (this.h) {
            if (ke8Var.e) {
                if (this.k == null) {
                    Drawable drawable = ke8Var.getContext().getResources().getDrawable(2131232257);
                    this.k = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                this.k.setBounds((int) nu9.x(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) nu9.x(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()), (int) o40.B(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) o40.B(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()));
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
                this.j.setStrokeWidth(bm.M(2.0f));
                this.i.rewind();
                float Y1 = bm.Y1(e, bm.M(5.0f), bm.M(4.0f));
                this.i.moveTo(rectF.centerX() - Y1, rectF.centerY() - Y1);
                this.i.lineTo(rectF.centerX() + Y1, rectF.centerY() + Y1);
                this.i.moveTo(rectF.centerX() + Y1, rectF.centerY() - Y1);
                this.i.lineTo(rectF.centerX() - Y1, rectF.centerY() + Y1);
                canvas.drawPath(this.i, this.j);
            }
        }
        canvas.restore();
    }

    public final void b(fk7 fk7Var) {
        boolean a;
        int e;
        int[] iArr;
        boolean z;
        ke8 ke8Var = this.r;
        k0c k0cVar = ke8Var.a;
        if (fk7Var == null) {
            return;
        }
        int[] iArr2 = fk7Var.g;
        int[] iArr3 = fk7Var.h;
        if (k0cVar == null) {
            a = p0c.I.o();
        } else {
            a = k0cVar.a();
        }
        byte b = ke8Var.c;
        Paint paint = this.b;
        Paint paint2 = this.a;
        boolean z2 = true;
        if (b == 1) {
            if (a && fk7Var.g() != fk7Var.f() && fk7Var.i() == fk7Var.f()) {
                paint2.setColor(fk7Var.e(1, k0cVar));
                paint.setColor(fk7Var.e(0, k0cVar));
            } else {
                paint2.setColor(fk7Var.e(0, k0cVar));
                paint.setColor(fk7Var.e(1, k0cVar));
            }
            this.c.setColor(fk7Var.e(2, k0cVar));
            int h = fk7Var.h(a);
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
            int j = fk7Var.j(a);
            if (a) {
                iArr2 = iArr3;
            }
            if (j == iArr2[0]) {
                z2 = false;
            }
            this.g = z2;
            return;
        }
        paint2.setColor(fk7Var.e(0, k0cVar));
        if (fk7Var.o(a)) {
            e = fk7Var.e(1, k0cVar);
        } else {
            e = fk7Var.e(0, k0cVar);
        }
        paint.setColor(e);
        this.f = fk7Var.o(a);
        this.g = false;
    }
}
