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
public final class l4e extends FrameLayout {
    public final vg0 a;
    public final Paint b;
    public final RectF c;
    public final go d;
    public k4e e;
    public String f;
    public pn h;
    public int n;
    public boolean r;
    public final n4e s;

    public l4e(n4e n4eVar, Context context) {
        super(context);
        this.s = n4eVar;
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new go(this, 0L, 260L, d93.h);
        setWillNotDraw(false);
        m6h.a(this);
        vg0 vg0Var = new vg0(context);
        this.a = vg0Var;
        addView(vg0Var, tzg.d(20, 20.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l4e.a(boolean):void");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        n4e n4eVar = this.s;
        TextPaint textPaint = n4eVar.o0;
        krd krdVar = n4eVar.e;
        if (this.r) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f2 = this.d.f(false, f);
        int u0 = ord.u0(ord.lk, krdVar);
        float width = getWidth() - an.M(3.0f);
        int height = getHeight();
        RectF rectF = this.c;
        rectF.set(an.M(3.0f), (getHeight() - an.M(28.0f)) / 2.0f, width, (an.M(28.0f) + height) / 2.0f);
        int f3 = gr2.f(f2, ord.u0(ord.I5, krdVar), u0);
        Paint paint = this.b;
        paint.setColor(f3);
        canvas.drawRoundRect(rectF, an.M(10.0f), an.M(10.0f), paint);
        int f4 = gr2.f(f2, ord.u0(ord.A6, krdVar), ord.u0(ord.ok, krdVar));
        pn pnVar = this.h;
        if (pnVar != null && this.n != f4) {
            this.n = f4;
            pnVar.setColorFilter(new PorterDuffColorFilter(f4, PorterDuff.Mode.SRC_IN));
            this.a.invalidate();
        }
        if (this.f != null) {
            textPaint.setColor(f4);
            canvas.drawText(this.f, an.M(15.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        if (this.f == null) {
            M = an.M(44.0f);
        } else {
            M = an.M(15.0f) + an.M(15.0f) + ((int) Math.ceil(this.s.o0.measureText(this.f)));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), i2);
    }
}
