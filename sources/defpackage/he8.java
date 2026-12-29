package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class he8 {
    public boolean f;
    public boolean g;
    public boolean h;
    private Path i;
    public Paint j;
    public Drawable k;
    public final m61 l;
    public boolean m;
    public final sn n;
    public int o;
    public final ie8 r;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final Paint c = new Paint(1);
    private final Path d = new Path();
    private final Path e = new Path();
    public final RectF p = new RectF();
    public final RectF q = new RectF();

    public he8(ie8 ie8Var) {
        this.r = ie8Var;
        this.l = new m61(ie8Var);
        this.n = new sn(ie8Var, 0L, 320L, i63.h);
    }

    public final void a(Canvas canvas) {
        ie8 ie8Var = this.r;
        Paint paint = ie8Var.b;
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
            RectF rectF2 = nm.P;
            float width = (rectF.width() * 0.315f) / 2.0f;
            rectF2.set(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width);
            canvas.rotate(45.0f, rectF.centerX(), rectF.centerY());
            canvas.drawRoundRect(rectF2, nm.M(2.33f), nm.M(2.33f), this.c);
            canvas.restore();
        }
        float e = this.n.e(this.m);
        if (e > 0.0f) {
            paint.setStrokeWidth(nm.O(2.0f));
            paint.setColor(yle.u0(yle.X5, ie8Var.a));
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), (nm.V1(0.5f, -2.0f, e) * paint.getStrokeWidth()) + Math.min(rectF.height() / 2.0f, rectF.width() / 2.0f), paint);
        }
        if (this.h) {
            if (ie8Var.e) {
                if (this.k == null) {
                    Drawable drawable = ie8Var.getContext().getResources().getDrawable(2131232258);
                    this.k = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                this.k.setBounds((int) mob.x(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) mob.x(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()), (int) h50.B(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) h50.B(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()));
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
                this.j.setStrokeWidth(nm.M(2.0f));
                this.i.rewind();
                float Y1 = nm.Y1(e, nm.M(5.0f), nm.M(4.0f));
                this.i.moveTo(rectF.centerX() - Y1, rectF.centerY() - Y1);
                this.i.lineTo(rectF.centerX() + Y1, rectF.centerY() + Y1);
                this.i.moveTo(rectF.centerX() + Y1, rectF.centerY() - Y1);
                this.i.lineTo(rectF.centerX() - Y1, rectF.centerY() + Y1);
                canvas.drawPath(this.i, this.j);
            }
        }
        canvas.restore();
    }

    public final void b(ck7 ck7Var) {
        boolean a;
        int e;
        int[] iArr;
        boolean z;
        ie8 ie8Var = this.r;
        ule uleVar = ie8Var.a;
        if (ck7Var == null) {
            return;
        }
        int[] iArr2 = ck7Var.g;
        int[] iArr3 = ck7Var.h;
        if (uleVar == null) {
            a = yle.I.o();
        } else {
            a = uleVar.a();
        }
        byte b = ie8Var.c;
        Paint paint = this.b;
        Paint paint2 = this.a;
        boolean z2 = true;
        if (b == 1) {
            if (a && ck7Var.g() != ck7Var.f() && ck7Var.i() == ck7Var.f()) {
                paint2.setColor(ck7Var.e(1, uleVar));
                paint.setColor(ck7Var.e(0, uleVar));
            } else {
                paint2.setColor(ck7Var.e(0, uleVar));
                paint.setColor(ck7Var.e(1, uleVar));
            }
            this.c.setColor(ck7Var.e(2, uleVar));
            int h = ck7Var.h(a);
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
            int j = ck7Var.j(a);
            if (a) {
                iArr2 = iArr3;
            }
            if (j == iArr2[0]) {
                z2 = false;
            }
            this.g = z2;
            return;
        }
        paint2.setColor(ck7Var.e(0, uleVar));
        if (ck7Var.o(a)) {
            e = ck7Var.e(1, uleVar);
        } else {
            e = ck7Var.e(0, uleVar);
        }
        paint.setColor(e);
        this.f = ck7Var.o(a);
        this.g = false;
    }
}
