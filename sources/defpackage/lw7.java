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
public final class lw7 extends View implements fwb {
    public final Paint a;
    public final Paint b;
    public final gn c;
    public final ho d;
    public int e;
    public float f;
    public ValueAnimator h;

    public lw7(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        t63 t63Var = t63.h;
        this.c = new gn(this, 0L, 320L, t63Var);
        ho hoVar = new ho(false, true, true);
        this.d = hoVar;
        this.f = 1.0f;
        paint.setColor(nwb.x0(null, nwb.Di, false));
        paint2.setColor(nwb.x0(null, nwb.h5, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(bm.M(4.0f));
        hoVar.setCallback(this);
        hoVar.n(0.35f, 200L, t63Var);
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        TextPaint textPaint = hoVar.a;
        textPaint.setStyle(style);
        textPaint.setStrokeWidth(bm.M(0.24f));
        textPaint.setStrokeJoin(Paint.Join.ROUND);
        hoVar.w(bm.M(13.3f));
        hoVar.u(nwb.x0(null, nwb.Hi, false));
        hoVar.N = bm.M(64.0f);
        hoVar.b = 1;
    }

    public final boolean a(int i) {
        String str;
        int i2 = this.e;
        boolean z = false;
        if (i2 != i) {
            if (i2 < i) {
                z = true;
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
                ofFloat.addUpdateListener(new oe6(this, (byte) 8));
                this.h.addListener(new cx4(this, (byte) 26));
                k10.o(2.0f, this.h);
                this.h.setDuration(200L);
                this.h.start();
            }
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
        float e = this.c.e(false, f);
        canvas.save();
        float f2 = this.f;
        canvas.scale(f2 * e, f2 * e, getWidth() / 2.0f, getHeight() / 2.0f);
        ho hoVar = this.d;
        float O = bm.O(12.66f) + hoVar.c();
        float O2 = bm.O(20.3f);
        RectF rectF = bm.P;
        rectF.set((getWidth() - O) / 2.0f, (getHeight() - O2) / 2.0f, (getWidth() + O) / 2.0f, (getHeight() + O2) / 2.0f);
        int i = (int) (e * 255.0f);
        Paint paint = this.b;
        paint.setAlpha(i);
        canvas.drawRoundRect(rectF, bm.M(30.0f), bm.M(30.0f), paint);
        Paint paint2 = this.a;
        paint2.setAlpha(i);
        canvas.drawRoundRect(rectF, bm.M(30.0f), bm.M(30.0f), paint2);
        canvas.save();
        canvas.translate(0.0f, -bm.M(1.0f));
        hoVar.setBounds(0, 0, getWidth(), getHeight());
        hoVar.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void updateColors() {
        try {
            this.a.setColor(nwb.x0(null, nwb.Di, false));
            this.b.setColor(nwb.x0(null, nwb.h5, false));
            invalidate();
        } catch (Exception e) {
            mf4.g(e, true);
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
