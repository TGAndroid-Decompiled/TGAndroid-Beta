package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
public final class idd extends nr2 {
    public final kdd P;

    public idd(kdd kddVar) {
        super(2131232858, 0);
        this.P = kddVar;
    }

    @Override
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        kdd kddVar = this.P;
        FrameLayout.LayoutParams layoutParams = kddVar.U;
        if (!kddVar.n0) {
            this.x = 1.0f;
            if (kddVar.a) {
                float max = Math.max(0.0f, Math.min(1.0f, kddVar.b0));
                int i6 = (max > 0.0f ? 1 : (max == 0.0f ? 0 : -1));
                if (i6 == 0) {
                    float intrinsicWidth = this.c.getIntrinsicWidth() * kddVar.b;
                    float f2 = kddVar.b;
                    float intrinsicHeight = this.c.getIntrinsicHeight() * f2;
                    float f3 = (f2 * f) + layoutParams.leftMargin;
                    float height = ((kddVar.R.getHeight() / 2.0f) - (intrinsicHeight / 2.0f)) + layoutParams.topMargin;
                    kddVar.f.set(f3, height, intrinsicWidth + f3, intrinsicHeight + height);
                }
                if (max < 1.0f) {
                    if (kddVar.m0 == null) {
                        kddVar.m0 = new tdd(this.c.getIntrinsicWidth(), this.c.getIntrinsicHeight());
                        kddVar.n();
                    }
                    Drawable drawable = this.c;
                    kddVar.m0.setBounds(drawable.getBounds());
                    tdd tddVar = kddVar.m0;
                    tddVar.i = kddVar.k0.c;
                    this.c = tddVar;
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
