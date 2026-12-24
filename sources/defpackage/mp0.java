package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class mp0 extends View {
    public final jp a;
    public float b;
    public ValueAnimator c;
    public int d;
    public final Paint e;

    public mp0(Context context) {
        super(context);
        this.b = 1.0f;
        jp jpVar = new jp(false, false, true);
        this.a = jpVar;
        jpVar.n(0.3f, 250L, m93.h);
        jpVar.setCallback(this);
        jpVar.w(cn.M(11.5f));
        jpVar.x(cn.o());
        jpVar.u(-1);
        jpVar.t("", true, true);
        jpVar.b = 17;
        Paint paint = new Paint(1);
        this.e = paint;
        paint.setColor(-6915073);
        setVisibility(8);
    }

    public final void a(int i, boolean z) {
        if (!nq0.k()) {
            i = 0;
        }
        if (i > 0) {
            setVisibility(0);
        }
        jp jpVar = this.a;
        if (z) {
            jpVar.a();
            if (i != this.d && i > 0) {
                ValueAnimator valueAnimator = this.c;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.c = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.c = ofFloat;
                ofFloat.addUpdateListener(new f0(this, (byte) 17));
                this.c.addListener(new g0(this, (byte) 24));
                y50.p(2.0f, this.c);
                this.c.setDuration(200L);
                this.c.start();
            }
        }
        this.d = i;
        int length = jpVar.i.length();
        jpVar.t("x" + i, z, true);
        int length2 = jpVar.i.length();
        invalidate();
        if (length != length2) {
            requestLayout();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(cn.M(3.0f), cn.M(3.0f));
        Rect rect = cn.Q;
        int M = cn.M(8.0f);
        jp jpVar = this.a;
        rect.set(0, 0, M + ((int) jpVar.c()), cn.M(20.0f));
        RectF rectF = cn.P;
        rectF.set(rect);
        if (this.b != 1.0f) {
            canvas.save();
            float f = this.b;
            canvas.scale(f, f, rect.centerX(), rect.centerY());
        }
        canvas.drawRoundRect(rectF, cn.M(10.0f), cn.M(10.0f), this.e);
        rect.set(0, 0, (int) rectF.width(), cn.M(19.0f));
        jpVar.setBounds(rect);
        jpVar.draw(canvas);
        if (this.b != 1.0f) {
            canvas.restore();
        }
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) (this.a.e() + cn.M(15.0f)), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(26.0f), 1073741824));
    }
}
