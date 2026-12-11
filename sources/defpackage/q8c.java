package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.View;
import android.widget.FrameLayout;
public final class q8c extends FrameLayout {
    public final lf0 a;
    public final Paint b;
    public final RectF c;
    public final fn d;
    public p8c e;
    public String f;
    public pm h;
    public int n;
    public boolean r;
    public final s8c s;

    public q8c(s8c s8cVar, Context context) {
        super(context);
        this.s = s8cVar;
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new fn(this, 0L, 260L, r63.h);
        setWillNotDraw(false);
        n7f.a(this);
        lf0 lf0Var = new lf0(context);
        this.a = lf0Var;
        addView(lf0Var, b1f.d(20, 20.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q8c.a(boolean):void");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        s8c s8cVar = this.s;
        TextPaint textPaint = s8cVar.l0;
        ewb ewbVar = s8cVar.e;
        if (this.r) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.d.e(false, f);
        int w0 = jwb.w0(jwb.rk, ewbVar);
        float width = getWidth() - am.M(3.0f);
        int height = getHeight();
        RectF rectF = this.c;
        rectF.set(am.M(3.0f), (getHeight() - am.M(28.0f)) / 2.0f, width, (am.M(28.0f) + height) / 2.0f);
        int f2 = vo2.f(e, jwb.w0(jwb.O5, ewbVar), w0);
        Paint paint = this.b;
        paint.setColor(f2);
        canvas.drawRoundRect(rectF, am.M(10.0f), am.M(10.0f), paint);
        int f3 = vo2.f(e, jwb.w0(jwb.G6, ewbVar), jwb.w0(jwb.uk, ewbVar));
        pm pmVar = this.h;
        if (pmVar != null && this.n != f3) {
            this.n = f3;
            pmVar.setColorFilter(new PorterDuffColorFilter(f3, PorterDuff.Mode.SRC_IN));
            this.a.invalidate();
        }
        if (this.f != null) {
            textPaint.setColor(f3);
            canvas.drawText(this.f, am.M(15.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        if (this.f == null) {
            M = am.M(44.0f);
        } else {
            M = am.M(15.0f) + am.M(15.0f) + ((int) Math.ceil(this.s.l0.measureText(this.f)));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), i2);
    }
}
