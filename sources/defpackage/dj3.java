package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
public final class dj3 extends lp2 {
    public int E;
    public final Drawable F;
    public final Drawable G;
    public final dl3 H;

    public dj3(dl3 dl3Var, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super(drawable, drawable2);
        this.H = dl3Var;
        this.F = drawable3;
        this.G = drawable4;
    }

    @Override
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        dl3 dl3Var = this.H;
        int i3 = dl3Var.b;
        if (i3 == 0) {
            i = eyb.m8;
        } else {
            i = eyb.G8;
        }
        int f = dl3Var.f(i);
        if (this.E != f) {
            this.E = f;
            if (i3 == 0) {
                i2 = eyb.u8;
            } else {
                i2 = eyb.J8;
            }
            int f2 = hp2.f(0.1f, dl3Var.f(i2), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.F.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.G.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
