package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.tl.TL_keyboard;
public final class vq0 {
    public final Runnable a;
    public boolean b;
    public float c;
    public int d;
    public float e;
    public int f;
    public int g;
    public y2c h;
    public TL_keyboard.KeyboardInlineButton i;
    public hs0 j;
    public fs0 k;
    public boolean l;
    public boolean m;
    private final Path n = new Path();
    public final Paint o = new Paint(1);
    public final RectF p = new RectF();
    public final float[] q = new float[8];
    public um6 r;
    public w2a s;
    public Drawable t;
    public rm u;
    public boolean v;
    public float w;
    public ValueAnimator x;

    public vq0(Runnable runnable) {
        this.a = runnable;
    }

    public final boolean a(android.graphics.Canvas r18, android.graphics.RectF r19, boolean r20, boolean r21, boolean r22, defpackage.f6c r23, defpackage.xpa r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vq0.a(android.graphics.Canvas, android.graphics.RectF, boolean, boolean, boolean, f6c, xpa):boolean");
    }

    public final float b() {
        if (this.v) {
            float f = this.w;
            if (f != 1.0f) {
                float min = (Math.min(40.0f, 1000.0f / cm.r) / 100.0f) + f;
                this.w = min;
                this.w = Utilities.i(min, 1.0f, 0.0f);
                this.a.run();
            }
        }
        return nk4.z(1.0f, this.w, 0.04f, 0.96f);
    }

    public final void c(boolean z) {
        ValueAnimator valueAnimator;
        if (this.v != z) {
            this.v = z;
            this.a.run();
            if (z && (valueAnimator = this.x) != null) {
                valueAnimator.removeAllListeners();
                this.x.cancel();
            }
            if (!z) {
                float f = this.w;
                if (f != 0.0f) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
                    this.x = ofFloat;
                    ofFloat.addUpdateListener(new f0(this, (byte) 17));
                    this.x.addListener(new g0(this, (byte) 24));
                    y40.p(2.0f, this.x);
                    this.x.setDuration(350L);
                    this.x.start();
                }
            }
        }
    }
}
