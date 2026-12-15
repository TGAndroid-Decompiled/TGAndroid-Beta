package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class evb extends fvb {
    public Drawable E;
    public int F;
    public boolean G;
    public final rxb x;
    public ColorDrawable y;

    public evb(Context context, rxb rxbVar) {
        super(context, rxbVar);
        this.x = rxbVar;
    }

    public void setBackground(boolean z) {
        int i;
        Context context = getContext();
        if (z) {
            i = 2131231236;
        } else {
            i = 2131231235;
        }
        int i2 = vxb.V6;
        rxb rxbVar = this.x;
        Drawable V0 = vxb.V0(context, i, vxb.u0(i2, rxbVar));
        ColorDrawable colorDrawable = new ColorDrawable(vxb.u0(vxb.U6, rxbVar));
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
            rxb rxbVar = this.x;
            if (colorDrawable != null) {
                colorDrawable.setColor(vxb.u0(vxb.U6, rxbVar));
            }
            if (this.E != null) {
                int u0 = vxb.u0(vxb.V6, rxbVar);
                if (u0 != this.F || !this.G) {
                    this.F = u0;
                    this.G = true;
                    this.E.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
