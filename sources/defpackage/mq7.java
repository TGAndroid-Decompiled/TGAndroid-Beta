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
public final class mq7 extends View implements hqb {
    public final Paint a;
    public final Paint b;
    public final lm c;
    public final gn d;
    public int e;
    public float f;
    public ValueAnimator h;

    public mq7(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        t43 t43Var = t43.h;
        this.c = new lm(this, 0L, 320L, t43Var);
        gn gnVar = new gn(false, true, true);
        this.d = gnVar;
        this.f = 1.0f;
        paint.setColor(pqb.w0(null, pqb.Fi, false));
        paint2.setColor(pqb.w0(null, pqb.h5, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(gl.M(4.0f));
        gnVar.setCallback(this);
        gnVar.n(0.35f, 200L, t43Var);
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        TextPaint textPaint = gnVar.a;
        textPaint.setStyle(style);
        textPaint.setStrokeWidth(gl.M(0.24f));
        textPaint.setStrokeJoin(Paint.Join.ROUND);
        gnVar.w(gl.M(13.3f));
        gnVar.u(pqb.w0(null, pqb.Ji, false));
        gnVar.N = gl.M(64.0f);
        gnVar.b = 1;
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
                ofFloat.addUpdateListener(new zh4(this, (byte) 27));
                this.h.addListener(new yd5(this, (byte) 18));
                b00.o(2.0f, this.h);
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
        gn gnVar = this.d;
        float O = gl.O(12.66f) + gnVar.c();
        float O2 = gl.O(20.3f);
        RectF rectF = gl.P;
        rectF.set((getWidth() - O) / 2.0f, (getHeight() - O2) / 2.0f, (getWidth() + O) / 2.0f, (getHeight() + O2) / 2.0f);
        int i = (int) (e * 255.0f);
        Paint paint = this.b;
        paint.setAlpha(i);
        canvas.drawRoundRect(rectF, gl.M(30.0f), gl.M(30.0f), paint);
        Paint paint2 = this.a;
        paint2.setAlpha(i);
        canvas.drawRoundRect(rectF, gl.M(30.0f), gl.M(30.0f), paint2);
        canvas.save();
        canvas.translate(0.0f, -gl.M(1.0f));
        gnVar.setBounds(0, 0, getWidth(), getHeight());
        gnVar.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void updateColors() {
        try {
            this.a.setColor(pqb.w0(null, pqb.Fi, false));
            this.b.setColor(pqb.w0(null, pqb.h5, false));
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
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
