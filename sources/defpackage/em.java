package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Picture;
import android.text.TextUtils;
public abstract class em extends pd6 implements nb4 {
    public final ob4 R0;
    public Picture S0;
    public float T0;
    public int U0;
    public Paint V0;

    public em(Context context) {
        super(context);
        this.R0 = new ob4(0, this, a73.h, 320L, 1.0f);
        this.U0 = 0;
    }

    @Override
    public int getLayerType() {
        return this.U0;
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
        ob4 ob4Var = this.R0;
        if (z && isAttachedToWindow() && isLaidOut() && getVisibility() == 0 && getAlpha() > 0.0f && getWidth() > 0 && getHeight() > 0 && !TextUtils.isEmpty(text)) {
            Picture picture = new Picture();
            n(picture.beginRecording(getWidth(), getHeight()), 1.0f, 0.0f);
            picture.endRecording();
            ob4Var.c(0.0f);
            this.S0 = picture;
            this.T0 = getTranslationX();
            super.setLayerType(0, null);
            ob4Var.a(1.0f);
        } else {
            ob4Var.c(1.0f);
            if (this.S0 != null) {
                this.S0 = null;
                super.setLayerType(this.U0, this.V0);
            }
            invalidate();
        }
        invalidate();
        return l(charSequence, false);
    }

    @Override
    public final void o0(float f, int i) {
        if (f == 1.0f) {
            if (this.S0 != null) {
                this.S0 = null;
                super.setLayerType(this.U0, this.V0);
            }
            invalidate();
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.S0 == null) {
            super.onDraw(canvas);
            return;
        }
        float f = this.R0.f;
        int M = bm.M(6.0f);
        canvas.save();
        canvas.translate(this.T0 - getTranslationX(), (-M) * f);
        float f2 = 1.0f - f;
        canvas.saveLayerAlpha(0.0f, 0.0f, this.S0.getWidth(), this.S0.getHeight(), (int) (255.0f * f2));
        canvas.drawPicture(this.S0);
        canvas.restore();
        canvas.restore();
        n(canvas, f, M * f2);
    }

    @Override
    public final void setLayerType(int i, Paint paint) {
        this.U0 = i;
        this.V0 = paint;
        if (this.S0 == null) {
            super.setLayerType(i, paint);
        }
    }
}
