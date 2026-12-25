package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class l4c extends m4c {
    public Drawable H;
    public int I;
    public boolean J;
    public final z6c x;
    public ColorDrawable y;

    public l4c(Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.x = z6cVar;
    }

    public void setBackground(boolean z) {
        int i;
        Context context = getContext();
        if (z) {
            i = 2131231239;
        } else {
            i = 2131231238;
        }
        int i2 = d7c.V6;
        z6c z6cVar = this.x;
        Drawable X0 = d7c.X0(context, i, d7c.u0(i2, z6cVar));
        ColorDrawable colorDrawable = new ColorDrawable(d7c.u0(d7c.U6, z6cVar));
        this.y = colorDrawable;
        this.H = X0;
        qr2 qr2Var = new qr2(colorDrawable, X0, 0, 0);
        qr2Var.x = true;
        setBackground(qr2Var);
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        try {
            ColorDrawable colorDrawable = this.y;
            z6c z6cVar = this.x;
            if (colorDrawable != null) {
                colorDrawable.setColor(d7c.u0(d7c.U6, z6cVar));
            }
            if (this.H != null) {
                int u0 = d7c.u0(d7c.V6, z6cVar);
                if (u0 != this.I || !this.J) {
                    this.I = u0;
                    this.J = true;
                    this.H.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
