package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class tk8 {
    public boolean f;
    public boolean g;
    public boolean h;
    private Path i;
    public Paint j;
    public Drawable k;
    public final p71 l;
    public boolean m;
    public final go n;
    public int o;
    public final uk8 r;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final Paint c = new Paint(1);
    private final Path d = new Path();
    private final Path e = new Path();
    public final RectF p = new RectF();
    public final RectF q = new RectF();

    public tk8(uk8 uk8Var) {
        this.r = uk8Var;
        this.l = new p71(uk8Var);
        this.n = new go(uk8Var, 0L, 320L, d93.h);
    }

    public final void a(Canvas canvas) {
        uk8 uk8Var = this.r;
        Paint paint = uk8Var.b;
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
            RectF rectF2 = an.P;
            float width = (rectF.width() * 0.315f) / 2.0f;
            rectF2.set(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width);
            canvas.rotate(45.0f, rectF.centerX(), rectF.centerY());
            canvas.drawRoundRect(rectF2, an.M(2.33f), an.M(2.33f), this.c);
            canvas.restore();
        }
        float e = this.n.e(this.m);
        if (e > 0.0f) {
            paint.setStrokeWidth(an.O(2.0f));
            paint.setColor(ord.u0(ord.X5, uk8Var.a));
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), (an.V1(0.5f, -2.0f, e) * paint.getStrokeWidth()) + Math.min(rectF.height() / 2.0f, rectF.width() / 2.0f), paint);
        }
        if (this.h) {
            if (uk8Var.e) {
                if (this.k == null) {
                    Drawable drawable = uk8Var.getContext().getResources().getDrawable(2131232258);
                    this.k = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                this.k.setBounds((int) ayb.x(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) ayb.x(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()), (int) w50.B(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) w50.B(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()));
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
                this.j.setStrokeWidth(an.M(2.0f));
                this.i.rewind();
                float Y1 = an.Y1(e, an.M(5.0f), an.M(4.0f));
                this.i.moveTo(rectF.centerX() - Y1, rectF.centerY() - Y1);
                this.i.lineTo(rectF.centerX() + Y1, rectF.centerY() + Y1);
                this.i.moveTo(rectF.centerX() + Y1, rectF.centerY() - Y1);
                this.i.lineTo(rectF.centerX() - Y1, rectF.centerY() + Y1);
                canvas.drawPath(this.i, this.j);
            }
        }
        canvas.restore();
    }

    public final void b(aq7 aq7Var) {
        boolean a;
        int e;
        int[] iArr;
        boolean z;
        uk8 uk8Var = this.r;
        krd krdVar = uk8Var.a;
        if (aq7Var == null) {
            return;
        }
        int[] iArr2 = aq7Var.g;
        int[] iArr3 = aq7Var.h;
        if (krdVar == null) {
            a = ord.I.o();
        } else {
            a = krdVar.a();
        }
        byte b = uk8Var.c;
        Paint paint = this.b;
        Paint paint2 = this.a;
        boolean z2 = true;
        if (b == 1) {
            if (a && aq7Var.g() != aq7Var.f() && aq7Var.i() == aq7Var.f()) {
                paint2.setColor(aq7Var.e(1, krdVar));
                paint.setColor(aq7Var.e(0, krdVar));
            } else {
                paint2.setColor(aq7Var.e(0, krdVar));
                paint.setColor(aq7Var.e(1, krdVar));
            }
            this.c.setColor(aq7Var.e(2, krdVar));
            int h = aq7Var.h(a);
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
            int j = aq7Var.j(a);
            if (a) {
                iArr2 = iArr3;
            }
            if (j == iArr2[0]) {
                z2 = false;
            }
            this.g = z2;
            return;
        }
        paint2.setColor(aq7Var.e(0, krdVar));
        if (aq7Var.o(a)) {
            e = aq7Var.e(1, krdVar);
        } else {
            e = aq7Var.e(0, krdVar);
        }
        paint.setColor(e);
        this.f = aq7Var.o(a);
        this.g = false;
    }
}
