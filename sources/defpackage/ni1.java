package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
public final class ni1 extends View {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    private final Path e;
    private final Path f;
    public boolean h;
    public boolean n;
    public final t51 r;
    public boolean s;
    public final tm w;
    public final oi1 x;

    public ni1(oi1 oi1Var, Activity activity) {
        super(activity);
        this.x = oi1Var;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new Path();
        this.f = new Path();
        this.r = new t51(this);
        this.w = new tm(this, 0L, 320L, j63.h);
        paint.setStyle(Paint.Style.STROKE);
    }

    public final void a(og7 og7Var) {
        boolean o;
        boolean z;
        rtb rtbVar = this.x.a;
        if (rtbVar != null) {
            o = rtbVar.b();
        } else {
            o = wtb.I.o();
        }
        boolean z2 = false;
        Paint paint = this.c;
        Paint paint2 = this.b;
        if (o && og7Var.g() != og7Var.f() && og7Var.i() == og7Var.f()) {
            paint2.setColor(og7Var.e(1, rtbVar));
            paint.setColor(og7Var.e(0, rtbVar));
        } else {
            paint2.setColor(og7Var.e(0, rtbVar));
            paint.setColor(og7Var.e(1, rtbVar));
        }
        this.d.setColor(og7Var.e(2, rtbVar));
        if (og7Var.g() != og7Var.f()) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        if (og7Var.i() != og7Var.f()) {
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
            RectF rectF = ol.P;
            rectF.set((getMeasuredWidth() - ol.M(12.4f)) / 2.0f, (getMeasuredHeight() - ol.M(12.4f)) / 2.0f, (ol.M(12.4f) + getMeasuredWidth()) / 2.0f, (ol.M(12.4f) + getMeasuredHeight()) / 2.0f);
            canvas.rotate(45.0f, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
            canvas.drawRoundRect(rectF, ol.M(2.33f), ol.M(2.33f), this.d);
            canvas.restore();
        }
        float d = this.w.d(this.s);
        if (d > 0.0f) {
            float O = ol.O(2.0f);
            Paint paint = this.a;
            paint.setStrokeWidth(O);
            canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, ol.S1((paint.getStrokeWidth() * 0.5f) + ol.M(20.0f), ol.M(20.0f) - (paint.getStrokeWidth() * 2.0f), d), paint);
        }
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(ol.M(56.0f), ol.M(56.0f));
        this.e.rewind();
        this.e.addCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, ol.M(20.0f), Path.Direction.CW);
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
