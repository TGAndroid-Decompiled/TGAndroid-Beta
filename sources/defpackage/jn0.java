package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class jn0 extends View {
    public final tn a;
    public float b;
    public ValueAnimator c;
    public int d;
    public final Paint e;

    public jn0(Context context) {
        super(context);
        this.b = 1.0f;
        tn tnVar = new tn(false, false, true);
        this.a = tnVar;
        tnVar.n(0.3f, 250L, j63.h);
        tnVar.setCallback(this);
        tnVar.w(ol.M(11.5f));
        tnVar.x(ol.o());
        tnVar.u(-1);
        tnVar.t("", true, true);
        tnVar.b = 17;
        Paint paint = new Paint(1);
        this.e = paint;
        paint.setColor(-6915073);
        setVisibility(8);
    }

    public final void a(int i, boolean z) {
        if (!lo0.k()) {
            i = 0;
        }
        if (i > 0) {
            setVisibility(0);
        }
        tn tnVar = this.a;
        if (z) {
            tnVar.a();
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
                z00.o(2.0f, this.c);
                this.c.setDuration(200L);
                this.c.start();
            }
        }
        this.d = i;
        int length = tnVar.i.length();
        tnVar.t("x" + i, z, true);
        int length2 = tnVar.i.length();
        invalidate();
        if (length != length2) {
            requestLayout();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(ol.M(3.0f), ol.M(3.0f));
        Rect rect = ol.Q;
        int M = ol.M(8.0f);
        tn tnVar = this.a;
        rect.set(0, 0, M + ((int) tnVar.c()), ol.M(20.0f));
        RectF rectF = ol.P;
        rectF.set(rect);
        if (this.b != 1.0f) {
            canvas.save();
            float f = this.b;
            canvas.scale(f, f, rect.centerX(), rect.centerY());
        }
        canvas.drawRoundRect(rectF, ol.M(10.0f), ol.M(10.0f), this.e);
        rect.set(0, 0, (int) rectF.width(), ol.M(19.0f));
        tnVar.setBounds(rect);
        tnVar.draw(canvas);
        if (this.b != 1.0f) {
            canvas.restore();
        }
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) (this.a.e() + ol.M(15.0f)), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(26.0f), 1073741824));
    }
}
