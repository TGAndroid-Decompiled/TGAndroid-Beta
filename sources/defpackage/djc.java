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
public final class djc extends FrameLayout {
    public final xf0 a;
    public final Paint b;
    public final RectF c;
    public final hn d;
    public cjc e;
    public String f;
    public rm h;
    public int n;
    public boolean r;
    public final fjc s;

    public djc(fjc fjcVar, Context context) {
        super(context);
        this.s = fjcVar;
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new hn(this, 0L, 260L, i83.h);
        setWillNotDraw(false);
        nkf.a(this);
        xf0 xf0Var = new xf0(context);
        this.a = xf0Var;
        addView(xf0Var, zdf.d(20, 20.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.djc.a(boolean):void");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        fjc fjcVar = this.s;
        TextPaint textPaint = fjcVar.o0;
        f6c f6cVar = fjcVar.e;
        if (this.r) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.d.e(false, f);
        int u0 = j6c.u0(j6c.lk, f6cVar);
        float width = getWidth() - cm.M(3.0f);
        int height = getHeight();
        RectF rectF = this.c;
        rectF.set(cm.M(3.0f), (getHeight() - cm.M(28.0f)) / 2.0f, width, (cm.M(28.0f) + height) / 2.0f);
        int f2 = lq2.f(e, j6c.u0(j6c.I5, f6cVar), u0);
        Paint paint = this.b;
        paint.setColor(f2);
        canvas.drawRoundRect(rectF, cm.M(10.0f), cm.M(10.0f), paint);
        int f3 = lq2.f(e, j6c.u0(j6c.A6, f6cVar), j6c.u0(j6c.ok, f6cVar));
        rm rmVar = this.h;
        if (rmVar != null && this.n != f3) {
            this.n = f3;
            rmVar.setColorFilter(new PorterDuffColorFilter(f3, PorterDuff.Mode.SRC_IN));
            this.a.invalidate();
        }
        if (this.f != null) {
            textPaint.setColor(f3);
            canvas.drawText(this.f, cm.M(15.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        if (this.f == null) {
            M = cm.M(44.0f);
        } else {
            M = cm.M(15.0f) + cm.M(15.0f) + ((int) Math.ceil(this.s.o0.measureText(this.f)));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), i2);
    }
}
