package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class nb8 {
    public boolean f;
    public boolean g;
    public boolean h;
    private Path i;
    public Paint j;
    public Drawable k;
    public final e61 l;
    public boolean m;
    public final fn n;
    public int o;
    public final ob8 r;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final Paint c = new Paint(1);
    private final Path d = new Path();
    private final Path e = new Path();
    public final RectF p = new RectF();
    public final RectF q = new RectF();

    public nb8(ob8 ob8Var) {
        this.r = ob8Var;
        this.l = new e61(ob8Var);
        this.n = new fn(ob8Var, 0L, 320L, r63.h);
    }

    public final void a(Canvas canvas) {
        ob8 ob8Var = this.r;
        Paint paint = ob8Var.b;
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
            RectF rectF2 = am.P;
            float width = (rectF.width() * 0.315f) / 2.0f;
            rectF2.set(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width);
            canvas.rotate(45.0f, rectF.centerX(), rectF.centerY());
            canvas.drawRoundRect(rectF2, am.M(2.33f), am.M(2.33f), this.c);
            canvas.restore();
        }
        float d = this.n.d(this.m);
        if (d > 0.0f) {
            paint.setStrokeWidth(am.O(2.0f));
            paint.setColor(jwb.w0(jwb.d6, ob8Var.a));
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), (am.U1(0.5f, -2.0f, d) * paint.getStrokeWidth()) + Math.min(rectF.height() / 2.0f, rectF.width() / 2.0f), paint);
        }
        if (this.h) {
            if (ob8Var.e) {
                if (this.k == null) {
                    Drawable drawable = ob8Var.getContext().getResources().getDrawable(2131232253);
                    this.k = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                this.k.setBounds((int) gp9.x(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) gp9.x(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()), (int) j10.B(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) j10.B(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()));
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
                this.j.setStrokeWidth(am.M(2.0f));
                this.i.rewind();
                float X1 = am.X1(d, am.M(5.0f), am.M(4.0f));
                this.i.moveTo(rectF.centerX() - X1, rectF.centerY() - X1);
                this.i.lineTo(rectF.centerX() + X1, rectF.centerY() + X1);
                this.i.moveTo(rectF.centerX() + X1, rectF.centerY() - X1);
                this.i.lineTo(rectF.centerX() - X1, rectF.centerY() + X1);
                canvas.drawPath(this.i, this.j);
            }
        }
        canvas.restore();
    }

    public final void b(ai7 ai7Var) {
        boolean b;
        int e;
        int[] iArr;
        boolean z;
        ob8 ob8Var = this.r;
        ewb ewbVar = ob8Var.a;
        if (ai7Var == null) {
            return;
        }
        int[] iArr2 = ai7Var.g;
        int[] iArr3 = ai7Var.h;
        if (ewbVar == null) {
            b = jwb.I.o();
        } else {
            b = ewbVar.b();
        }
        byte b2 = ob8Var.c;
        Paint paint = this.b;
        Paint paint2 = this.a;
        boolean z2 = true;
        if (b2 == 1) {
            if (b && ai7Var.g() != ai7Var.f() && ai7Var.i() == ai7Var.f()) {
                paint2.setColor(ai7Var.e(1, ewbVar));
                paint.setColor(ai7Var.e(0, ewbVar));
            } else {
                paint2.setColor(ai7Var.e(0, ewbVar));
                paint.setColor(ai7Var.e(1, ewbVar));
            }
            this.c.setColor(ai7Var.e(2, ewbVar));
            int h = ai7Var.h(b);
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
            int j = ai7Var.j(b);
            if (b) {
                iArr2 = iArr3;
            }
            if (j == iArr2[0]) {
                z2 = false;
            }
            this.g = z2;
            return;
        }
        paint2.setColor(ai7Var.e(0, ewbVar));
        if (ai7Var.o(b)) {
            e = ai7Var.e(1, ewbVar);
        } else {
            e = ai7Var.e(0, ewbVar);
        }
        paint.setColor(e);
        this.f = ai7Var.o(b);
        this.g = false;
    }
}
