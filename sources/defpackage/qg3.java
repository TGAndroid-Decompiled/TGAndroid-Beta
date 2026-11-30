package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
public final class qg3 extends in2 {
    public int E;
    public final Drawable F;
    public final Drawable G;
    public final ri3 H;

    public qg3(ri3 ri3Var, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super(drawable, drawable2);
        this.H = ri3Var;
        this.F = drawable3;
        this.G = drawable4;
    }

    @Override
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        ri3 ri3Var = this.H;
        int i3 = ri3Var.b;
        if (i3 == 0) {
            i = pqb.s8;
        } else {
            i = pqb.M8;
        }
        int f = ri3Var.f(i);
        if (this.E != f) {
            this.E = f;
            if (i3 == 0) {
                i2 = pqb.A8;
            } else {
                i2 = pqb.P8;
            }
            int f2 = en2.f(0.1f, ri3Var.f(i2), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.F.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.G.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
