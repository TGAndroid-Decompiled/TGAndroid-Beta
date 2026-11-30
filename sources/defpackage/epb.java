package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class epb extends fpb {
    public Drawable E;
    public int F;
    public boolean G;
    public final trb x;
    public ColorDrawable y;

    public epb(Context context, trb trbVar) {
        super(context, trbVar);
        this.x = trbVar;
    }

    public void setBackground(boolean z) {
        int i;
        Context context = getContext();
        if (z) {
            i = 2131231236;
        } else {
            i = 2131231235;
        }
        int i2 = xrb.b7;
        trb trbVar = this.x;
        Drawable V0 = xrb.V0(context, i, xrb.v0(i2, trbVar));
        ColorDrawable colorDrawable = new ColorDrawable(xrb.v0(xrb.a7, trbVar));
        this.y = colorDrawable;
        this.E = V0;
        jn2 jn2Var = new jn2(colorDrawable, V0, 0, 0);
        jn2Var.x = true;
        setBackground(jn2Var);
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        try {
            ColorDrawable colorDrawable = this.y;
            trb trbVar = this.x;
            if (colorDrawable != null) {
                colorDrawable.setColor(xrb.v0(xrb.a7, trbVar));
            }
            if (this.E != null) {
                int v0 = xrb.v0(xrb.b7, trbVar);
                if (v0 != this.F || !this.G) {
                    this.F = v0;
                    this.G = true;
                    this.E.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
