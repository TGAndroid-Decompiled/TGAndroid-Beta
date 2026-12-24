package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class tn0 extends View {
    public final io a;
    public float b;
    public ValueAnimator c;
    public int d;
    public final Paint e;

    public tn0(Context context) {
        super(context);
        this.b = 1.0f;
        io ioVar = new io(false, false, true);
        this.a = ioVar;
        ioVar.n(0.3f, 250L, a73.h);
        ioVar.setCallback(this);
        ioVar.w(bm.M(11.5f));
        ioVar.x(bm.o());
        ioVar.u(-1);
        ioVar.t("", true, true);
        ioVar.b = 17;
        Paint paint = new Paint(1);
        this.e = paint;
        paint.setColor(-6915073);
        setVisibility(8);
    }

    public final void a(int i, boolean z) {
        if (!vo0.k()) {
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
                o40.p(2.0f, this.c);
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
        canvas.translate(bm.M(3.0f), bm.M(3.0f));
        Rect rect = bm.Q;
        int M = bm.M(8.0f);
        io ioVar = this.a;
        rect.set(0, 0, M + ((int) ioVar.c()), bm.M(20.0f));
        RectF rectF = bm.P;
        rectF.set(rect);
        if (this.b != 1.0f) {
            canvas.save();
            float f = this.b;
            canvas.scale(f, f, rect.centerX(), rect.centerY());
        }
        canvas.drawRoundRect(rectF, bm.M(10.0f), bm.M(10.0f), this.e);
        rect.set(0, 0, (int) rectF.width(), bm.M(19.0f));
        ioVar.setBounds(rect);
        ioVar.draw(canvas);
        if (this.b != 1.0f) {
            canvas.restore();
        }
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) (this.a.e() + bm.M(15.0f)), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(26.0f), 1073741824));
    }
}
