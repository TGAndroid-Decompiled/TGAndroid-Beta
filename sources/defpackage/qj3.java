package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
public final class qj3 extends vo2 {
    public int H;
    public final Drawable I;
    public final Drawable J;
    public final ql3 K;

    public qj3(ql3 ql3Var, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super(drawable, drawable2);
        this.K = ql3Var;
        this.I = drawable3;
        this.J = drawable4;
    }

    @Override
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        ql3 ql3Var = this.K;
        int i3 = ql3Var.b;
        if (i3 == 0) {
            i = aje.m8;
        } else {
            i = aje.G8;
        }
        int f = ql3Var.f(i);
        if (this.H != f) {
            this.H = f;
            if (i3 == 0) {
                i2 = aje.u8;
            } else {
                i2 = aje.J8;
            }
            int f2 = ro2.f(0.1f, ql3Var.f(i2), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.I.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.J.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
