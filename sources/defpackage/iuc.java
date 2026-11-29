package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class iuc extends do2 {
    public final kuc M;

    public iuc(kuc kucVar) {
        super(2131232843, 0);
        this.M = kucVar;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        kuc kucVar = this.M;
        FrameLayout.LayoutParams layoutParams = kucVar.Q;
        if (!kucVar.j0) {
            this.x = 1.0f;
            if (kucVar.a) {
                float max = Math.max(0.0f, Math.min(1.0f, kucVar.U));
                int i6 = (max > 0.0f ? 1 : (max == 0.0f ? 0 : -1));
                if (i6 == 0) {
                    float intrinsicWidth = this.c.getIntrinsicWidth() * kucVar.b;
                    float f2 = kucVar.b;
                    float intrinsicHeight = this.c.getIntrinsicHeight() * f2;
                    float f3 = (f2 * f) + layoutParams.leftMargin;
                    float height = ((kucVar.O.getHeight() / 2.0f) - (intrinsicHeight / 2.0f)) + layoutParams.topMargin;
                    kucVar.f.set(f3, height, intrinsicWidth + f3, intrinsicHeight + height);
                }
                if (max < 1.0f) {
                    if (kucVar.i0 == null) {
                        kucVar.i0 = new tuc(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                        kucVar.m();
                    }
                    Drawable drawable = this.c;
                    kucVar.i0.setBounds(drawable.getBounds());
                    tuc tucVar = kucVar.i0;
                    tucVar.i = kucVar.g0.c;
                    this.c = tucVar;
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
