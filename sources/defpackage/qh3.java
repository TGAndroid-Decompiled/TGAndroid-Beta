package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
public final class qh3 extends go2 {
    public int E;
    public final Drawable F;
    public final Drawable G;
    public final pj3 H;

    public qh3(pj3 pj3Var, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super(drawable, drawable2);
        this.H = pj3Var;
        this.F = drawable3;
        this.G = drawable4;
    }

    @Override
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        pj3 pj3Var = this.H;
        int i3 = pj3Var.b;
        if (i3 == 0) {
            i = brb.s8;
        } else {
            i = brb.M8;
        }
        int f = pj3Var.f(i);
        if (this.E != f) {
            this.E = f;
            if (i3 == 0) {
                i2 = brb.A8;
            } else {
                i2 = brb.P8;
            }
            int f2 = co2.f(0.1f, pj3Var.f(i2), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.F.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.G.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
