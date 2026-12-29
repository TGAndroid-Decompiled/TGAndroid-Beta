package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
public final class rj3 extends wo2 {
    public int H;
    public final Drawable I;
    public final Drawable J;
    public final rl3 K;

    public rj3(rl3 rl3Var, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super(drawable, drawable2);
        this.K = rl3Var;
        this.I = drawable3;
        this.J = drawable4;
    }

    @Override
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        rl3 rl3Var = this.K;
        int i3 = rl3Var.b;
        if (i3 == 0) {
            i = yle.m8;
        } else {
            i = yle.G8;
        }
        int f = rl3Var.f(i);
        if (this.H != f) {
            this.H = f;
            if (i3 == 0) {
                i2 = yle.u8;
            } else {
                i2 = yle.J8;
            }
            int f2 = so2.f(0.1f, rl3Var.f(i2), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.I.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.J.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
