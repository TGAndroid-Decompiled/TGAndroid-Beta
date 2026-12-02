package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class frb extends grb {
    public Drawable E;
    public int F;
    public boolean G;
    public final stb x;
    public ColorDrawable y;

    public frb(Context context, stb stbVar) {
        super(context, stbVar);
        this.x = stbVar;
    }

    public void setBackground(boolean z) {
        int i;
        Context context = getContext();
        if (z) {
            i = 2131231236;
        } else {
            i = 2131231235;
        }
        int i2 = xtb.b7;
        stb stbVar = this.x;
        Drawable V0 = xtb.V0(context, i, xtb.v0(i2, stbVar));
        ColorDrawable colorDrawable = new ColorDrawable(xtb.v0(xtb.a7, stbVar));
        this.y = colorDrawable;
        this.E = V0;
        po2 po2Var = new po2(colorDrawable, V0, 0, 0);
        po2Var.x = true;
        setBackground(po2Var);
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        try {
            ColorDrawable colorDrawable = this.y;
            stb stbVar = this.x;
            if (colorDrawable != null) {
                colorDrawable.setColor(xtb.v0(xtb.a7, stbVar));
            }
            if (this.E != null) {
                int v0 = xtb.v0(xtb.b7, stbVar);
                if (v0 != this.F || !this.G) {
                    this.F = v0;
                    this.G = true;
                    this.E.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
