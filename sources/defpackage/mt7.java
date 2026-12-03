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
public final class mt7 extends View implements otb {
    public final Paint a;
    public final Paint b;
    public final tm c;
    public final tn d;
    public int e;
    public float f;
    public ValueAnimator h;

    public mt7(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        j63 j63Var = j63.h;
        this.c = new tm(this, 0L, 320L, j63Var);
        tn tnVar = new tn(false, true, true);
        this.d = tnVar;
        this.f = 1.0f;
        paint.setColor(wtb.w0(null, wtb.Fi, false));
        paint2.setColor(wtb.w0(null, wtb.h5, false));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(ol.M(4.0f));
        tnVar.setCallback(this);
        tnVar.n(0.35f, 200L, j63Var);
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        TextPaint textPaint = tnVar.a;
        textPaint.setStyle(style);
        textPaint.setStrokeWidth(ol.M(0.24f));
        textPaint.setStrokeJoin(Paint.Join.ROUND);
        tnVar.w(ol.M(13.3f));
        tnVar.u(wtb.w0(null, wtb.Ji, false));
        tnVar.N = ol.M(64.0f);
        tnVar.b = 1;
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
            ofFloat.addUpdateListener(new lt7(this, (byte) 0));
            this.h.addListener(new zd5(this, (byte) 20));
            z00.o(2.0f, this.h);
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
        float e = this.c.e(false, f);
        canvas.save();
        float f2 = this.f;
        canvas.scale(f2 * e, f2 * e, getWidth() / 2.0f, getHeight() / 2.0f);
        tn tnVar = this.d;
        float O = ol.O(12.66f) + tnVar.c();
        float O2 = ol.O(20.3f);
        RectF rectF = ol.P;
        rectF.set((getWidth() - O) / 2.0f, (getHeight() - O2) / 2.0f, (getWidth() + O) / 2.0f, (getHeight() + O2) / 2.0f);
        int i = (int) (e * 255.0f);
        Paint paint = this.b;
        paint.setAlpha(i);
        canvas.drawRoundRect(rectF, ol.M(30.0f), ol.M(30.0f), paint);
        Paint paint2 = this.a;
        paint2.setAlpha(i);
        canvas.drawRoundRect(rectF, ol.M(30.0f), ol.M(30.0f), paint2);
        canvas.save();
        canvas.translate(0.0f, -ol.M(1.0f));
        tnVar.setBounds(0, 0, getWidth(), getHeight());
        tnVar.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    @Override
    public final void updateColors() {
        try {
            this.a.setColor(wtb.w0(null, wtb.Fi, false));
            this.b.setColor(wtb.w0(null, wtb.h5, false));
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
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
