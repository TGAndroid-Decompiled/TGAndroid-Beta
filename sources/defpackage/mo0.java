package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
public final class mo0 extends View {
    public final uo a;
    public float b;
    public ValueAnimator c;
    public int d;
    public final Paint e;

    public mo0(Context context) {
        super(context);
        this.b = 1.0f;
        uo uoVar = new uo(false, false, true);
        this.a = uoVar;
        uoVar.n(0.3f, 250L, h63.h);
        uoVar.setCallback(this);
        uoVar.w(nm.M(11.5f));
        uoVar.x(nm.o());
        uoVar.u(-1);
        uoVar.t("", true, true);
        uoVar.b = 17;
        Paint paint = new Paint(1);
        this.e = paint;
        paint.setColor(-6915073);
        setVisibility(8);
    }

    public final void a(int i, boolean z) {
        if (!mp0.k()) {
            i = 0;
        }
        if (i > 0) {
            setVisibility(0);
        }
        uo uoVar = this.a;
        if (z) {
            uoVar.a();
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
                h50.p(2.0f, this.c);
                this.c.setDuration(200L);
                this.c.start();
            }
        }
        this.d = i;
        int length = uoVar.i.length();
        uoVar.t("x" + i, z, true);
        int length2 = uoVar.i.length();
        invalidate();
        if (length != length2) {
            requestLayout();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(nm.M(3.0f), nm.M(3.0f));
        Rect rect = nm.Q;
        int M = nm.M(8.0f);
        uo uoVar = this.a;
        rect.set(0, 0, M + ((int) uoVar.c()), nm.M(20.0f));
        RectF rectF = nm.P;
        rectF.set(rect);
        if (this.b != 1.0f) {
            canvas.save();
            float f = this.b;
            canvas.scale(f, f, rect.centerX(), rect.centerY());
        }
        canvas.drawRoundRect(rectF, nm.M(10.0f), nm.M(10.0f), this.e);
        rect.set(0, 0, (int) rectF.width(), nm.M(19.0f));
        uoVar.setBounds(rect);
        uoVar.draw(canvas);
        if (this.b != 1.0f) {
            canvas.restore();
        }
        canvas.restore();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) (this.a.e() + nm.M(15.0f)), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(26.0f), 1073741824));
    }
}
