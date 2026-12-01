package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
public final class l88 {
    public boolean f;
    public boolean g;
    public boolean h;
    private Path i;
    public Paint j;
    public Drawable k;
    public final h51 l;
    public boolean m;
    public final lm n;
    public int o;
    public final m88 r;
    public final Paint a = new Paint(1);
    public final Paint b = new Paint(1);
    public final Paint c = new Paint(1);
    private final Path d = new Path();
    private final Path e = new Path();
    public final RectF p = new RectF();
    public final RectF q = new RectF();

    public l88(m88 m88Var) {
        this.r = m88Var;
        this.l = new h51(m88Var);
        this.n = new lm(m88Var, 0L, 320L, q53.h);
    }

    public final void a(Canvas canvas) {
        m88 m88Var = this.r;
        Paint paint = m88Var.b;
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
            RectF rectF2 = gl.P;
            float width = (rectF.width() * 0.315f) / 2.0f;
            rectF2.set(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width);
            canvas.rotate(45.0f, rectF.centerX(), rectF.centerY());
            canvas.drawRoundRect(rectF2, gl.M(2.33f), gl.M(2.33f), this.c);
            canvas.restore();
        }
        float d = this.n.d(this.m);
        if (d > 0.0f) {
            paint.setStrokeWidth(gl.O(2.0f));
            paint.setColor(ctb.v0(ctb.d6, m88Var.a));
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), (gl.S1(0.5f, -2.0f, d) * paint.getStrokeWidth()) + Math.min(rectF.height() / 2.0f, rectF.width() / 2.0f), paint);
        }
        if (this.h) {
            if (m88Var.e) {
                if (this.k == null) {
                    Drawable drawable = m88Var.getContext().getResources().getDrawable(2131232251);
                    this.k = drawable;
                    drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                }
                this.k.setBounds((int) mm9.x(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) mm9.x(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()), (int) m00.B(this.k.getIntrinsicWidth(), 2.0f, 1.2f, rectF.centerX()), (int) m00.B(this.k.getIntrinsicHeight(), 2.0f, 1.2f, rectF.centerY()));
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
                this.j.setStrokeWidth(gl.M(2.0f));
                this.i.rewind();
                float V1 = gl.V1(d, gl.M(5.0f), gl.M(4.0f));
                this.i.moveTo(rectF.centerX() - V1, rectF.centerY() - V1);
                this.i.lineTo(rectF.centerX() + V1, rectF.centerY() + V1);
                this.i.moveTo(rectF.centerX() + V1, rectF.centerY() - V1);
                this.i.lineTo(rectF.centerX() - V1, rectF.centerY() + V1);
                canvas.drawPath(this.i, this.j);
            }
        }
        canvas.restore();
    }

    public final void b(vf7 vf7Var) {
        boolean b;
        int e;
        int[] iArr;
        boolean z;
        m88 m88Var = this.r;
        ysb ysbVar = m88Var.a;
        if (vf7Var == null) {
            return;
        }
        int[] iArr2 = vf7Var.g;
        int[] iArr3 = vf7Var.h;
        if (ysbVar == null) {
            b = ctb.I.o();
        } else {
            b = ysbVar.b();
        }
        byte b2 = m88Var.c;
        Paint paint = this.b;
        Paint paint2 = this.a;
        boolean z2 = true;
        if (b2 == 1) {
            if (b && vf7Var.g() != vf7Var.f() && vf7Var.i() == vf7Var.f()) {
                paint2.setColor(vf7Var.e(1, ysbVar));
                paint.setColor(vf7Var.e(0, ysbVar));
            } else {
                paint2.setColor(vf7Var.e(0, ysbVar));
                paint.setColor(vf7Var.e(1, ysbVar));
            }
            this.c.setColor(vf7Var.e(2, ysbVar));
            int h = vf7Var.h(b);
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
            int j = vf7Var.j(b);
            if (b) {
                iArr2 = iArr3;
            }
            if (j == iArr2[0]) {
                z2 = false;
            }
            this.g = z2;
            return;
        }
        paint2.setColor(vf7Var.e(0, ysbVar));
        if (vf7Var.o(b)) {
            e = vf7Var.e(1, ysbVar);
        } else {
            e = vf7Var.e(0, ysbVar);
        }
        paint.setColor(e);
        this.f = vf7Var.o(b);
        this.g = false;
    }
}
