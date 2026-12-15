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
public final class qac extends FrameLayout {
    public final mf0 a;
    public final Paint b;
    public final RectF c;
    public final gn d;
    public pac e;
    public String f;
    public qm h;
    public int n;
    public boolean r;
    public final sac s;

    public qac(sac sacVar, Context context) {
        super(context);
        this.s = sacVar;
        this.b = new Paint(1);
        this.c = new RectF();
        this.d = new gn(this, 0L, 260L, f73.h);
        setWillNotDraw(false);
        r9f.a(this);
        mf0 mf0Var = new mf0(context);
        this.a = mf0Var;
        addView(mf0Var, h3f.d(20, 20.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
    }

    public final void a(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qac.a(boolean):void");
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        sac sacVar = this.s;
        TextPaint textPaint = sacVar.l0;
        yxb yxbVar = sacVar.e;
        if (this.r) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float e = this.d.e(false, f);
        int u0 = cyb.u0(cyb.lk, yxbVar);
        float width = getWidth() - bm.M(3.0f);
        int height = getHeight();
        RectF rectF = this.c;
        rectF.set(bm.M(3.0f), (getHeight() - bm.M(28.0f)) / 2.0f, width, (bm.M(28.0f) + height) / 2.0f);
        int f2 = hp2.f(e, cyb.u0(cyb.I5, yxbVar), u0);
        Paint paint = this.b;
        paint.setColor(f2);
        canvas.drawRoundRect(rectF, bm.M(10.0f), bm.M(10.0f), paint);
        int f3 = hp2.f(e, cyb.u0(cyb.A6, yxbVar), cyb.u0(cyb.ok, yxbVar));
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
