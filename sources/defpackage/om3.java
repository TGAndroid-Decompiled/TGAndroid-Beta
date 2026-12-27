package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
public final class om3 extends kr2 {
    public int H;
    public final Drawable I;
    public final Drawable J;
    public final oo3 K;

    public om3(oo3 oo3Var, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super(drawable, drawable2);
        this.K = oo3Var;
        this.I = drawable3;
        this.J = drawable4;
    }

    @Override
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        oo3 oo3Var = this.K;
        int i3 = oo3Var.b;
        if (i3 == 0) {
            i = ord.m8;
        } else {
            i = ord.G8;
        }
        int f = oo3Var.f(i);
        if (this.H != f) {
            this.H = f;
            if (i3 == 0) {
                i2 = ord.u8;
            } else {
                i2 = ord.J8;
            }
            int f2 = gr2.f(0.1f, oo3Var.f(i2), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.I.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.J.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
