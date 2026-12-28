package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class mof extends so2 {
    public final oof P;

    public mof(oof oofVar) {
        super(2131232858, 0);
        this.P = oofVar;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        oof oofVar = this.P;
        FrameLayout.LayoutParams layoutParams = oofVar.U;
        if (!oofVar.n0) {
            this.x = 1.0f;
            if (oofVar.a) {
                float max = Math.max(0.0f, Math.min(1.0f, oofVar.b0));
                int i6 = (max > 0.0f ? 1 : (max == 0.0f ? 0 : -1));
                if (i6 == 0) {
                    float intrinsicWidth = this.c.getIntrinsicWidth() * oofVar.b;
                    float f2 = oofVar.b;
                    float intrinsicHeight = this.c.getIntrinsicHeight() * f2;
                    float f3 = (f2 * f) + layoutParams.leftMargin;
                    float height = ((oofVar.R.getHeight() / 2.0f) - (intrinsicHeight / 2.0f)) + layoutParams.topMargin;
                    oofVar.f.set(f3, height, intrinsicWidth + f3, intrinsicHeight + height);
                }
                if (max < 1.0f) {
                    if (oofVar.m0 == null) {
                        oofVar.m0 = new xof(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                        oofVar.n();
                    }
                    Drawable drawable = this.c;
                    oofVar.m0.setBounds(drawable.getBounds());
                    xof xofVar = oofVar.m0;
                    xofVar.i = oofVar.k0.c;
                    this.c = xofVar;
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
