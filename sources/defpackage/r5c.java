package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class r5c extends s5c {
    public Drawable H;
    public int I;
    public boolean J;
    public final h8c x;
    public ColorDrawable y;

    public r5c(Context context, h8c h8cVar) {
        super(context, h8cVar);
        this.x = h8cVar;
    }

    public void setBackground(boolean z) {
        int i;
        Context context = getContext();
        if (z) {
            i = 2131231239;
        } else {
            i = 2131231238;
        }
        int i2 = l8c.V6;
        h8c h8cVar = this.x;
        Drawable X0 = l8c.X0(context, i, l8c.u0(i2, h8cVar));
        ColorDrawable colorDrawable = new ColorDrawable(l8c.u0(l8c.U6, h8cVar));
        this.y = colorDrawable;
        this.H = X0;
        sr2 sr2Var = new sr2(colorDrawable, X0, 0, 0);
        sr2Var.x = true;
        setBackground(sr2Var);
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        try {
            ColorDrawable colorDrawable = this.y;
            h8c h8cVar = this.x;
            if (colorDrawable != null) {
                colorDrawable.setColor(l8c.u0(l8c.U6, h8cVar));
            }
            if (this.H != null) {
                int u0 = l8c.u0(l8c.V6, h8cVar);
                if (u0 != this.I || !this.J) {
                    this.I = u0;
                    this.J = true;
                    this.H.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
                }
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
