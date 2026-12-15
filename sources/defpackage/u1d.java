package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class u1d extends ip2 {
    public final w1d M;

    public u1d(w1d w1dVar) {
        super(2131232853, 0);
        this.M = w1dVar;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        w1d w1dVar = this.M;
        FrameLayout.LayoutParams layoutParams = w1dVar.Q;
        if (!w1dVar.j0) {
            this.x = 1.0f;
            if (w1dVar.a) {
                float max = Math.max(0.0f, Math.min(1.0f, w1dVar.U));
                int i6 = (max > 0.0f ? 1 : (max == 0.0f ? 0 : -1));
                if (i6 == 0) {
                    float intrinsicWidth = this.c.getIntrinsicWidth() * w1dVar.b;
                    float f2 = w1dVar.b;
                    float intrinsicHeight = this.c.getIntrinsicHeight() * f2;
                    float f3 = (f2 * f) + layoutParams.leftMargin;
                    float height = ((w1dVar.O.getHeight() / 2.0f) - (intrinsicHeight / 2.0f)) + layoutParams.topMargin;
                    w1dVar.f.set(f3, height, intrinsicWidth + f3, intrinsicHeight + height);
                }
                if (max < 1.0f) {
                    if (w1dVar.i0 == null) {
                        w1dVar.i0 = new f2d(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                        w1dVar.m();
                    }
                    Drawable drawable = this.c;
                    w1dVar.i0.setBounds(drawable.getBounds());
                    f2d f2dVar = w1dVar.i0;
                    f2dVar.i = w1dVar.g0.c;
                    this.c = f2dVar;
                    this.d = false;
                    this.x = 1.0f - max;
                    super.draw(canvas, charSequence, i, i2, f, i3, i4, i5, paint);
                    this.c = drawable;
                    this.d = true;
                }
                this.x = max;
                if (i6 == 0) {
                    return;
                }
            }
            super.draw(canvas, charSequence, i, i2, f, i3, i4, i5, paint);
        }
    }
}
