package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
public final class tg3 extends jn2 {
    public int E;
    public final Drawable F;
    public final Drawable G;
    public final ui3 H;

    public tg3(ui3 ui3Var, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super(drawable, drawable2);
        this.H = ui3Var;
        this.F = drawable3;
        this.G = drawable4;
    }

    @Override
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        ui3 ui3Var = this.H;
        int i3 = ui3Var.b;
        if (i3 == 0) {
            i = xrb.s8;
        } else {
            i = xrb.M8;
        }
        int f = ui3Var.f(i);
        if (this.E != f) {
            this.E = f;
            if (i3 == 0) {
                i2 = xrb.A8;
            } else {
                i2 = xrb.P8;
            }
            int f2 = fn2.f(0.1f, ui3Var.f(i2), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.F.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.G.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
