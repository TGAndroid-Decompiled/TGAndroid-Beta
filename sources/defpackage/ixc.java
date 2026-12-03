package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class ixc extends mo2 {
    public final kxc M;

    public ixc(kxc kxcVar) {
        super(2131232846, 0);
        this.M = kxcVar;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        kxc kxcVar = this.M;
        FrameLayout.LayoutParams layoutParams = kxcVar.Q;
        if (!kxcVar.j0) {
            this.x = 1.0f;
            if (kxcVar.a) {
                float max = Math.max(0.0f, Math.min(1.0f, kxcVar.U));
                int i6 = (max > 0.0f ? 1 : (max == 0.0f ? 0 : -1));
                if (i6 == 0) {
                    float intrinsicWidth = this.c.getIntrinsicWidth() * kxcVar.b;
                    float f2 = kxcVar.b;
                    float intrinsicHeight = this.c.getIntrinsicHeight() * f2;
                    float f3 = (f2 * f) + layoutParams.leftMargin;
                    float height = ((kxcVar.O.getHeight() / 2.0f) - (intrinsicHeight / 2.0f)) + layoutParams.topMargin;
                    kxcVar.f.set(f3, height, intrinsicWidth + f3, intrinsicHeight + height);
                }
                if (max < 1.0f) {
                    if (kxcVar.i0 == null) {
                        kxcVar.i0 = new txc(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                        kxcVar.m();
                    }
                    Drawable drawable = this.c;
                    kxcVar.i0.setBounds(drawable.getBounds());
                    txc txcVar = kxcVar.i0;
                    txcVar.i = kxcVar.g0.c;
                    this.c = txcVar;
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
