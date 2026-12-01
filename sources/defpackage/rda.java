package defpackage;

import android.view.View;
public final class rda implements View.OnClickListener {
    public final zda a;

    public rda(zda zdaVar) {
        this.a = zdaVar;
    }

    @Override
    public final void onClick(View view) {
        r69 r69Var = this.a.j1;
        if (!r69Var.b() && r69Var.getAnimatedDrawable() != null) {
            r69Var.getAnimatedDrawable().H(40);
            r69Var.d();
        }
    }
}
