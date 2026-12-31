package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class q98 {
    public boolean f;
    public boolean g;
    public boolean h;
    private Path i;
    public Paint j;
    public Drawable k;
    public final a61 l;
    public boolean m;
    public final un n;
    public int o;
    public final r98 r;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final Paint c = new Paint(1);
    private final Path d = new Path();
    private final Path e = new Path();
    public final RectF p = new RectF();
    public final RectF q = new RectF();

    public q98(r98 r98Var) {
        this.r = r98Var;
        this.l = new a61(r98Var);
        this.n = new un(r98Var, 0L, 320L, t43.h);
    }

    public final void a(Canvas canvas) {
        r98 r98Var = this.r;
        Paint paint = r98Var.b;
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
            RectF rectF2 = pm.P;
            float width = (rectF.width() * 0.315f) / 2.0f;
            rectF2.set(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width);
            canvas.rotate(45.0f, rectF.centerX(), rectF.centerY());
            canvas.drawRoundRect(rectF2, pm.M(2.33f), pm.M(2.33f), this.c);
            canvas.restore();
        }
        float e = this.n.e(this.m);
        if (e > 0.0f) {
            paint.setStrokeWidth(pm.O(2.0f));
            paint.setColor(ave.u0(ave.X5, r98Var.a));
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), (pm.V1(0.5f, -2.0f, e) * paint.getStrokeWidth()) + Math.min(rectF.height() / 2.0f, rectF.width() / 2.0f), paint);
        }
        if (this.h) {
            if (r98Var.e) {
                if (this.k == null) {
                    Drawable drawable = r98Var.getContext().getResources().getDrawable(2131232258);
                    this.k = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                this.k.setBounds((int) loa.x(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) loa.x(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()), (int) c50.B(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) c50.B(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()));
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
                this.j.setStrokeWidth(pm.M(2.0f));
                this.i.rewind();
                float Y1 = pm.Y1(e, pm.M(5.0f), pm.M(4.0f));
                this.i.moveTo(rectF.centerX() - Y1, rectF.centerY() - Y1);
                this.i.lineTo(rectF.centerX() + Y1, rectF.centerY() + Y1);
                this.i.moveTo(rectF.centerX() + Y1, rectF.centerY() - Y1);
                this.i.lineTo(rectF.centerX() - Y1, rectF.centerY() + Y1);
                canvas.drawPath(this.i, this.j);
            }
        }
        canvas.restore();
    }

    public final void b(wf7 wf7Var) {
        boolean a;
        int e;
        int[] iArr;
        boolean z;
        r98 r98Var = this.r;
        wue wueVar = r98Var.a;
        if (wf7Var == null) {
            return;
        }
        int[] iArr2 = wf7Var.g;
        int[] iArr3 = wf7Var.h;
        if (wueVar == null) {
            a = ave.I.o();
        } else {
            a = wueVar.a();
        }
        byte b = r98Var.c;
        Paint paint = this.b;
        Paint paint2 = this.a;
        boolean z2 = true;
        if (b == 1) {
            if (a && wf7Var.g() != wf7Var.f() && wf7Var.i() == wf7Var.f()) {
                paint2.setColor(wf7Var.e(1, wueVar));
                paint.setColor(wf7Var.e(0, wueVar));
            } else {
                paint2.setColor(wf7Var.e(0, wueVar));
                paint.setColor(wf7Var.e(1, wueVar));
            }
            this.c.setColor(wf7Var.e(2, wueVar));
            int h = wf7Var.h(a);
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
            int j = wf7Var.j(a);
            if (a) {
                iArr2 = iArr3;
            }
            if (j == iArr2[0]) {
                z2 = false;
            }
            this.g = z2;
            return;
        }
        paint2.setColor(wf7Var.e(0, wueVar));
        if (wf7Var.o(a)) {
            e = wf7Var.e(1, wueVar);
        } else {
            e = wf7Var.e(0, wueVar);
        }
        paint.setColor(e);
        this.f = wf7Var.o(a);
        this.g = false;
    }
}
