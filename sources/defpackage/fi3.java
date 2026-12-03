package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
public final class fi3 extends po2 {
    public int E;
    public final Drawable F;
    public final Drawable G;
    public final gk3 H;

    public fi3(gk3 gk3Var, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super(drawable, drawable2);
        this.H = gk3Var;
        this.F = drawable3;
        this.G = drawable4;
    }

    @Override
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        gk3 gk3Var = this.H;
        int i3 = gk3Var.b;
        if (i3 == 0) {
            i = wtb.s8;
        } else {
            i = wtb.M8;
        }
        int f = gk3Var.f(i);
        if (this.E != f) {
            this.E = f;
            if (i3 == 0) {
                i2 = wtb.A8;
            } else {
                i2 = wtb.P8;
            }
            int f2 = lo2.f(0.1f, gk3Var.f(i2), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.F.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.G.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
