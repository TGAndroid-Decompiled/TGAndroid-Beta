package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class mo0 extends View {
    public final jo a;
    public float b;
    public ValueAnimator c;
    public int d;
    public final Paint e;

    public mo0(Context context) {
        super(context);
        this.b = 1.0f;
        jo joVar = new jo(false, false, true);
        this.a = joVar;
        joVar.n(0.3f, 250L, i83.h);
        joVar.setCallback(this);
        joVar.w(cm.M(11.5f));
        joVar.x(cm.o());
        joVar.u(-1);
        joVar.t("", true, true);
        joVar.b = 17;
        Paint paint = new Paint(1);
        this.e = paint;
        paint.setColor(-6915073);
        setVisibility(8);
    }

    public final void a(int i, boolean z) {
        if (!np0.k()) {
            i = 0;
        }
        if (i > 0) {
            setVisibility(0);
        }
        jo joVar = this.a;
        if (z) {
            joVar.a();
            if (i != this.d && i > 0) {
                ValueAnimator valueAnimator = this.c;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    this.c = null;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.c = ofFloat;
                ofFloat.addUpdateListener(new f0(this, (byte) 16));
                this.c.addListener(new g0(this, (byte) 22));
                y40.p(2.0f, this.c);
                this.c.setDuration(200L);
                this.c.start();
            }
        }
        this.d = i;
        int length = joVar.i.length();
        joVar.t("x" + i, z, true);
        int length2 = joVar.i.length();
        invalidate();
        if (length != length2) {
            requestLayout();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(cm.M(3.0f), cm.M(3.0f));
        Rect rect = cm.Q;
        int M = cm.M(8.0f);
        jo joVar = this.a;
        rect.set(0, 0, M + ((int) joVar.c()), cm.M(20.0f));
        RectF rectF = cm.P;
        rectF.set(rect);
        if (this.b != 1.0f) {
            canvas.save();
            float f = this.b;
            canvas.scale(f, f, rect.centerX(), rect.centerY());
        }
        canvas.drawRoundRect(rectF, cm.M(10.0f), cm.M(10.0f), this.e);
        rect.set(0, 0, (int) rectF.width(), cm.M(19.0f));
        joVar.setBounds(rect);
        joVar.draw(canvas);
        if (this.b != 1.0f) {
            canvas.restore();
        }
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) (this.a.e() + cm.M(15.0f)), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(26.0f), 1073741824));
    }
}
