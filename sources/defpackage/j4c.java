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
public final class j4c extends FrameLayout {
    public final de0 a;
    public final Paint b;
    public final RectF c;
    public final mm d;
    public i4c e;
    public String f;
    public wl h;
    public int n;
    public boolean r;
    public final l4c s;

    public j4c(l4c l4cVar, Context context) {
        super(context);
        this.s = l4cVar;
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new mm(this, 0L, 260L, v43.h);
        setWillNotDraw(false);
        c3f.a(this);
        de0 de0Var = new de0(context);
        this.a = de0Var;
        addView(de0Var, rwe.d(20, 20.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j4c.a(boolean):void");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        l4c l4cVar = this.s;
        TextPaint textPaint = l4cVar.l0;
        trb trbVar = l4cVar.e;
        if (this.r) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.d.e(false, f);
        int v0 = xrb.v0(xrb.tk, trbVar);
        float width = getWidth() - hl.M(3.0f);
        int height = getHeight();
        RectF rectF = this.c;
        rectF.set(hl.M(3.0f), (getHeight() - hl.M(28.0f)) / 2.0f, width, (hl.M(28.0f) + height) / 2.0f);
        int f2 = fn2.f(e, xrb.v0(xrb.O5, trbVar), v0);
        Paint paint = this.b;
        paint.setColor(f2);
        canvas.drawRoundRect(rectF, hl.M(10.0f), hl.M(10.0f), paint);
        int f3 = fn2.f(e, xrb.v0(xrb.G6, trbVar), xrb.v0(xrb.wk, trbVar));
        wl wlVar = this.h;
        if (wlVar != null && this.n != f3) {
            this.n = f3;
            wlVar.setColorFilter(new PorterDuffColorFilter(f3, PorterDuff.Mode.SRC_IN));
            this.a.invalidate();
        }
        if (this.f != null) {
            textPaint.setColor(f3);
            canvas.drawText(this.f, hl.M(15.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        if (this.f == null) {
            M = hl.M(44.0f);
        } else {
            M = hl.M(15.0f) + hl.M(15.0f) + ((int) Math.ceil(this.s.l0.measureText(this.f)));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), i2);
    }
}
