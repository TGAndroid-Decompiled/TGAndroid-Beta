package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
public final class ai3 extends in2 {
    public int H;
    public final Drawable I;
    public final Drawable J;
    public final bk3 K;

    public ai3(bk3 bk3Var, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super(drawable, drawable2);
        this.K = bk3Var;
        this.I = drawable3;
        this.J = drawable4;
    }

    @Override
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        bk3 bk3Var = this.K;
        int i3 = bk3Var.b;
        if (i3 == 0) {
            i = ave.m8;
        } else {
            i = ave.G8;
        }
        int f = bk3Var.f(i);
        if (this.H != f) {
            this.H = f;
            if (i3 == 0) {
                i2 = ave.u8;
            } else {
                i2 = ave.J8;
            }
            int f2 = en2.f(0.1f, bk3Var.f(i2), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.I.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.J.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
