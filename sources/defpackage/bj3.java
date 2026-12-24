package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
public final class bj3 extends jp2 {
    public int E;
    public final Drawable F;
    public final Drawable G;
    public final cl3 H;

    public bj3(cl3 cl3Var, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super(drawable, drawable2);
        this.H = cl3Var;
        this.F = drawable3;
        this.G = drawable4;
    }

    @Override
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        cl3 cl3Var = this.H;
        int i3 = cl3Var.b;
        if (i3 == 0) {
            i = p0c.m8;
        } else {
            i = p0c.G8;
        }
        int f = cl3Var.f(i);
        if (this.E != f) {
            this.E = f;
            if (i3 == 0) {
                i2 = p0c.u8;
            } else {
                i2 = p0c.J8;
            }
            int f2 = fp2.f(0.1f, cl3Var.f(i2), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.F.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.G.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
