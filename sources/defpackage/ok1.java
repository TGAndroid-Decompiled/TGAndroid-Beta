package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
public final class ok1 extends View {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    private final Path e;
    private final Path f;
    public boolean h;
    public boolean n;
    public final t71 r;
    public boolean s;
    public final io w;
    public final pk1 x;

    public ok1(pk1 pk1Var, Activity activity) {
        super(activity);
        this.x = pk1Var;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new Path();
        this.f = new Path();
        this.r = new t71(this);
        this.w = new io(this, 0L, 320L, k93.h);
        paint.setStyle(Paint.Style.STROKE);
    }

    public final void a(sp7 sp7Var) {
        boolean o;
        boolean z;
        z6c z6cVar = this.x.a;
        if (z6cVar != null) {
            o = z6cVar.a();
        } else {
            o = d7c.I.o();
        }
        boolean z2 = false;
        Paint paint = this.c;
        Paint paint2 = this.b;
        if (o && sp7Var.g() != sp7Var.f() && sp7Var.i() == sp7Var.f()) {
            paint2.setColor(sp7Var.e(1, z6cVar));
            paint.setColor(sp7Var.e(0, z6cVar));
        } else {
            paint2.setColor(sp7Var.e(0, z6cVar));
            paint.setColor(sp7Var.e(1, z6cVar));
        }
        this.d.setColor(sp7Var.e(2, z6cVar));
        if (sp7Var.g() != sp7Var.f()) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        if (sp7Var.i() != sp7Var.f()) {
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
            RectF rectF = cn.P;
            rectF.set((getMeasuredWidth() - cn.M(12.4f)) / 2.0f, (getMeasuredHeight() - cn.M(12.4f)) / 2.0f, (cn.M(12.4f) + getMeasuredWidth()) / 2.0f, (cn.M(12.4f) + getMeasuredHeight()) / 2.0f);
            canvas.rotate(45.0f, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
            canvas.drawRoundRect(rectF, cn.M(2.33f), cn.M(2.33f), this.d);
            canvas.restore();
        }
        float e = this.w.e(this.s);
        if (e > 0.0f) {
            float O = cn.O(2.0f);
            Paint paint = this.a;
            paint.setStrokeWidth(O);
            canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, cn.V1((paint.getStrokeWidth() * 0.5f) + cn.M(20.0f), cn.M(20.0f) - (paint.getStrokeWidth() * 2.0f), e), paint);
        }
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(cn.M(56.0f), cn.M(56.0f));
        this.e.rewind();
        this.e.addCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, cn.M(20.0f), Path.Direction.CW);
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
