package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Picture;
import android.text.TextUtils;
public abstract class sm extends v96 implements ka4 {
    public final la4 U0;
    public Picture V0;
    public float W0;
    public int X0;
    public Paint Y0;

    public sm(Context context) {
        super(context);
        this.U0 = new la4(0, this, t43.h, 320L, 1.0f);
        this.X0 = 0;
    }

    @Override
    public final void G0(float f, int i) {
        if (f == 1.0f) {
            if (this.V0 != null) {
                this.V0 = null;
                super.setLayerType(this.X0, this.Y0);
            }
            invalidate();
        }
    }

    @Override
    public int getLayerType() {
        return this.X0;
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
        la4 la4Var = this.U0;
        if (z && isAttachedToWindow() && isLaidOut() && getVisibility() == 0 && getAlpha() > 0.0f && getWidth() > 0 && getHeight() > 0 && !TextUtils.isEmpty(text)) {
            Picture picture = new Picture();
            n(picture.beginRecording(getWidth(), getHeight()), 1.0f, 0.0f);
            picture.endRecording();
            la4Var.c(0.0f);
            this.V0 = picture;
            this.W0 = getTranslationX();
            super.setLayerType(0, null);
            la4Var.a(1.0f);
        } else {
            la4Var.c(1.0f);
            if (this.V0 != null) {
                this.V0 = null;
                super.setLayerType(this.X0, this.Y0);
            }
            invalidate();
        }
        invalidate();
        return l(charSequence, false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.V0 == null) {
            super.onDraw(canvas);
            return;
        }
        float f = this.U0.f;
        int M = pm.M(6.0f);
        canvas.save();
        canvas.translate(this.W0 - getTranslationX(), (-M) * f);
        float f2 = 1.0f - f;
        canvas.saveLayerAlpha(0.0f, 0.0f, this.V0.getWidth(), this.V0.getHeight(), (int) (255.0f * f2));
        canvas.drawPicture(this.V0);
        canvas.restore();
        canvas.restore();
        n(canvas, f, M * f2);
    }

    @Override
    public final void setLayerType(int i, Paint paint) {
        this.X0 = i;
        this.Y0 = paint;
        if (this.V0 == null) {
            super.setLayerType(i, paint);
        }
    }
}
