package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import java.util.HashSet;
public final class ny7 extends View implements rle {
    public final Paint a;
    public final Paint b;
    public final sn c;
    public final uo d;
    public int e;
    public float f;
    public ValueAnimator h;

    public ny7(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        i63 i63Var = i63.h;
        this.c = new sn(this, 0L, 320L, i63Var);
        uo uoVar = new uo(false, true, true);
        this.d = uoVar;
        this.f = 1.0f;
        paint.setColor(yle.v0(null, yle.xi, false));
        paint2.setColor(yle.v0(null, yle.b5, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(nm.M(4.0f));
        uoVar.setCallback(this);
        uoVar.n(0.35f, 200L, i63Var);
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        TextPaint textPaint = uoVar.a;
        textPaint.setStyle(style);
        textPaint.setStrokeWidth(nm.M(0.24f));
        textPaint.setStrokeJoin(Paint.Join.ROUND);
        uoVar.w(nm.M(13.3f));
        uoVar.u(yle.v0(null, yle.Bi, false));
        uoVar.N = nm.M(64.0f);
        uoVar.b = 1;
    }

    public final boolean a(int i) {
        boolean z;
        String str;
        int i2 = this.e;
        if (i2 == i) {
            return false;
        }
        if (i2 < i) {
            z = true;
        } else {
            z = false;
        }
        this.e = i;
        if (i > 0) {
            str = String.valueOf(i);
        } else {
            str = "";
        }
        this.d.t(str, true, true);
        if (z) {
            ValueAnimator valueAnimator = this.h;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.h = null;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.h = ofFloat;
            ofFloat.addUpdateListener(new na6(this, (byte) 10));
            this.h.addListener(new my7(this, (byte) 0));
            h50.p(2.0f, this.h);
            this.h.setDuration(200L);
            this.h.start();
        }
        return z;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        if (this.e > 0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        float f2 = this.c.f(false, f);
        canvas.save();
        float f3 = this.f;
        canvas.scale(f3 * f2, f3 * f2, getWidth() / 2.0f, getHeight() / 2.0f);
        uo uoVar = this.d;
        float O = nm.O(12.66f) + uoVar.c();
        float O2 = nm.O(20.3f);
        RectF rectF = nm.P;
        rectF.set((getWidth() - O) / 2.0f, (getHeight() - O2) / 2.0f, (getWidth() + O) / 2.0f, (getHeight() + O2) / 2.0f);
        int i = (int) (f2 * 255.0f);
        Paint paint = this.b;
        paint.setAlpha(i);
        canvas.drawRoundRect(rectF, nm.M(30.0f), nm.M(30.0f), paint);
        Paint paint2 = this.a;
        paint2.setAlpha(i);
        canvas.drawRoundRect(rectF, nm.M(30.0f), nm.M(30.0f), paint2);
        canvas.save();
        canvas.translate(0.0f, -nm.M(1.0f));
        uoVar.setBounds(0, 0, getWidth(), getHeight());
        uoVar.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void updateColors() {
        try {
            this.a.setColor(yle.v0(null, yle.xi, false));
            this.b.setColor(yle.v0(null, yle.b5, false));
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.d && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
