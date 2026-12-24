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
public final class hlc extends FrameLayout {
    public final yg0 a;
    public final Paint b;
    public final RectF c;
    public final io d;
    public glc e;
    public String f;
    public rn h;
    public int n;
    public boolean r;
    public final jlc s;

    public hlc(jlc jlcVar, Context context) {
        super(context);
        this.s = jlcVar;
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new io(this, 0L, 260L, m93.h);
        setWillNotDraw(false);
        anf.a(this);
        yg0 yg0Var = new yg0(context);
        this.a = yg0Var;
        addView(yg0Var, mgf.d(20, 20.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hlc.a(boolean):void");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        jlc jlcVar = this.s;
        TextPaint textPaint = jlcVar.o0;
        h8c h8cVar = jlcVar.e;
        if (this.r) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f2 = this.d.f(false, f);
        int u0 = l8c.u0(l8c.lk, h8cVar);
        float width = getWidth() - cn.M(3.0f);
        int height = getHeight();
        RectF rectF = this.c;
        rectF.set(cn.M(3.0f), (getHeight() - cn.M(28.0f)) / 2.0f, width, (cn.M(28.0f) + height) / 2.0f);
        int f3 = or2.f(f2, l8c.u0(l8c.I5, h8cVar), u0);
        Paint paint = this.b;
        paint.setColor(f3);
        canvas.drawRoundRect(rectF, cn.M(10.0f), cn.M(10.0f), paint);
        int f4 = or2.f(f2, l8c.u0(l8c.A6, h8cVar), l8c.u0(l8c.ok, h8cVar));
        rn rnVar = this.h;
        if (rnVar != null && this.n != f4) {
            this.n = f4;
            rnVar.setColorFilter(new PorterDuffColorFilter(f4, PorterDuff.Mode.SRC_IN));
            this.a.invalidate();
        }
        if (this.f != null) {
            textPaint.setColor(f4);
            canvas.drawText(this.f, cn.M(15.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        if (this.f == null) {
            M = cn.M(44.0f);
        } else {
            M = cn.M(15.0f) + cn.M(15.0f) + ((int) Math.ceil(this.s.o0.measureText(this.f)));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), i2);
    }
}
