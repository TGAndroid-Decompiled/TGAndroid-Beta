package defpackage;

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
public final class vm3 extends sr2 {
    public int H;
    public final Drawable I;
    public final Drawable J;
    public final vo3 K;

    public vm3(vo3 vo3Var, Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super(drawable, drawable2);
        this.K = vo3Var;
        this.I = drawable3;
        this.J = drawable4;
    }

    @Override
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        vo3 vo3Var = this.K;
        int i3 = vo3Var.b;
        if (i3 == 0) {
            i = l8c.m8;
        } else {
            i = l8c.G8;
        }
        int f = vo3Var.f(i);
        if (this.H != f) {
            this.H = f;
            if (i3 == 0) {
                i2 = l8c.u8;
            } else {
                i2 = l8c.J8;
            }
            int f2 = or2.f(0.1f, vo3Var.f(i2), f);
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            this.I.setColorFilter(new PorterDuffColorFilter(f2, mode));
            this.J.setColorFilter(new PorterDuffColorFilter(f, mode));
        }
        super.draw(canvas);
    }
}
