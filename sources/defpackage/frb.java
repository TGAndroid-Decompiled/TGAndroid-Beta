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
        int i2 = wtb.b7;
        stb stbVar = this.x;
        Drawable V0 = wtb.V0(context, i, wtb.v0(i2, stbVar));
        ColorDrawable colorDrawable = new ColorDrawable(wtb.v0(wtb.a7, stbVar));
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
            stb stbVar = this.x;
            if (colorDrawable != null) {
                colorDrawable.setColor(wtb.v0(wtb.a7, stbVar));
            }
            if (this.E != null) {
                int v0 = wtb.v0(wtb.b7, stbVar);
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
