package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
public final class ki1 extends View {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    private final Path e;
    private final Path f;
    public boolean h;
    public boolean n;
    public final a61 r;
    public boolean s;
    public final un w;
    public final li1 x;

    public ki1(li1 li1Var, Activity activity) {
        super(activity);
        this.x = li1Var;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new Path();
        this.f = new Path();
        this.r = new a61(this);
        this.w = new un(this, 0L, 320L, t43.h);
        paint.setStyle(Paint.Style.STROKE);
    }

    public final void a(wf7 wf7Var) {
        boolean o;
        boolean z;
        wue wueVar = this.x.a;
        if (wueVar != null) {
            o = wueVar.a();
        } else {
            o = ave.I.o();
        }
        boolean z2 = false;
        Paint paint = this.c;
        Paint paint2 = this.b;
        if (o && wf7Var.g() != wf7Var.f() && wf7Var.i() == wf7Var.f()) {
            paint2.setColor(wf7Var.e(1, wueVar));
            paint.setColor(wf7Var.e(0, wueVar));
        } else {
            paint2.setColor(wf7Var.e(0, wueVar));
            paint.setColor(wf7Var.e(1, wueVar));
        }
        this.d.setColor(wf7Var.e(2, wueVar));
        if (wf7Var.g() != wf7Var.f()) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        if (wf7Var.i() != wf7Var.f()) {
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
            RectF rectF = pm.P;
            rectF.set((getMeasuredWidth() - pm.M(12.4f)) / 2.0f, (getMeasuredHeight() - pm.M(12.4f)) / 2.0f, (pm.M(12.4f) + getMeasuredWidth()) / 2.0f, (pm.M(12.4f) + getMeasuredHeight()) / 2.0f);
            canvas.rotate(45.0f, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
            canvas.drawRoundRect(rectF, pm.M(2.33f), pm.M(2.33f), this.d);
            canvas.restore();
        }
        float e = this.w.e(this.s);
        if (e > 0.0f) {
            float O = pm.O(2.0f);
            Paint paint = this.a;
            paint.setStrokeWidth(O);
            canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, pm.V1((paint.getStrokeWidth() * 0.5f) + pm.M(20.0f), pm.M(20.0f) - (paint.getStrokeWidth() * 2.0f), e), paint);
        }
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(pm.M(56.0f), pm.M(56.0f));
        this.e.rewind();
        this.e.addCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, pm.M(20.0f), Path.Direction.CW);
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
