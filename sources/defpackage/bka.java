package defpackage;

import android.view.View;
public final class bka implements View.OnClickListener {
    public final jka a;

    public bka(jka jkaVar) {
        this.a = jkaVar;
    }

    @Override
    public final void onClick(View view) {
        fd9 fd9Var = this.a.j1;
        if (!fd9Var.b() && fd9Var.getAnimatedDrawable() != null) {
            fd9Var.getAnimatedDrawable().I(40);
            fd9Var.d();
        }
    }
}
