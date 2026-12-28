package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class oc8 {
    public boolean f;
    public boolean g;
    public boolean h;
    private Path i;
    public Paint j;
    public Drawable k;
    public final l61 l;
    public boolean m;
    public final sn n;
    public int o;
    public final pc8 r;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final Paint c = new Paint(1);
    private final Path d = new Path();
    private final Path e = new Path();
    public final RectF p = new RectF();
    public final RectF q = new RectF();

    public oc8(pc8 pc8Var) {
        this.r = pc8Var;
        this.l = new l61(pc8Var);
        this.n = new sn(pc8Var, 0L, 320L, h63.h);
    }

    public final void a(Canvas canvas) {
        pc8 pc8Var = this.r;
        Paint paint = pc8Var.b;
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
            paint.setColor(aje.u0(aje.X5, pc8Var.a));
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), (nm.V1(0.5f, -2.0f, e) * paint.getStrokeWidth()) + Math.min(rectF.height() / 2.0f, rectF.width() / 2.0f), paint);
        }
        if (this.h) {
            if (pc8Var.e) {
                if (this.k == null) {
                    Drawable drawable = pc8Var.getContext().getResources().getDrawable(2131232258);
                    this.k = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                this.k.setBounds((int) emb.x(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) emb.x(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()), (int) h50.B(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) h50.B(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()));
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

    public final void b(xi7 xi7Var) {
        boolean a;
        int e;
        int[] iArr;
        boolean z;
        pc8 pc8Var = this.r;
        wie wieVar = pc8Var.a;
        if (xi7Var == null) {
            return;
        }
        int[] iArr2 = xi7Var.g;
        int[] iArr3 = xi7Var.h;
        if (wieVar == null) {
            a = aje.I.o();
        } else {
            a = wieVar.a();
        }
        byte b = pc8Var.c;
        Paint paint = this.b;
        Paint paint2 = this.a;
        boolean z2 = true;
        if (b == 1) {
            if (a && xi7Var.g() != xi7Var.f() && xi7Var.i() == xi7Var.f()) {
                paint2.setColor(xi7Var.e(1, wieVar));
                paint.setColor(xi7Var.e(0, wieVar));
            } else {
                paint2.setColor(xi7Var.e(0, wieVar));
                paint.setColor(xi7Var.e(1, wieVar));
            }
            this.c.setColor(xi7Var.e(2, wieVar));
            int h = xi7Var.h(a);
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
            int j = xi7Var.j(a);
            if (a) {
                iArr2 = iArr3;
            }
            if (j == iArr2[0]) {
                z2 = false;
            }
            this.g = z2;
            return;
        }
        paint2.setColor(xi7Var.e(0, wieVar));
        if (xi7Var.o(a)) {
            e = xi7Var.e(1, wieVar);
        } else {
            e = xi7Var.e(0, wieVar);
        }
        paint.setColor(e);
        this.f = xi7Var.o(a);
        this.g = false;
    }
}
