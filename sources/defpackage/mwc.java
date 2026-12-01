package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class mwc extends zn2 {
    public final owc M;

    public mwc(owc owcVar) {
        super(2131232845, 0);
        this.M = owcVar;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        owc owcVar = this.M;
        FrameLayout.LayoutParams layoutParams = owcVar.Q;
        if (!owcVar.j0) {
            this.x = 1.0f;
            if (owcVar.a) {
                float max = Math.max(0.0f, Math.min(1.0f, owcVar.U));
                int i6 = (max > 0.0f ? 1 : (max == 0.0f ? 0 : -1));
                if (i6 == 0) {
                    float intrinsicWidth = this.c.getIntrinsicWidth() * owcVar.b;
                    float f2 = owcVar.b;
                    float intrinsicHeight = this.c.getIntrinsicHeight() * f2;
                    float f3 = (f2 * f) + layoutParams.leftMargin;
                    float height = ((owcVar.O.getHeight() / 2.0f) - (intrinsicHeight / 2.0f)) + layoutParams.topMargin;
                    owcVar.f.set(f3, height, intrinsicWidth + f3, intrinsicHeight + height);
                }
                if (max < 1.0f) {
                    if (owcVar.i0 == null) {
                        owcVar.i0 = new xwc(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                        owcVar.m();
                    }
                    Drawable drawable = this.c;
                    owcVar.i0.setBounds(drawable.getBounds());
                    xwc xwcVar = owcVar.i0;
                    xwcVar.i = owcVar.g0.c;
                    this.c = xwcVar;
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
