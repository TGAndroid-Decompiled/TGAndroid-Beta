package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class vtb extends wtb {
    public Drawable E;
    public int F;
    public boolean G;
    public final iwb x;
    public ColorDrawable y;

    public vtb(Context context, iwb iwbVar) {
        super(context, iwbVar);
        this.x = iwbVar;
    }

    public void setBackground(boolean z) {
        int i;
        Context context = getContext();
        if (z) {
            i = 2131231236;
        } else {
            i = 2131231235;
        }
        int i2 = nwb.b7;
        iwb iwbVar = this.x;
        Drawable W0 = nwb.W0(context, i, nwb.w0(i2, iwbVar));
        ColorDrawable colorDrawable = new ColorDrawable(nwb.w0(nwb.a7, iwbVar));
        this.y = colorDrawable;
        this.E = W0;
        zo2 zo2Var = new zo2(colorDrawable, W0, 0, 0);
        zo2Var.x = true;
        setBackground(zo2Var);
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        try {
            ColorDrawable colorDrawable = this.y;
            iwb iwbVar = this.x;
            if (colorDrawable != null) {
                colorDrawable.setColor(nwb.w0(nwb.a7, iwbVar));
            }
            if (this.E != null) {
                int w0 = nwb.w0(nwb.b7, iwbVar);
                if (w0 != this.F || !this.G) {
                    this.F = w0;
                    this.G = true;
                    this.E.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
