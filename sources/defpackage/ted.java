package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class ted extends pr2 {
    public final ved P;

    public ted(ved vedVar) {
        super(2131232858, 0);
        this.P = vedVar;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        ved vedVar = this.P;
        FrameLayout.LayoutParams layoutParams = vedVar.U;
        if (!vedVar.n0) {
            this.x = 1.0f;
            if (vedVar.a) {
                float max = Math.max(0.0f, Math.min(1.0f, vedVar.b0));
                int i6 = (max > 0.0f ? 1 : (max == 0.0f ? 0 : -1));
                if (i6 == 0) {
                    float intrinsicWidth = this.c.getIntrinsicWidth() * vedVar.b;
                    float f2 = vedVar.b;
                    float intrinsicHeight = this.c.getIntrinsicHeight() * f2;
                    float f3 = (f2 * f) + layoutParams.leftMargin;
                    float height = ((vedVar.R.getHeight() / 2.0f) - (intrinsicHeight / 2.0f)) + layoutParams.topMargin;
                    vedVar.f.set(f3, height, intrinsicWidth + f3, intrinsicHeight + height);
                }
                if (max < 1.0f) {
                    if (vedVar.m0 == null) {
                        vedVar.m0 = new efd(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                        vedVar.n();
                    }
                    Drawable drawable = this.c;
                    vedVar.m0.setBounds(drawable.getBounds());
                    efd efdVar = vedVar.m0;
                    efdVar.i = vedVar.k0.c;
                    this.c = efdVar;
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
