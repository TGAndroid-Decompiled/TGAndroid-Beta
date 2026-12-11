package defpackage;

import android.view.View;
public final class pga implements View.OnClickListener {
    public final xga a;

    public pga(xga xgaVar) {
        this.a = xgaVar;
    }

    @Override
    public final void onClick(View view) {
        ca9 ca9Var = this.a.j1;
        if (!ca9Var.b() && ca9Var.getAnimatedDrawable() != null) {
            ca9Var.getAnimatedDrawable().I(40);
            ca9Var.d();
        }
    }
}
