package defpackage;

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
public final class vi1 extends View {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Paint d;
    private final Path e;
    private final Path f;
    public boolean h;
    public boolean n;
    public final e61 r;
    public boolean s;
    public final fn w;
    public final wi1 x;

    public vi1(wi1 wi1Var, Activity activity) {
        super(activity);
        this.x = wi1Var;
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = new Path();
        this.f = new Path();
        this.r = new e61(this);
        this.w = new fn(this, 0L, 320L, r63.h);
        paint.setStyle(Paint.Style.STROKE);
    }

    public final void a(ai7 ai7Var) {
        boolean o;
        boolean z;
        ewb ewbVar = this.x.a;
        if (ewbVar != null) {
            o = ewbVar.b();
        } else {
            o = jwb.I.o();
        }
        boolean z2 = false;
        Paint paint = this.c;
        Paint paint2 = this.b;
        if (o && ai7Var.g() != ai7Var.f() && ai7Var.i() == ai7Var.f()) {
            paint2.setColor(ai7Var.e(1, ewbVar));
            paint.setColor(ai7Var.e(0, ewbVar));
        } else {
            paint2.setColor(ai7Var.e(0, ewbVar));
            paint.setColor(ai7Var.e(1, ewbVar));
        }
        this.d.setColor(ai7Var.e(2, ewbVar));
        if (ai7Var.g() != ai7Var.f()) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        if (ai7Var.i() != ai7Var.f()) {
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
            RectF rectF = am.P;
            rectF.set((getMeasuredWidth() - am.M(12.4f)) / 2.0f, (getMeasuredHeight() - am.M(12.4f)) / 2.0f, (am.M(12.4f) + getMeasuredWidth()) / 2.0f, (am.M(12.4f) + getMeasuredHeight()) / 2.0f);
            canvas.rotate(45.0f, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
            canvas.drawRoundRect(rectF, am.M(2.33f), am.M(2.33f), this.d);
            canvas.restore();
        }
        float d = this.w.d(this.s);
        if (d > 0.0f) {
            float O = am.O(2.0f);
            Paint paint = this.a;
            paint.setStrokeWidth(O);
            canvas.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, am.U1((paint.getStrokeWidth() * 0.5f) + am.M(20.0f), am.M(20.0f) - (paint.getStrokeWidth() * 2.0f), d), paint);
        }
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(am.M(56.0f), am.M(56.0f));
        this.e.rewind();
        this.e.addCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, am.M(20.0f), Path.Direction.CW);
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
