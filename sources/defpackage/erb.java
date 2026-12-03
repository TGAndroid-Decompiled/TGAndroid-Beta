package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class erb extends frb {
    public Drawable E;
    public int F;
    public boolean G;
    public final rtb x;
    public ColorDrawable y;

    public erb(Context context, rtb rtbVar) {
        super(context, rtbVar);
        this.x = rtbVar;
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
        rtb rtbVar = this.x;
        Drawable V0 = wtb.V0(context, i, wtb.v0(i2, rtbVar));
        ColorDrawable colorDrawable = new ColorDrawable(wtb.v0(wtb.a7, rtbVar));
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
            rtb rtbVar = this.x;
            if (colorDrawable != null) {
                colorDrawable.setColor(wtb.v0(wtb.a7, rtbVar));
            }
            if (this.E != null) {
                int v0 = wtb.v0(wtb.b7, rtbVar);
                if (v0 != this.F || !this.G) {
                    this.F = v0;
                    this.G = true;
                    this.E.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
                }
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }
}
