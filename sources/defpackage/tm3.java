package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
public final class tm3 extends qr2 {
    public int H;
    public final Drawable I;
    public final Drawable J;
    public final to3 K;

    public tm3(to3 to3Var, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super(drawable, drawable2);
        this.K = to3Var;
        this.I = drawable3;
        this.J = drawable4;
    }

    @Override
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        to3 to3Var = this.K;
        int i3 = to3Var.b;
        if (i3 == 0) {
            i = d7c.m8;
        } else {
            i = d7c.G8;
        }
        int f = to3Var.f(i);
        if (this.H != f) {
            this.H = f;
            if (i3 == 0) {
                i2 = d7c.u8;
            } else {
                i2 = d7c.J8;
            }
            int f2 = mr2.f(0.1f, to3Var.f(i2), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.I.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.J.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
