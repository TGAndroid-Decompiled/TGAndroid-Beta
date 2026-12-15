package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class lvb extends mvb {
    public Drawable E;
    public int F;
    public boolean G;
    public final yxb x;
    public ColorDrawable y;

    public lvb(Context context, yxb yxbVar) {
        super(context, yxbVar);
        this.x = yxbVar;
    }

    public void setBackground(boolean z) {
        int i;
        Context context = getContext();
        if (z) {
            i = 2131231236;
        } else {
            i = 2131231235;
        }
        int i2 = cyb.V6;
        yxb yxbVar = this.x;
        Drawable V0 = cyb.V0(context, i, cyb.u0(i2, yxbVar));
        ColorDrawable colorDrawable = new ColorDrawable(cyb.u0(cyb.U6, yxbVar));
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
            yxb yxbVar = this.x;
            if (colorDrawable != null) {
                colorDrawable.setColor(cyb.u0(cyb.U6, yxbVar));
            }
            if (this.E != null) {
                int u0 = cyb.u0(cyb.V6, yxbVar);
                if (u0 != this.F || !this.G) {
                    this.F = u0;
                    this.G = true;
                    this.E.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
                }
            }
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }
}
