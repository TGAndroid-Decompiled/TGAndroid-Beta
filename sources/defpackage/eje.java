package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class eje extends fje {
    public Drawable H;
    public int I;
    public boolean J;
    public final ule x;
    public ColorDrawable y;

    public eje(Context context, ule uleVar) {
        super(context, uleVar);
        this.x = uleVar;
    }

    public void setBackground(boolean z) {
        int i;
        Context context = getContext();
        if (z) {
            i = 2131231239;
        } else {
            i = 2131231238;
        }
        int i2 = yle.V6;
        ule uleVar = this.x;
        Drawable X0 = yle.X0(context, i, yle.u0(i2, uleVar));
        ColorDrawable colorDrawable = new ColorDrawable(yle.u0(yle.U6, uleVar));
        this.y = colorDrawable;
        this.H = X0;
        wo2 wo2Var = new wo2(colorDrawable, X0, 0, 0);
        wo2Var.x = true;
        setBackground(wo2Var);
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        try {
            ColorDrawable colorDrawable = this.y;
            ule uleVar = this.x;
            if (colorDrawable != null) {
                colorDrawable.setColor(yle.u0(yle.U6, uleVar));
            }
            if (this.H != null) {
                int u0 = yle.u0(yle.V6, uleVar);
                if (u0 != this.I || !this.J) {
                    this.I = u0;
                    this.J = true;
                    this.H.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
