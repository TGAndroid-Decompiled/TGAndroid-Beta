package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
public final class mh3 extends co2 {
    public int E;
    public final Drawable F;
    public final Drawable G;
    public final nj3 H;

    public mh3(nj3 nj3Var, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super(drawable, drawable2);
        this.H = nj3Var;
        this.F = drawable3;
        this.G = drawable4;
    }

    @Override
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        nj3 nj3Var = this.H;
        int i3 = nj3Var.b;
        if (i3 == 0) {
            i = etb.s8;
        } else {
            i = etb.M8;
        }
        int f = nj3Var.f(i);
        if (this.E != f) {
            this.E = f;
            if (i3 == 0) {
                i2 = etb.A8;
            } else {
                i2 = etb.P8;
            }
            int f2 = yn2.f(0.1f, nj3Var.f(i2), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.F.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.G.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
