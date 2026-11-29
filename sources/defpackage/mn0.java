package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class mn0 extends View {
    public final io a;
    public float b;
    public ValueAnimator c;
    public int d;
    public final Paint e;

    public mn0(Context context) {
        super(context);
        this.b = 1.0f;
        io ioVar = new io(false, false, true);
        this.a = ioVar;
        ioVar.n(0.3f, 250L, r53.h);
        ioVar.setCallback(this);
        ioVar.w(hm.L(11.5f));
        ioVar.x(hm.o());
        ioVar.u(-1);
        ioVar.t("", true, true);
        ioVar.b = 17;
        Paint paint = new Paint(1);
        this.e = paint;
        paint.setColor(-6915073);
        setVisibility(8);
    }

    public final void a(int i, boolean z) {
        if (!oo0.k()) {
            i = 0;
        }
        if (i > 0) {
            setVisibility(0);
        }
        io ioVar = this.a;
        if (z) {
            ioVar.a();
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
                b10.o(2.0f, this.c);
                this.c.setDuration(200L);
                this.c.start();
            }
        }
        this.d = i;
        int length = ioVar.i.length();
        ioVar.t("x" + i, z, true);
        int length2 = ioVar.i.length();
        invalidate();
        if (length != length2) {
            requestLayout();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(hm.L(3.0f), hm.L(3.0f));
        Rect rect = hm.Q;
        int L = hm.L(8.0f);
        io ioVar = this.a;
        rect.set(0, 0, L + ((int) ioVar.c()), hm.L(20.0f));
        RectF rectF = hm.P;
        rectF.set(rect);
        if (this.b != 1.0f) {
            canvas.save();
            float f = this.b;
            canvas.scale(f, f, rect.centerX(), rect.centerY());
        }
        canvas.drawRoundRect(rectF, hm.L(10.0f), hm.L(10.0f), this.e);
        rect.set(0, 0, (int) rectF.width(), hm.L(19.0f));
        ioVar.setBounds(rect);
        ioVar.draw(canvas);
        if (this.b != 1.0f) {
            canvas.restore();
        }
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) (this.a.e() + hm.L(15.0f)), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(26.0f), 1073741824));
    }
}
