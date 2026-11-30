package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Picture;
import android.text.TextUtils;
public abstract class jl extends n76 implements b94 {
    public final c94 Q0;
    public Picture R0;
    public float S0;
    public int T0;
    public Paint U0;

    public jl(Context context) {
        super(context);
        this.Q0 = new c94(0, this, t43.h, 320L, 1.0f);
        this.T0 = 0;
    }

    @Override
    public int getLayerType() {
        return this.T0;
    }

    public final void n(Canvas canvas, float f, float f2) {
        if (f >= 1.0f && f2 == 0.0f) {
            super.onDraw(canvas);
            return;
        }
        canvas.save();
        canvas.translate(0.0f, f2);
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) (f * 255.0f));
        super.onDraw(canvas);
        canvas.restore();
        canvas.restore();
    }

    public final boolean o(CharSequence charSequence, boolean z) {
        CharSequence text = getText();
        if (TextUtils.equals(text, charSequence)) {
            return l(charSequence, false);
        }
        c94 c94Var = this.Q0;
        if (z && isAttachedToWindow() && isLaidOut() && getVisibility() == 0 && getAlpha() > 0.0f && getWidth() > 0 && getHeight() > 0 && !TextUtils.isEmpty(text)) {
            Picture picture = new Picture();
            n(picture.beginRecording(getWidth(), getHeight()), 1.0f, 0.0f);
            picture.endRecording();
            c94Var.c(0.0f);
            this.R0 = picture;
            this.S0 = getTranslationX();
            super.setLayerType(0, null);
            c94Var.a(1.0f);
        } else {
            c94Var.c(1.0f);
            if (this.R0 != null) {
                this.R0 = null;
                super.setLayerType(this.T0, this.U0);
            }
            invalidate();
        }
        invalidate();
        return l(charSequence, false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.R0 == null) {
            super.onDraw(canvas);
            return;
        }
        float f = this.Q0.f;
        int M = gl.M(6.0f);
        canvas.save();
        canvas.translate(this.S0 - getTranslationX(), (-M) * f);
        float f2 = 1.0f - f;
        canvas.saveLayerAlpha(0.0f, 0.0f, this.R0.getWidth(), this.R0.getHeight(), (int) (255.0f * f2));
        canvas.drawPicture(this.R0);
        canvas.restore();
        canvas.restore();
        n(canvas, f, M * f2);
    }

    @Override
    public final void setLayerType(int i, Paint paint) {
        this.T0 = i;
        this.U0 = paint;
        if (this.R0 == null) {
            super.setLayerType(i, paint);
        }
    }

    @Override
    public final void v0(float f, int i) {
        if (f == 1.0f) {
            if (this.R0 != null) {
                this.R0 = null;
                super.setLayerType(this.T0, this.U0);
            }
            invalidate();
        }
    }
}
