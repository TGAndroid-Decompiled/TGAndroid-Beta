package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
public final class iob extends job {
    public Drawable E;
    public int F;
    public boolean G;
    public final wqb x;
    public ColorDrawable y;

    public iob(Context context, wqb wqbVar) {
        super(context, wqbVar);
        this.x = wqbVar;
    }

    public void setBackground(boolean z) {
        int i;
        Context context = getContext();
        if (z) {
            i = 2131231234;
        } else {
            i = 2131231233;
        }
        int i2 = brb.b7;
        wqb wqbVar = this.x;
        Drawable V0 = brb.V0(context, i, brb.v0(i2, wqbVar));
        ColorDrawable colorDrawable = new ColorDrawable(brb.v0(brb.a7, wqbVar));
        this.y = colorDrawable;
        this.E = V0;
        go2 go2Var = new go2(colorDrawable, V0, 0, 0);
        go2Var.x = true;
        setBackground(go2Var);
    }

    @Override
    public final void updateColors() {
        super.updateColors();
        try {
            ColorDrawable colorDrawable = this.y;
            wqb wqbVar = this.x;
            if (colorDrawable != null) {
                colorDrawable.setColor(brb.v0(brb.a7, wqbVar));
            }
            if (this.E != null) {
                int v0 = brb.v0(brb.b7, wqbVar);
                if (v0 != this.F || !this.G) {
                    this.F = v0;
                    this.G = true;
                    this.E.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
