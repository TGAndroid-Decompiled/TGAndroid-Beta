package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class pn0 extends View {
    public final zn a;
    public float b;
    public ValueAnimator c;
    public int d;
    public final Paint e;

    public pn0(Context context) {
        super(context);
        this.b = 1.0f;
        zn znVar = new zn(false, false, true);
        this.a = znVar;
        znVar.n(0.3f, 250L, n63.h);
        znVar.setCallback(this);
        znVar.w(ul.M(11.5f));
        znVar.x(ul.o());
        znVar.u(-1);
        znVar.t("", true, true);
        znVar.b = 17;
        Paint paint = new Paint(1);
        this.e = paint;
        paint.setColor(-6915073);
        setVisibility(8);
    }

    public final void a(int i, boolean z) {
        if (!ro0.k()) {
            i = 0;
        }
        if (i > 0) {
            setVisibility(0);
        }
        zn znVar = this.a;
        if (z) {
            znVar.a();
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
                f10.o(2.0f, this.c);
                this.c.setDuration(200L);
                this.c.start();
            }
        }
        this.d = i;
        int length = znVar.i.length();
        znVar.t("x" + i, z, true);
        int length2 = znVar.i.length();
        invalidate();
        if (length != length2) {
            requestLayout();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(ul.M(3.0f), ul.M(3.0f));
        Rect rect = ul.Q;
        int M = ul.M(8.0f);
        zn znVar = this.a;
        rect.set(0, 0, M + ((int) znVar.c()), ul.M(20.0f));
        RectF rectF = ul.P;
        rectF.set(rect);
        if (this.b != 1.0f) {
            canvas.save();
            float f = this.b;
            canvas.scale(f, f, rect.centerX(), rect.centerY());
        }
        canvas.drawRoundRect(rectF, ul.M(10.0f), ul.M(10.0f), this.e);
        rect.set(0, 0, (int) rectF.width(), ul.M(19.0f));
        znVar.setBounds(rect);
        znVar.draw(canvas);
        if (this.b != 1.0f) {
            canvas.restore();
        }
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) (this.a.e() + ul.M(15.0f)), 1073741824), View.MeasureSpec.makeMeasureSpec(ul.M(26.0f), 1073741824));
    }
}
