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
public final class j6c extends FrameLayout {
    public final bf0 a;
    public final Paint b;
    public final RectF c;
    public final um d;
    public i6c e;
    public String f;
    public em h;
    public int n;
    public boolean r;
    public final l6c s;

    public j6c(l6c l6cVar, Context context) {
        super(context);
        this.s = l6cVar;
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new um(this, 0L, 260L, k63.h);
        setWillNotDraw(false);
        d5f.a(this);
        bf0 bf0Var = new bf0(context);
        this.a = bf0Var;
        addView(bf0Var, sye.d(20, 20.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j6c.a(boolean):void");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        l6c l6cVar = this.s;
        TextPaint textPaint = l6cVar.l0;
        stb stbVar = l6cVar.e;
        if (this.r) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.d.e(false, f);
        int v0 = wtb.v0(wtb.tk, stbVar);
        float width = getWidth() - pl.M(3.0f);
        int height = getHeight();
        RectF rectF = this.c;
        rectF.set(pl.M(3.0f), (getHeight() - pl.M(28.0f)) / 2.0f, width, (pl.M(28.0f) + height) / 2.0f);
        int f2 = mo2.f(e, wtb.v0(wtb.O5, stbVar), v0);
        Paint paint = this.b;
        paint.setColor(f2);
        canvas.drawRoundRect(rectF, pl.M(10.0f), pl.M(10.0f), paint);
        int f3 = mo2.f(e, wtb.v0(wtb.G6, stbVar), wtb.v0(wtb.wk, stbVar));
        em emVar = this.h;
        if (emVar != null && this.n != f3) {
            this.n = f3;
            emVar.setColorFilter(new PorterDuffColorFilter(f3, PorterDuff.Mode.SRC_IN));
            this.a.invalidate();
        }
        if (this.f != null) {
            textPaint.setColor(f3);
            canvas.drawText(this.f, pl.M(15.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        if (this.f == null) {
            M = pl.M(44.0f);
        } else {
            M = pl.M(15.0f) + pl.M(15.0f) + ((int) Math.ceil(this.s.l0.measureText(this.f)));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), i2);
    }
}
