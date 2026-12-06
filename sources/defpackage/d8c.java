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
public final class d8c extends FrameLayout {
    public final gf0 a;
    public final Paint b;
    public final RectF c;
    public final zm d;
    public c8c e;
    public String f;
    public jm h;
    public int n;
    public boolean r;
    public final f8c s;

    public d8c(f8c f8cVar, Context context) {
        super(context);
        this.s = f8cVar;
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new zm(this, 0L, 260L, n63.h);
        setWillNotDraw(false);
        b7f.a(this);
        gf0 gf0Var = new gf0(context);
        this.a = gf0Var;
        addView(gf0Var, n0f.d(20, 20.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d8c.a(boolean):void");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        f8c f8cVar = this.s;
        TextPaint textPaint = f8cVar.l0;
        nvb nvbVar = f8cVar.e;
        if (this.r) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.d.e(false, f);
        int w0 = svb.w0(svb.rk, nvbVar);
        float width = getWidth() - ul.M(3.0f);
        int height = getHeight();
        RectF rectF = this.c;
        rectF.set(ul.M(3.0f), (getHeight() - ul.M(28.0f)) / 2.0f, width, (ul.M(28.0f) + height) / 2.0f);
        int f2 = qo2.f(e, svb.w0(svb.O5, nvbVar), w0);
        Paint paint = this.b;
        paint.setColor(f2);
        canvas.drawRoundRect(rectF, ul.M(10.0f), ul.M(10.0f), paint);
        int f3 = qo2.f(e, svb.w0(svb.G6, nvbVar), svb.w0(svb.uk, nvbVar));
        jm jmVar = this.h;
        if (jmVar != null && this.n != f3) {
            this.n = f3;
            jmVar.setColorFilter(new PorterDuffColorFilter(f3, PorterDuff.Mode.SRC_IN));
            this.a.invalidate();
        }
        if (this.f != null) {
            textPaint.setColor(f3);
            canvas.drawText(this.f, ul.M(15.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        if (this.f == null) {
            M = ul.M(44.0f);
        } else {
            M = ul.M(15.0f) + ul.M(15.0f) + ((int) Math.ceil(this.s.l0.measureText(this.f)));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), i2);
    }
}
