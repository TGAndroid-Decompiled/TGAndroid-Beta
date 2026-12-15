package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class nvb extends ovb {
    public Drawable E;
    public int F;
    public boolean G;
    public final ayb x;
    public ColorDrawable y;

    public nvb(Context context, ayb aybVar) {
        super(context, aybVar);
        this.x = aybVar;
    }

    public void setBackground(boolean z) {
        int i;
        Context context = getContext();
        if (z) {
            i = 2131231236;
        } else {
            i = 2131231235;
        }
        int i2 = eyb.V6;
        ayb aybVar = this.x;
        Drawable V0 = eyb.V0(context, i, eyb.u0(i2, aybVar));
        ColorDrawable colorDrawable = new ColorDrawable(eyb.u0(eyb.U6, aybVar));
        this.y = colorDrawable;
        this.E = V0;
        lp2 lp2Var = new lp2(colorDrawable, V0, 0, 0);
        lp2Var.x = true;
        setBackground(lp2Var);
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        try {
            ColorDrawable colorDrawable = this.y;
            ayb aybVar = this.x;
            if (colorDrawable != null) {
                colorDrawable.setColor(eyb.u0(eyb.U6, aybVar));
            }
            if (this.E != null) {
                int u0 = eyb.u0(eyb.V6, aybVar);
                if (u0 != this.F || !this.G) {
                    this.F = u0;
                    this.G = true;
                    this.E.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
