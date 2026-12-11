package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class qtb extends rtb {
    public Drawable E;
    public int F;
    public boolean G;
    public final ewb x;
    public ColorDrawable y;

    public qtb(Context context, ewb ewbVar) {
        super(context, ewbVar);
        this.x = ewbVar;
    }

    public void setBackground(boolean z) {
        int i;
        Context context = getContext();
        if (z) {
            i = 2131231236;
        } else {
            i = 2131231235;
        }
        int i2 = jwb.b7;
        ewb ewbVar = this.x;
        Drawable W0 = jwb.W0(context, i, jwb.w0(i2, ewbVar));
        ColorDrawable colorDrawable = new ColorDrawable(jwb.w0(jwb.a7, ewbVar));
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
            ewb ewbVar = this.x;
            if (colorDrawable != null) {
                colorDrawable.setColor(jwb.w0(jwb.a7, ewbVar));
            }
            if (this.E != null) {
                int w0 = jwb.w0(jwb.b7, ewbVar);
                if (w0 != this.F || !this.G) {
                    this.F = w0;
                    this.G = true;
                    this.E.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
