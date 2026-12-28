package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.LinearLayout;
public final class vhb extends LinearLayout {
    public float a;
    public float b;
    public ValueAnimator c;
    public ValueAnimator d;
    public final Paint e;
    public final sn f;
    public final xhb h;

    public vhb(xhb xhbVar, Context context) {
        super(context);
        this.h = xhbVar;
        this.e = new Paint(1);
        this.f = new sn(this);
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
            ofFloat.addUpdateListener(new uhb(this, (byte) 0));
            this.c.addListener(new bpa(this, z, (byte) 2));
            this.c.setDuration(320L);
            this.c.setInterpolator(h63.h);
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
        int i = aje.U6;
        xhb xhbVar = this.h;
        cib cibVar = xhbVar.d0;
        int i2 = cib.W1;
        int u0 = aje.u0(i, cibVar.K0);
        Paint paint = this.e;
        paint.setColor(u0);
        if (xhbVar.f.canScrollVertically(1)) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        paint.setAlpha((int) (this.f.f(false, f) * 255.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), 1.0f, paint);
    }

    @Override
    public final void setTranslationY(float f) {
        float f2 = this.b;
        this.a = f;
        super.setTranslationY(f2 + f);
    }
}
