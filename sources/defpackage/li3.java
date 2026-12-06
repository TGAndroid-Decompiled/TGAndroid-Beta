package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
public final class li3 extends uo2 {
    public int E;
    public final Drawable F;
    public final Drawable G;
    public final mk3 H;

    public li3(mk3 mk3Var, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super(drawable, drawable2);
        this.H = mk3Var;
        this.F = drawable3;
        this.G = drawable4;
    }

    @Override
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        mk3 mk3Var = this.H;
        int i3 = mk3Var.b;
        if (i3 == 0) {
            i = svb.s8;
        } else {
            i = svb.M8;
        }
        int f = mk3Var.f(i);
        if (this.E != f) {
            this.E = f;
            if (i3 == 0) {
                i2 = svb.A8;
            } else {
                i2 = svb.P8;
            }
            int f2 = qo2.f(0.1f, mk3Var.f(i2), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.F.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.G.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
