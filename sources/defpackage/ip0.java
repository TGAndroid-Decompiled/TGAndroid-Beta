package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class ip0 extends View {
    public final hp a;
    public float b;
    public ValueAnimator c;
    public int d;
    public final Paint e;

    public ip0(Context context) {
        super(context);
        this.b = 1.0f;
        hp hpVar = new hp(false, false, true);
        this.a = hpVar;
        hpVar.n(0.3f, 250L, d93.h);
        hpVar.setCallback(this);
        hpVar.w(an.M(11.5f));
        hpVar.x(an.o());
        hpVar.u(-1);
        hpVar.t("", true, true);
        hpVar.b = 17;
        Paint paint = new Paint(1);
        this.e = paint;
        paint.setColor(-6915073);
        setVisibility(8);
    }

    public final void a(int i, boolean z) {
        if (!jq0.k()) {
            i = 0;
        }
        if (i > 0) {
            setVisibility(0);
        }
        hp hpVar = this.a;
        if (z) {
            hpVar.a();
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
                w50.p(2.0f, this.c);
                this.c.setDuration(200L);
                this.c.start();
            }
        }
        this.d = i;
        int length = hpVar.i.length();
        hpVar.t("x" + i, z, true);
        int length2 = hpVar.i.length();
        invalidate();
        if (length != length2) {
            requestLayout();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(an.M(3.0f), an.M(3.0f));
        Rect rect = an.Q;
        int M = an.M(8.0f);
        hp hpVar = this.a;
        rect.set(0, 0, M + ((int) hpVar.c()), an.M(20.0f));
        RectF rectF = an.P;
        rectF.set(rect);
        if (this.b != 1.0f) {
            canvas.save();
            float f = this.b;
            canvas.scale(f, f, rect.centerX(), rect.centerY());
        }
        canvas.drawRoundRect(rectF, an.M(10.0f), an.M(10.0f), this.e);
        rect.set(0, 0, (int) rectF.width(), an.M(19.0f));
        hpVar.setBounds(rect);
        hpVar.draw(canvas);
        if (this.b != 1.0f) {
            canvas.restore();
        }
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) (this.a.e() + an.M(15.0f)), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(26.0f), 1073741824));
    }
}
