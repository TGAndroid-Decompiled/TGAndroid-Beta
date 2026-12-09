package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
public final class ri3 extends zo2 {
    public int E;
    public final Drawable F;
    public final Drawable G;
    public final qk3 H;

    public ri3(qk3 qk3Var, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super(drawable, drawable2);
        this.H = qk3Var;
        this.F = drawable3;
        this.G = drawable4;
    }

    @Override
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        qk3 qk3Var = this.H;
        int i3 = qk3Var.b;
        if (i3 == 0) {
            i = nwb.s8;
        } else {
            i = nwb.M8;
        }
        int f = qk3Var.f(i);
        if (this.E != f) {
            this.E = f;
            if (i3 == 0) {
                i2 = nwb.A8;
            } else {
                i2 = nwb.P8;
            }
            int f2 = vo2.f(0.1f, qk3Var.f(i2), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.F.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.G.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
