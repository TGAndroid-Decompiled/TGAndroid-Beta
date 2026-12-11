package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class rzc extends wo2 {
    public final tzc M;

    public rzc(tzc tzcVar) {
        super(2131232853, 0);
        this.M = tzcVar;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        tzc tzcVar = this.M;
        FrameLayout.LayoutParams layoutParams = tzcVar.Q;
        if (!tzcVar.j0) {
            this.x = 1.0f;
            if (tzcVar.a) {
                float max = Math.max(0.0f, Math.min(1.0f, tzcVar.U));
                int i6 = (max > 0.0f ? 1 : (max == 0.0f ? 0 : -1));
                if (i6 == 0) {
                    float intrinsicWidth = this.c.getIntrinsicWidth() * tzcVar.b;
                    float f2 = tzcVar.b;
                    float intrinsicHeight = this.c.getIntrinsicHeight() * f2;
                    float f3 = (f2 * f) + layoutParams.leftMargin;
                    float height = ((tzcVar.O.getHeight() / 2.0f) - (intrinsicHeight / 2.0f)) + layoutParams.topMargin;
                    tzcVar.f.set(f3, height, intrinsicWidth + f3, intrinsicHeight + height);
                }
                if (max < 1.0f) {
                    if (tzcVar.i0 == null) {
                        tzcVar.i0 = new c0d(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                        tzcVar.m();
                    }
                    Drawable drawable = this.c;
                    tzcVar.i0.setBounds(drawable.getBounds());
                    c0d c0dVar = tzcVar.i0;
                    c0dVar.i = tzcVar.g0.c;
                    this.c = c0dVar;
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
