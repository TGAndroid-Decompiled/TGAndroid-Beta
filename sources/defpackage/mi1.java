package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
public final class mi1 extends View {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    private final Path e;
    private final Path f;
    public boolean h;
    public boolean n;
    public final v51 r;
    public boolean s;
    public final mn w;
    public final ni1 x;

    public mi1(ni1 ni1Var, Activity activity) {
        super(activity);
        this.x = ni1Var;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new Path();
        this.f = new Path();
        this.r = new v51(this);
        this.w = new mn(this, 0L, 320L, r53.h);
        paint.setStyle(Paint.Style.STROKE);
    }

    public final void a(oe7 oe7Var) {
        boolean o;
        boolean z;
        wqb wqbVar = this.x.a;
        if (wqbVar != null) {
            o = wqbVar.a();
        } else {
            o = brb.I.o();
        }
        boolean z2 = false;
        Paint paint = this.c;
        Paint paint2 = this.b;
        if (o && oe7Var.g() != oe7Var.f() && oe7Var.i() == oe7Var.f()) {
            paint2.setColor(oe7Var.e(1, wqbVar));
            paint.setColor(oe7Var.e(0, wqbVar));
        } else {
            paint2.setColor(oe7Var.e(0, wqbVar));
            paint.setColor(oe7Var.e(1, wqbVar));
        }
        this.d.setColor(oe7Var.e(2, wqbVar));
        if (oe7Var.g() != oe7Var.f()) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        if (oe7Var.i() != oe7Var.f()) {
            z2 = true;
        }
        this.n = z2;
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        float a = this.r.a(0.05f);
        canvas.scale(a, a, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        canvas.save();
        canvas.clipPath(this.e);
        canvas.drawPaint(this.b);
        if (this.h) {
            canvas.drawPath(this.f, this.c);
        }
        canvas.restore();
        if (this.n) {
            canvas.save();
            RectF rectF = hm.P;
            rectF.set((getMeasuredWidth() - hm.L(12.4f)) / 2.0f, (getMeasuredHeight() - hm.L(12.4f)) / 2.0f, (hm.L(12.4f) + getMeasuredWidth()) / 2.0f, (hm.L(12.4f) + getMeasuredHeight()) / 2.0f);
            canvas.rotate(45.0f, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
            canvas.drawRoundRect(rectF, hm.L(2.33f), hm.L(2.33f), this.d);
            canvas.restore();
        }
        float d = this.w.d(this.s);
        if (d > 0.0f) {
            float N = hm.N(2.0f);
            Paint paint = this.a;
            paint.setStrokeWidth(N);
            canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, hm.R1((paint.getStrokeWidth() * 0.5f) + hm.L(20.0f), hm.L(20.0f) - (paint.getStrokeWidth() * 2.0f), d), paint);
        }
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(hm.L(56.0f), hm.L(56.0f));
        this.e.rewind();
        this.e.addCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, hm.L(20.0f), Path.Direction.CW);
        this.f.rewind();
        this.f.moveTo(getMeasuredWidth(), 0.0f);
        this.f.lineTo(getMeasuredWidth(), getMeasuredHeight());
        this.f.lineTo(0.0f, getMeasuredHeight());
        this.f.close();
    }

    @Override
    public final void setBackgroundColor(int i) {
        this.a.setColor(i);
    }

    @Override
    public final void setPressed(boolean z) {
        super.setPressed(z);
        this.r.c(z);
    }
}
