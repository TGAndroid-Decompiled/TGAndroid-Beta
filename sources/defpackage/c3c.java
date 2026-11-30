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
public final class c3c extends FrameLayout {
    public final de0 a;
    public final Paint b;
    public final RectF c;
    public final lm d;
    public b3c e;
    public String f;
    public vl h;
    public int n;
    public boolean r;
    public final e3c s;

    public c3c(e3c e3cVar, Context context) {
        super(context);
        this.s = e3cVar;
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new lm(this, 0L, 260L, t43.h);
        setWillNotDraw(false);
        g1f.a(this);
        de0 de0Var = new de0(context);
        this.a = de0Var;
        addView(de0Var, que.d(20, 20.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c3c.a(boolean):void");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        e3c e3cVar = this.s;
        TextPaint textPaint = e3cVar.l0;
        kqb kqbVar = e3cVar.e;
        if (this.r) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.d.e(false, f);
        int v0 = pqb.v0(pqb.tk, kqbVar);
        float width = getWidth() - gl.M(3.0f);
        int height = getHeight();
        RectF rectF = this.c;
        rectF.set(gl.M(3.0f), (getHeight() - gl.M(28.0f)) / 2.0f, width, (gl.M(28.0f) + height) / 2.0f);
        int f2 = en2.f(e, pqb.v0(pqb.O5, kqbVar), v0);
        Paint paint = this.b;
        paint.setColor(f2);
        canvas.drawRoundRect(rectF, gl.M(10.0f), gl.M(10.0f), paint);
        int f3 = en2.f(e, pqb.v0(pqb.G6, kqbVar), pqb.v0(pqb.wk, kqbVar));
        vl vlVar = this.h;
        if (vlVar != null && this.n != f3) {
            this.n = f3;
            vlVar.setColorFilter(new PorterDuffColorFilter(f3, PorterDuff.Mode.SRC_IN));
            this.a.invalidate();
        }
        if (this.f != null) {
            textPaint.setColor(f3);
            canvas.drawText(this.f, gl.M(15.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        if (this.f == null) {
            M = gl.M(44.0f);
        } else {
            M = gl.M(15.0f) + gl.M(15.0f) + ((int) Math.ceil(this.s.l0.measureText(this.f)));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), i2);
    }
}
