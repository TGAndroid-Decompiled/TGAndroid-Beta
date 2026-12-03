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
public final class i6c extends FrameLayout {
    public final af0 a;
    public final Paint b;
    public final RectF c;
    public final tm d;
    public h6c e;
    public String f;
    public dm h;
    public int n;
    public boolean r;
    public final k6c s;

    public i6c(k6c k6cVar, Context context) {
        super(context);
        this.s = k6cVar;
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new tm(this, 0L, 260L, j63.h);
        setWillNotDraw(false);
        d5f.a(this);
        af0 af0Var = new af0(context);
        this.a = af0Var;
        addView(af0Var, sye.d(20, 20.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i6c.a(boolean):void");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        k6c k6cVar = this.s;
        TextPaint textPaint = k6cVar.l0;
        rtb rtbVar = k6cVar.e;
        if (this.r) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.d.e(false, f);
        int v0 = wtb.v0(wtb.tk, rtbVar);
        float width = getWidth() - ol.M(3.0f);
        int height = getHeight();
        RectF rectF = this.c;
        rectF.set(ol.M(3.0f), (getHeight() - ol.M(28.0f)) / 2.0f, width, (ol.M(28.0f) + height) / 2.0f);
        int f2 = lo2.f(e, wtb.v0(wtb.O5, rtbVar), v0);
        Paint paint = this.b;
        paint.setColor(f2);
        canvas.drawRoundRect(rectF, ol.M(10.0f), ol.M(10.0f), paint);
        int f3 = lo2.f(e, wtb.v0(wtb.G6, rtbVar), wtb.v0(wtb.wk, rtbVar));
        dm dmVar = this.h;
        if (dmVar != null && this.n != f3) {
            this.n = f3;
            dmVar.setColorFilter(new PorterDuffColorFilter(f3, PorterDuff.Mode.SRC_IN));
            this.a.invalidate();
        }
        if (this.f != null) {
            textPaint.setColor(f3);
            canvas.drawText(this.f, ol.M(15.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        if (this.f == null) {
            M = ol.M(44.0f);
        } else {
            M = ol.M(15.0f) + ol.M(15.0f) + ((int) Math.ceil(this.s.l0.measureText(this.f)));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), i2);
    }
}
