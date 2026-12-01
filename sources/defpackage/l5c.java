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
public final class l5c extends FrameLayout {
    public final ne0 a;
    public final Paint b;
    public final RectF c;
    public final lm d;
    public k5c e;
    public String f;
    public vl h;
    public int n;
    public boolean r;
    public final n5c s;

    public l5c(n5c n5cVar, Context context) {
        super(context);
        this.s = n5cVar;
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new lm(this, 0L, 260L, q53.h);
        setWillNotDraw(false);
        c4f.a(this);
        ne0 ne0Var = new ne0(context);
        this.a = ne0Var;
        addView(ne0Var, rxe.d(20, 20.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l5c.a(boolean):void");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        n5c n5cVar = this.s;
        TextPaint textPaint = n5cVar.l0;
        vsb vsbVar = n5cVar.e;
        if (this.r) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.d.e(false, f);
        int v0 = zsb.v0(zsb.tk, vsbVar);
        float width = getWidth() - gl.M(3.0f);
        int height = getHeight();
        RectF rectF = this.c;
        rectF.set(gl.M(3.0f), (getHeight() - gl.M(28.0f)) / 2.0f, width, (gl.M(28.0f) + height) / 2.0f);
        int f2 = yn2.f(e, zsb.v0(zsb.O5, vsbVar), v0);
        Paint paint = this.b;
        paint.setColor(f2);
        canvas.drawRoundRect(rectF, gl.M(10.0f), gl.M(10.0f), paint);
        int f3 = yn2.f(e, zsb.v0(zsb.G6, vsbVar), zsb.v0(zsb.wk, vsbVar));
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
