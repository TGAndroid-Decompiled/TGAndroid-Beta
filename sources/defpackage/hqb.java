package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class hqb extends iqb {
    public Drawable E;
    public int F;
    public boolean G;
    public final vsb x;
    public ColorDrawable y;

    public hqb(Context context, vsb vsbVar) {
        super(context, vsbVar);
        this.x = vsbVar;
    }

    public void setBackground(boolean z) {
        int i;
        Context context = getContext();
        if (z) {
            i = 2131231236;
        } else {
            i = 2131231235;
        }
        int i2 = zsb.b7;
        vsb vsbVar = this.x;
        Drawable V0 = zsb.V0(context, i, zsb.v0(i2, vsbVar));
        ColorDrawable colorDrawable = new ColorDrawable(zsb.v0(zsb.a7, vsbVar));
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
            vsb vsbVar = this.x;
            if (colorDrawable != null) {
                colorDrawable.setColor(zsb.v0(zsb.a7, vsbVar));
            }
            if (this.E != null) {
                int v0 = zsb.v0(zsb.b7, vsbVar);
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
