package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class aye extends hr2 {
    public final cye P;

    public aye(cye cyeVar) {
        super(2131232858, 0);
        this.P = cyeVar;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        cye cyeVar = this.P;
        FrameLayout.LayoutParams layoutParams = cyeVar.U;
        if (!cyeVar.n0) {
            this.x = 1.0f;
            if (cyeVar.a) {
                float max = Math.max(0.0f, Math.min(1.0f, cyeVar.b0));
                int i6 = (max > 0.0f ? 1 : (max == 0.0f ? 0 : -1));
                if (i6 == 0) {
                    float intrinsicWidth = this.c.getIntrinsicWidth() * cyeVar.b;
                    float f2 = cyeVar.b;
                    float intrinsicHeight = this.c.getIntrinsicHeight() * f2;
                    float f3 = (f2 * f) + layoutParams.leftMargin;
                    float height = ((cyeVar.R.getHeight() / 2.0f) - (intrinsicHeight / 2.0f)) + layoutParams.topMargin;
                    cyeVar.f.set(f3, height, intrinsicWidth + f3, intrinsicHeight + height);
                }
                if (max < 1.0f) {
                    if (cyeVar.m0 == null) {
                        cyeVar.m0 = new lye(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                        cyeVar.n();
                    }
                    Drawable drawable = this.c;
                    cyeVar.m0.setBounds(drawable.getBounds());
                    lye lyeVar = cyeVar.m0;
                    lyeVar.i = cyeVar.k0.c;
                    this.c = lyeVar;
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
