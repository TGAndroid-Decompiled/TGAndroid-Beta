package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class mqb extends nqb {
    public Drawable E;
    public int F;
    public boolean G;
    public final atb x;
    public ColorDrawable y;

    public mqb(Context context, atb atbVar) {
        super(context, atbVar);
        this.x = atbVar;
    }

    public void setBackground(boolean z) {
        int i;
        Context context = getContext();
        if (z) {
            i = 2131231236;
        } else {
            i = 2131231235;
        }
        int i2 = etb.b7;
        atb atbVar = this.x;
        Drawable V0 = etb.V0(context, i, etb.v0(i2, atbVar));
        ColorDrawable colorDrawable = new ColorDrawable(etb.v0(etb.a7, atbVar));
        this.y = colorDrawable;
        this.E = V0;
        co2 co2Var = new co2(colorDrawable, V0, 0, 0);
        co2Var.x = true;
        setBackground(co2Var);
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        try {
            ColorDrawable colorDrawable = this.y;
            atb atbVar = this.x;
            if (colorDrawable != null) {
                colorDrawable.setColor(etb.v0(etb.a7, atbVar));
            }
            if (this.E != null) {
                int v0 = etb.v0(etb.b7, atbVar);
                if (v0 != this.F || !this.G) {
                    this.F = v0;
                    this.G = true;
                    this.E.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
                }
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
