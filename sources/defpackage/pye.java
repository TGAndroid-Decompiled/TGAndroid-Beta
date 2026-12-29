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
public final class pye extends FrameLayout {
    public final cg0 a;
    public final Paint b;
    public final RectF c;
    public final sn d;
    public oye e;
    public String f;
    public cn h;
    public int n;
    public boolean r;
    public final rye s;

    public pye(rye ryeVar, Context context) {
        super(context);
        this.s = ryeVar;
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new sn(this, 0L, 260L, i63.h);
        setWillNotDraw(false);
        u0i.a(this);
        cg0 cg0Var = new cg0(context);
        this.a = cg0Var;
        addView(cg0Var, euh.d(20, 20.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pye.a(boolean):void");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        rye ryeVar = this.s;
        TextPaint textPaint = ryeVar.o0;
        ule uleVar = ryeVar.e;
        if (this.r) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f2 = this.d.f(false, f);
        int u0 = yle.u0(yle.lk, uleVar);
        float width = getWidth() - nm.M(3.0f);
        int height = getHeight();
        RectF rectF = this.c;
        rectF.set(nm.M(3.0f), (getHeight() - nm.M(28.0f)) / 2.0f, width, (nm.M(28.0f) + height) / 2.0f);
        int f3 = so2.f(f2, yle.u0(yle.I5, uleVar), u0);
        Paint paint = this.b;
        paint.setColor(f3);
        canvas.drawRoundRect(rectF, nm.M(10.0f), nm.M(10.0f), paint);
        int f4 = so2.f(f2, yle.u0(yle.A6, uleVar), yle.u0(yle.ok, uleVar));
        cn cnVar = this.h;
        if (cnVar != null && this.n != f4) {
            this.n = f4;
            cnVar.setColorFilter(new PorterDuffColorFilter(f4, PorterDuff.Mode.SRC_IN));
            this.a.invalidate();
        }
        if (this.f != null) {
            textPaint.setColor(f4);
            canvas.drawText(this.f, nm.M(15.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        if (this.f == null) {
            M = nm.M(44.0f);
        } else {
            M = nm.M(15.0f) + nm.M(15.0f) + ((int) Math.ceil(this.s.o0.measureText(this.f)));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), i2);
    }
}
