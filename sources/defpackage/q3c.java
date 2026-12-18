package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class q3c extends r3c {
    public Drawable H;
    public int I;
    public boolean J;
    public final f6c x;
    public ColorDrawable y;

    public q3c(Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.x = f6cVar;
    }

    public void setBackground(boolean z) {
        int i;
        Context context = getContext();
        if (z) {
            i = 2131231238;
        } else {
            i = 2131231237;
        }
        int i2 = j6c.V6;
        f6c f6cVar = this.x;
        Drawable V0 = j6c.V0(context, i, j6c.u0(i2, f6cVar));
        ColorDrawable colorDrawable = new ColorDrawable(j6c.u0(j6c.U6, f6cVar));
        this.y = colorDrawable;
        this.H = V0;
        pq2 pq2Var = new pq2(colorDrawable, V0, 0, 0);
        pq2Var.x = true;
        setBackground(pq2Var);
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        try {
            ColorDrawable colorDrawable = this.y;
            f6c f6cVar = this.x;
            if (colorDrawable != null) {
                colorDrawable.setColor(j6c.u0(j6c.U6, f6cVar));
            }
            if (this.H != null) {
                int u0 = j6c.u0(j6c.V6, f6cVar);
                if (u0 != this.I || !this.J) {
                    this.I = u0;
                    this.J = true;
                    this.H.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
