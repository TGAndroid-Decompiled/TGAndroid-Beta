package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class pvb extends qvb {
    public Drawable E;
    public int F;
    public boolean G;
    public final cyb x;
    public ColorDrawable y;

    public pvb(Context context, cyb cybVar) {
        super(context, cybVar);
        this.x = cybVar;
    }

    public void setBackground(boolean z) {
        int i;
        Context context = getContext();
        if (z) {
            i = 2131231236;
        } else {
            i = 2131231235;
        }
        int i2 = gyb.V6;
        cyb cybVar = this.x;
        Drawable V0 = gyb.V0(context, i, gyb.u0(i2, cybVar));
        ColorDrawable colorDrawable = new ColorDrawable(gyb.u0(gyb.U6, cybVar));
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
            cyb cybVar = this.x;
            if (colorDrawable != null) {
                colorDrawable.setColor(gyb.u0(gyb.U6, cybVar));
            }
            if (this.E != null) {
                int u0 = gyb.u0(gyb.V6, cybVar);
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
