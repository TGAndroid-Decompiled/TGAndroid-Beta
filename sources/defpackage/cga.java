package defpackage;

import android.view.View;
public final class cga implements View.OnClickListener {
    public final kga a;

    public cga(kga kgaVar) {
        this.a = kgaVar;
    }

    @Override
    public final void onClick(View view) {
        g99 g99Var = this.a.j1;
        if (!g99Var.b() && g99Var.getAnimatedDrawable() != null) {
            g99Var.getAnimatedDrawable().I(40);
            g99Var.d();
        }
    }
}
