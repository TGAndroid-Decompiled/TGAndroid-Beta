package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class fcd extends mq2 {
    public final hcd P;

    public fcd(hcd hcdVar) {
        super(2131232857, 0);
        this.P = hcdVar;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        hcd hcdVar = this.P;
        FrameLayout.LayoutParams layoutParams = hcdVar.U;
        if (!hcdVar.n0) {
            this.x = 1.0f;
            if (hcdVar.a) {
                float max = Math.max(0.0f, Math.min(1.0f, hcdVar.b0));
                int i6 = (max > 0.0f ? 1 : (max == 0.0f ? 0 : -1));
                if (i6 == 0) {
                    float intrinsicWidth = this.c.getIntrinsicWidth() * hcdVar.b;
                    float f2 = hcdVar.b;
                    float intrinsicHeight = this.c.getIntrinsicHeight() * f2;
                    float f3 = (f2 * f) + layoutParams.leftMargin;
                    float height = ((hcdVar.R.getHeight() / 2.0f) - (intrinsicHeight / 2.0f)) + layoutParams.topMargin;
                    hcdVar.f.set(f3, height, intrinsicWidth + f3, intrinsicHeight + height);
                }
                if (max < 1.0f) {
                    if (hcdVar.m0 == null) {
                        hcdVar.m0 = new qcd(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                        hcdVar.m();
                    }
                    Drawable drawable = this.c;
                    hcdVar.m0.setBounds(drawable.getBounds());
                    qcd qcdVar = hcdVar.m0;
                    qcdVar.i = hcdVar.k0.c;
                    this.c = qcdVar;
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
