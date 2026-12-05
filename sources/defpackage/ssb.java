package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class ssb extends tsb {
    public Drawable E;
    public int F;
    public boolean G;
    public final hvb x;
    public ColorDrawable y;

    public ssb(Context context, hvb hvbVar) {
        super(context, hvbVar);
        this.x = hvbVar;
    }

    public void setBackground(boolean z) {
        int i;
        Context context = getContext();
        if (z) {
            i = 2131231236;
        } else {
            i = 2131231235;
        }
        int i2 = lvb.b7;
        hvb hvbVar = this.x;
        Drawable V0 = lvb.V0(context, i, lvb.v0(i2, hvbVar));
        ColorDrawable colorDrawable = new ColorDrawable(lvb.v0(lvb.a7, hvbVar));
        this.y = colorDrawable;
        this.E = V0;
        qo2 qo2Var = new qo2(colorDrawable, V0, 0, 0);
        qo2Var.x = true;
        setBackground(qo2Var);
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        try {
            ColorDrawable colorDrawable = this.y;
            hvb hvbVar = this.x;
            if (colorDrawable != null) {
                colorDrawable.setColor(lvb.v0(lvb.a7, hvbVar));
            }
            if (this.E != null) {
                int v0 = lvb.v0(lvb.b7, hvbVar);
                if (v0 != this.F || !this.G) {
                    this.F = v0;
                    this.G = true;
                    this.E.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
                }
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
