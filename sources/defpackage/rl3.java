package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
public final class rl3 extends pq2 {
    public int H;
    public final Drawable I;
    public final Drawable J;
    public final qn3 K;

    public rl3(qn3 qn3Var, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super(drawable, drawable2);
        this.K = qn3Var;
        this.I = drawable3;
        this.J = drawable4;
    }

    @Override
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        qn3 qn3Var = this.K;
        int i3 = qn3Var.b;
        if (i3 == 0) {
            i = j6c.m8;
        } else {
            i = j6c.G8;
        }
        int f = qn3Var.f(i);
        if (this.H != f) {
            this.H = f;
            if (i3 == 0) {
                i2 = j6c.u8;
            } else {
                i2 = j6c.J8;
            }
            int f2 = lq2.f(0.1f, qn3Var.f(i2), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.I.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.J.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
