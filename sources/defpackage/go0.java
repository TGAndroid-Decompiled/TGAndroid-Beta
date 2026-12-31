package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class go0 extends View {
    public final wo a;
    public float b;
    public ValueAnimator c;
    public int d;
    public final Paint e;

    public go0(Context context) {
        super(context);
        this.b = 1.0f;
        wo woVar = new wo(false, false, true);
        this.a = woVar;
        woVar.n(0.3f, 250L, t43.h);
        woVar.setCallback(this);
        woVar.w(pm.M(11.5f));
        woVar.x(pm.o());
        woVar.u(-1);
        woVar.t("", true, true);
        woVar.b = 17;
        Paint paint = new Paint(1);
        this.e = paint;
        paint.setColor(-6915073);
        setVisibility(8);
    }

    public final void a(int i, boolean z) {
        if (!fp0.k()) {
            i = 0;
        }
        if (i > 0) {
            setVisibility(0);
        }
        wo woVar = this.a;
        if (z) {
            woVar.a();
            if (i != this.d && i > 0) {
                ValueAnimator valueAnimator = this.c;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.c = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.c = ofFloat;
                ofFloat.addUpdateListener(new f0(this, (byte) 17));
                this.c.addListener(new g0(this, (byte) 23));
                c50.p(2.0f, this.c);
                this.c.setDuration(200L);
                this.c.start();
            }
        }
        this.d = i;
        int length = woVar.i.length();
        woVar.t("x" + i, z, true);
        int length2 = woVar.i.length();
        invalidate();
        if (length != length2) {
            requestLayout();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(pm.M(3.0f), pm.M(3.0f));
        Rect rect = pm.Q;
        int M = pm.M(8.0f);
        wo woVar = this.a;
        rect.set(0, 0, M + ((int) woVar.c()), pm.M(20.0f));
        RectF rectF = pm.P;
        rectF.set(rect);
        if (this.b != 1.0f) {
            canvas.save();
            float f = this.b;
            canvas.scale(f, f, rect.centerX(), rect.centerY());
        }
        canvas.drawRoundRect(rectF, pm.M(10.0f), pm.M(10.0f), this.e);
        rect.set(0, 0, (int) rectF.width(), pm.M(19.0f));
        woVar.setBounds(rect);
        woVar.draw(canvas);
        if (this.b != 1.0f) {
            canvas.restore();
        }
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) (this.a.e() + pm.M(15.0f)), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(26.0f), 1073741824));
    }
}
