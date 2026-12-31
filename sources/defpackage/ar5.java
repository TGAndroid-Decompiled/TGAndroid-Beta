package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.style.ReplacementSpan;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
public final class ar5 extends ReplacementSpan {
    public final Paint a;
    public final ImageReceiver b;
    public final float c;
    public float d;
    public final View e;
    public boolean f;
    public float h;
    public int n;

    public ar5(float f, int i, View view) {
        ie ieVar = new ie(this, (byte) 11);
        this.f = true;
        this.n = 255;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.b = imageReceiver;
        imageReceiver.d = i;
        this.c = f;
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setShadowLayer(pm.M(1.0f), 0.0f, pm.M(0.66f), 855638016);
        View view2 = this.e;
        if (view2 != view) {
            if (view2 != null) {
                view2.removeOnAttachStateChangeListener(ieVar);
                if (this.e.isAttachedToWindow() && !view.isAttachedToWindow()) {
                    imageReceiver.J();
                }
            }
            View view3 = this.e;
            if ((view3 == null || !view3.isAttachedToWindow()) && view != null && view.isAttachedToWindow()) {
                imageReceiver.H();
            }
            this.e = view;
            imageReceiver.n0(view);
            if (view != null) {
                view.addOnAttachStateChangeListener(ieVar);
            }
        }
    }

    public final void a(float f) {
        float M = pm.M(f);
        this.d = M;
        this.b.o0((int) M);
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        boolean z = this.f;
        Paint paint2 = this.a;
        if (z && this.n != paint.getAlpha()) {
            int alpha = paint.getAlpha();
            this.n = alpha;
            paint2.setAlpha(alpha);
            paint2.setShadowLayer(pm.M(1.0f), 0.0f, pm.M(0.66f), ave.q1(this.n / 255.0f, 855638016));
        }
        float f2 = this.h + f;
        float f3 = this.c;
        float M = (((i3 + i5) / 2.0f) + 0.0f) - (pm.M(f3) / 2.0f);
        if (this.f) {
            RectF rectF = pm.P;
            rectF.set(f2, M, pm.M(f3) + f2, pm.M(f3) + M);
            float f4 = this.d;
            canvas.drawRoundRect(rectF, f4, f4, paint2);
        }
        ImageReceiver imageReceiver = this.b;
        imageReceiver.g0(f2, M, pm.M(f3), pm.M(f3));
        imageReceiver.setAlpha(paint.getAlpha() / 255.0f);
        imageReceiver.g(canvas);
    }

    @Override
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return pm.M(this.c);
    }
}
