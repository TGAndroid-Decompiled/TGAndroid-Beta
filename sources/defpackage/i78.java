package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class i78 {
    public boolean f;
    public boolean g;
    public boolean h;
    private Path i;
    public Paint j;
    public Drawable k;
    public final w41 l;
    public boolean m;
    public final mm n;
    public int o;
    public final j78 r;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final Paint c = new Paint(1);
    private final Path d = new Path();
    private final Path e = new Path();
    public final RectF p = new RectF();
    public final RectF q = new RectF();

    public i78(j78 j78Var) {
        this.r = j78Var;
        this.l = new w41(j78Var);
        this.n = new mm(j78Var, 0L, 320L, v43.h);
    }

    public final void a(Canvas canvas) {
        j78 j78Var = this.r;
        Paint paint = j78Var.b;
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
            RectF rectF2 = hl.P;
            float width = (rectF.width() * 0.315f) / 2.0f;
            rectF2.set(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width);
            canvas.rotate(45.0f, rectF.centerX(), rectF.centerY());
            canvas.drawRoundRect(rectF2, hl.M(2.33f), hl.M(2.33f), this.c);
            canvas.restore();
        }
        float d = this.n.d(this.m);
        if (d > 0.0f) {
            paint.setStrokeWidth(hl.O(2.0f));
            paint.setColor(xrb.v0(xrb.d6, j78Var.a));
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), (hl.S1(0.5f, -2.0f, d) * paint.getStrokeWidth()) + Math.min(rectF.height() / 2.0f, rectF.width() / 2.0f), paint);
        }
        if (this.h) {
            if (j78Var.e) {
                if (this.k == null) {
                    Drawable drawable = j78Var.getContext().getResources().getDrawable(2131232251);
                    this.k = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                this.k.setBounds((int) jl9.x(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) jl9.x(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()), (int) b00.B(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) b00.B(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()));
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
                this.j.setStrokeWidth(hl.M(2.0f));
                this.i.rewind();
                float V1 = hl.V1(d, hl.M(5.0f), hl.M(4.0f));
                this.i.moveTo(rectF.centerX() - V1, rectF.centerY() - V1);
                this.i.lineTo(rectF.centerX() + V1, rectF.centerY() + V1);
                this.i.moveTo(rectF.centerX() + V1, rectF.centerY() - V1);
                this.i.lineTo(rectF.centerX() - V1, rectF.centerY() + V1);
                canvas.drawPath(this.i, this.j);
            }
        }
        canvas.restore();
    }

    public final void b(ue7 ue7Var) {
        boolean a;
        int e;
        int[] iArr;
        boolean z;
        j78 j78Var = this.r;
        trb trbVar = j78Var.a;
        if (ue7Var == null) {
            return;
        }
        int[] iArr2 = ue7Var.g;
        int[] iArr3 = ue7Var.h;
        if (trbVar == null) {
            a = xrb.I.o();
        } else {
            a = trbVar.a();
        }
        byte b = j78Var.c;
        Paint paint = this.b;
        Paint paint2 = this.a;
        boolean z2 = true;
        if (b == 1) {
            if (a && ue7Var.g() != ue7Var.f() && ue7Var.i() == ue7Var.f()) {
                paint2.setColor(ue7Var.e(1, trbVar));
                paint.setColor(ue7Var.e(0, trbVar));
            } else {
                paint2.setColor(ue7Var.e(0, trbVar));
                paint.setColor(ue7Var.e(1, trbVar));
            }
            this.c.setColor(ue7Var.e(2, trbVar));
            int h = ue7Var.h(a);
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
            int j = ue7Var.j(a);
            if (a) {
                iArr2 = iArr3;
            }
            if (j == iArr2[0]) {
                z2 = false;
            }
            this.g = z2;
            return;
        }
        paint2.setColor(ue7Var.e(0, trbVar));
        if (ue7Var.o(a)) {
            e = ue7Var.e(1, trbVar);
        } else {
            e = ue7Var.e(0, trbVar);
        }
        paint.setColor(e);
        this.f = ue7Var.o(a);
        this.g = false;
    }
}
