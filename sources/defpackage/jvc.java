package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class jvc extends gn2 {
    public final lvc M;

    public jvc(lvc lvcVar) {
        super(2131232845, 0);
        this.M = lvcVar;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        lvc lvcVar = this.M;
        FrameLayout.LayoutParams layoutParams = lvcVar.Q;
        if (!lvcVar.j0) {
            this.x = 1.0f;
            if (lvcVar.a) {
                float max = Math.max(0.0f, Math.min(1.0f, lvcVar.U));
                int i6 = (max > 0.0f ? 1 : (max == 0.0f ? 0 : -1));
                if (i6 == 0) {
                    float intrinsicWidth = this.c.getIntrinsicWidth() * lvcVar.b;
                    float f2 = lvcVar.b;
                    float intrinsicHeight = this.c.getIntrinsicHeight() * f2;
                    float f3 = (f2 * f) + layoutParams.leftMargin;
                    float height = ((lvcVar.O.getHeight() / 2.0f) - (intrinsicHeight / 2.0f)) + layoutParams.topMargin;
                    lvcVar.f.set(f3, height, intrinsicWidth + f3, intrinsicHeight + height);
                }
                if (max < 1.0f) {
                    if (lvcVar.i0 == null) {
                        lvcVar.i0 = new uvc(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                        lvcVar.m();
                    }
                    Drawable drawable = this.c;
                    lvcVar.i0.setBounds(drawable.getBounds());
                    uvc uvcVar = lvcVar.i0;
                    uvcVar.i = lvcVar.g0.c;
                    this.c = uvcVar;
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
