package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.LinearLayout;
public final class hcb extends LinearLayout {
    public float a;
    public float b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final Paint e;
    public final lm f;
    public final jcb h;

    public hcb(jcb jcbVar, Context context) {
        super(context);
        this.h = jcbVar;
        this.e = new Paint(1);
        this.f = new lm(this);
    }

    public final void a(boolean z, boolean z2) {
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f = 0.0f;
        int i = 0;
        if (z2) {
            setVisibility(0);
            float f2 = this.b;
            if (z) {
                f = getMeasuredHeight();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.c = ofFloat;
            ofFloat.addUpdateListener(new gcb(this, (byte) 0));
            this.c.addListener(new t3a((byte) 4, this, z));
            this.c.setDuration(320L);
            this.c.setInterpolator(t43.h);
            this.c.start();
            return;
        }
        if (z) {
            i = 8;
        }
        setVisibility(i);
        if (z) {
            f = getMeasuredHeight();
        }
        this.b = f;
        super.setTranslationY(f + this.a);
    }

    public final void b(ValueAnimator valueAnimator) {
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.b = floatValue;
        super.setTranslationY(floatValue + this.a);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        super.dispatchDraw(canvas);
        int i = pqb.a7;
        jcb jcbVar = this.h;
        ocb ocbVar = jcbVar.a0;
        int i2 = ocb.X1;
        int v0 = pqb.v0(i, ocbVar.J0);
        Paint paint = this.e;
        paint.setColor(v0);
        if (jcbVar.f.canScrollVertically(1)) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        paint.setAlpha((int) (this.f.e(false, f) * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), 1.0f, paint);
    }

    @Override
    public final void setTranslationY(float f) {
        float f2 = this.b;
        this.a = f;
        super.setTranslationY(f2 + f);
    }
}
