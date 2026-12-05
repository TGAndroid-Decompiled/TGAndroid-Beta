package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class azc extends no2 {
    public final czc M;

    public azc(czc czcVar) {
        super(2131232850, 0);
        this.M = czcVar;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        czc czcVar = this.M;
        FrameLayout.LayoutParams layoutParams = czcVar.Q;
        if (!czcVar.j0) {
            this.x = 1.0f;
            if (czcVar.a) {
                float max = Math.max(0.0f, Math.min(1.0f, czcVar.U));
                int i6 = (max > 0.0f ? 1 : (max == 0.0f ? 0 : -1));
                if (i6 == 0) {
                    float intrinsicWidth = this.c.getIntrinsicWidth() * czcVar.b;
                    float f2 = czcVar.b;
                    float intrinsicHeight = this.c.getIntrinsicHeight() * f2;
                    float f3 = (f2 * f) + layoutParams.leftMargin;
                    float height = ((czcVar.O.getHeight() / 2.0f) - (intrinsicHeight / 2.0f)) + layoutParams.topMargin;
                    czcVar.f.set(f3, height, intrinsicWidth + f3, intrinsicHeight + height);
                }
                if (max < 1.0f) {
                    if (czcVar.i0 == null) {
                        czcVar.i0 = new lzc(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                        czcVar.m();
                    }
                    Drawable drawable = this.c;
                    czcVar.i0.setBounds(drawable.getBounds());
                    lzc lzcVar = czcVar.i0;
                    lzcVar.i = czcVar.g0.c;
                    this.c = lzcVar;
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
