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
public final class uac extends FrameLayout {
    public final mf0 a;
    public final Paint b;
    public final RectF c;
    public final gn d;
    public tac e;
    public String f;
    public qm h;
    public int n;
    public boolean r;
    public final wac s;

    public uac(wac wacVar, Context context) {
        super(context);
        this.s = wacVar;
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new gn(this, 0L, 260L, f73.h);
        setWillNotDraw(false);
        v9f.a(this);
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        addView(mf0Var, l3f.d(20, 20.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uac.a(boolean):void");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        wac wacVar = this.s;
        TextPaint textPaint = wacVar.l0;
        cyb cybVar = wacVar.e;
        if (this.r) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.d.e(false, f);
        int u0 = gyb.u0(gyb.lk, cybVar);
        float width = getWidth() - bm.M(3.0f);
        int height = getHeight();
        RectF rectF = this.c;
        rectF.set(bm.M(3.0f), (getHeight() - bm.M(28.0f)) / 2.0f, width, (bm.M(28.0f) + height) / 2.0f);
        int f2 = hp2.f(e, gyb.u0(gyb.I5, cybVar), u0);
        Paint paint = this.b;
        paint.setColor(f2);
        canvas.drawRoundRect(rectF, bm.M(10.0f), bm.M(10.0f), paint);
        int f3 = hp2.f(e, gyb.u0(gyb.A6, cybVar), gyb.u0(gyb.ok, cybVar));
        qm qmVar = this.h;
        if (qmVar != null && this.n != f3) {
            this.n = f3;
            qmVar.setColorFilter(new PorterDuffColorFilter(f3, PorterDuff.Mode.SRC_IN));
            this.a.invalidate();
        }
        if (this.f != null) {
            textPaint.setColor(f3);
            canvas.drawText(this.f, bm.M(15.0f), rectF.centerY() - ((textPaint.ascent() + textPaint.descent()) / 2.0f), textPaint);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int M;
        if (this.f == null) {
            M = bm.M(44.0f);
        } else {
            M = bm.M(15.0f) + bm.M(15.0f) + ((int) Math.ceil(this.s.l0.measureText(this.f)));
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(M, 1073741824), i2);
    }
}
