package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class b98 {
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
    public final c98 r;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final Paint c = new Paint(1);
    private final Path d = new Path();
    private final Path e = new Path();
    public final RectF p = new RectF();
    public final RectF q = new RectF();

    public b98(c98 c98Var) {
        this.r = c98Var;
        this.l = new t51(c98Var);
        this.n = new tm(c98Var, 0L, 320L, j63.h);
    }

    public final void a(Canvas canvas) {
        c98 c98Var = this.r;
        Paint paint = c98Var.b;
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
            paint.setColor(wtb.v0(wtb.d6, c98Var.a));
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), (ol.S1(0.5f, -2.0f, d) * paint.getStrokeWidth()) + Math.min(rectF.height() / 2.0f, rectF.width() / 2.0f), paint);
        }
        if (this.h) {
            if (c98Var.e) {
                if (this.k == null) {
                    Drawable drawable = c98Var.getContext().getResources().getDrawable(2131232251);
                    this.k = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                this.k.setBounds((int) cn9.x(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) cn9.x(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()), (int) z00.B(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) z00.B(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()));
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

    public final void b(og7 og7Var) {
        boolean b;
        int e;
        int[] iArr;
        boolean z;
        c98 c98Var = this.r;
        rtb rtbVar = c98Var.a;
        if (og7Var == null) {
            return;
        }
        int[] iArr2 = og7Var.g;
        int[] iArr3 = og7Var.h;
        if (rtbVar == null) {
            b = wtb.I.o();
        } else {
            b = rtbVar.b();
        }
        byte b2 = c98Var.c;
        Paint paint = this.b;
        Paint paint2 = this.a;
        boolean z2 = true;
        if (b2 == 1) {
            if (b && og7Var.g() != og7Var.f() && og7Var.i() == og7Var.f()) {
                paint2.setColor(og7Var.e(1, rtbVar));
                paint.setColor(og7Var.e(0, rtbVar));
            } else {
                paint2.setColor(og7Var.e(0, rtbVar));
                paint.setColor(og7Var.e(1, rtbVar));
            }
            this.c.setColor(og7Var.e(2, rtbVar));
            int h = og7Var.h(b);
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
            int j = og7Var.j(b);
            if (b) {
                iArr2 = iArr3;
            }
            if (j == iArr2[0]) {
                z2 = false;
            }
            this.g = z2;
            return;
        }
        paint2.setColor(og7Var.e(0, rtbVar));
        if (og7Var.o(b)) {
            e = og7Var.e(1, rtbVar);
        } else {
            e = og7Var.e(0, rtbVar);
        }
        paint.setColor(e);
        this.f = og7Var.o(b);
        this.g = false;
    }
}
