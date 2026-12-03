package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class kn0 extends View {
    public final un a;
    public float b;
    public ValueAnimator c;
    public int d;
    public final Paint e;

    public kn0(Context context) {
        super(context);
        this.b = 1.0f;
        un unVar = new un(false, false, true);
        this.a = unVar;
        unVar.n(0.3f, 250L, k63.h);
        unVar.setCallback(this);
        unVar.w(pl.M(11.5f));
        unVar.x(pl.o());
        unVar.u(-1);
        unVar.t("", true, true);
        unVar.b = 17;
        Paint paint = new Paint(1);
        this.e = paint;
        paint.setColor(-6915073);
        setVisibility(8);
    }

    public final void a(int i, boolean z) {
        if (!mo0.k()) {
            i = 0;
        }
        if (i > 0) {
            setVisibility(0);
        }
        un unVar = this.a;
        if (z) {
            unVar.a();
            if (i != this.d && i > 0) {
                ValueAnimator valueAnimator = this.c;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.c = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.c = ofFloat;
                ofFloat.addUpdateListener(new g0(this, (byte) 16));
                this.c.addListener(new h0(this, (byte) 22));
                a10.o(2.0f, this.c);
                this.c.setDuration(200L);
                this.c.start();
            }
        }
        this.d = i;
        int length = unVar.i.length();
        unVar.t("x" + i, z, true);
        int length2 = unVar.i.length();
        invalidate();
        if (length != length2) {
            requestLayout();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(pl.M(3.0f), pl.M(3.0f));
        Rect rect = pl.Q;
        int M = pl.M(8.0f);
        un unVar = this.a;
        rect.set(0, 0, M + ((int) unVar.c()), pl.M(20.0f));
        RectF rectF = pl.P;
        rectF.set(rect);
        if (this.b != 1.0f) {
            canvas.save();
            float f = this.b;
            canvas.scale(f, f, rect.centerX(), rect.centerY());
        }
        canvas.drawRoundRect(rectF, pl.M(10.0f), pl.M(10.0f), this.e);
        rect.set(0, 0, (int) rectF.width(), pl.M(19.0f));
        unVar.setBounds(rect);
        unVar.draw(canvas);
        if (this.b != 1.0f) {
            canvas.restore();
        }
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) (this.a.e() + pl.M(15.0f)), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(26.0f), 1073741824));
    }
}
