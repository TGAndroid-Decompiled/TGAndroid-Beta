package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
public final class jva extends View {
    public final ImageReceiver a;
    public final ad0 b;
    public final Paint c;
    public float d;
    public boolean e;
    public ValueAnimator f;

    public jva(Context context) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.a = imageReceiver;
        this.b = new ad0((rxb) null);
        Paint paint = new Paint(1);
        this.c = paint;
        imageReceiver.q0(bm.M(28.0f));
        paint.setStrokeWidth(bm.M(2.0f));
        paint.setStyle(Paint.Style.STROKE);
    }

    public final void a(boolean z, boolean z2) {
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        float f = 0.0f;
        if (z2) {
            if (z) {
                f = 1.0f;
            }
            ValueAnimator duration = ValueAnimator.ofFloat(this.d, f).setDuration(200L);
            duration.setInterpolator(f73.f);
            duration.addUpdateListener(new aaa(this, (byte) 11));
            duration.addListener(new w09(this, (byte) 25));
            duration.start();
            this.f = duration;
            return;
        }
        if (z) {
            f = 1.0f;
        }
        this.d = f;
        invalidate();
    }

    @Override
    public final boolean isSelected() {
        if (this.d == 1.0f) {
            return true;
        }
        return false;
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.I();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.K();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        float f = (this.d * 0.1f) + 0.9f;
        canvas.scale(f, f);
        int v0 = vxb.v0(null, vxb.g5, false);
        Paint paint = this.c;
        paint.setColor(v0);
        paint.setAlpha((int) (Color.alpha(paint.getColor()) * this.d));
        float strokeWidth = paint.getStrokeWidth();
        RectF rectF = bm.P;
        rectF.set(strokeWidth, strokeWidth, getWidth() - strokeWidth, getHeight() - strokeWidth);
        canvas.drawArc(rectF, -90.0f, this.d * 360.0f, false, paint);
        canvas.restore();
        if (!this.e) {
            float strokeWidth2 = paint.getStrokeWidth() * 2.5f * this.d;
            float f2 = 2.0f * strokeWidth2;
            ImageReceiver imageReceiver = this.a;
            imageReceiver.i0(strokeWidth2, strokeWidth2, getWidth() - f2, getHeight() - f2);
            imageReceiver.h(canvas, null);
        }
    }

    public void setAvatar(TLObject tLObject) {
        ad0 ad0Var = this.b;
        ad0Var.k(tLObject);
        this.a.U(tLObject, ad0Var, null);
    }

    public void setHideAvatar(boolean z) {
        this.e = z;
        invalidate();
    }
}
