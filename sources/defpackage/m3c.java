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
public final class m3c extends FrameLayout {
    public final df0 a;
    public final Paint b;
    public final RectF c;
    public final mn d;
    public l3c e;
    public String f;
    public wm h;
    public int n;
    public boolean r;
    public final o3c s;

    public m3c(o3c o3cVar, Context context) {
        super(context);
        this.s = o3cVar;
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new mn(this, 0L, 260L, r53.h);
        setWillNotDraw(false);
        s1f.a(this);
        df0 df0Var = new df0(context);
        this.a = df0Var;
        addView(df0Var, dve.d(20, 20.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m3c.a(boolean):void");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        o3c o3cVar = this.s;
        TextPaint textPaint = o3cVar.l0;
        wqb wqbVar = o3cVar.e;
        if (this.r) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.d.e(false, f);
        int v0 = brb.v0(brb.tk, wqbVar);
        float width = getWidth() - hm.L(3.0f);
        int height = getHeight();
        RectF rectF = this.c;
        rectF.set(hm.L(3.0f), (getHeight() - hm.L(28.0f)) / 2.0f, width, (hm.L(28.0f) + height) / 2.0f);
        int f2 = co2.f(e, brb.v0(brb.O5, wqbVar), v0);
        Paint paint = this.b;
        paint.setColor(f2);
        canvas.drawRoundRect(rectF, hm.L(10.0f), hm.L(10.0f), paint);
        int f3 = co2.f(e, brb.v0(brb.G6, wqbVar), brb.v0(brb.wk, wqbVar));
        wm wmVar = this.h;
        if (wmVar != null && this.n != f3) {
            this.n = f3;
            wmVar.setColorFilter(new PorterDuffColorFilter(f3, PorterDuff.Mode.SRC_IN));
            this.a.invalidate();
        }
        if (this.f != null) {
            textPaint.setColor(f3);
            canvas.drawText(this.f, hm.L(15.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int L;
        if (this.f == null) {
            L = hm.L(44.0f);
        } else {
            L = hm.L(15.0f) + hm.L(15.0f) + ((int) Math.ceil(this.s.l0.measureText(this.f)));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(L, 1073741824), i2);
    }
}
