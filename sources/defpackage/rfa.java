package defpackage;

import android.view.View;
public final class rfa implements View.OnClickListener {
    public final zfa a;

    public rfa(zfa zfaVar) {
        this.a = zfaVar;
    }

    @Override
    public final void onClick(View view) {
        x89 x89Var = this.a.j1;
        if (!x89Var.b() && x89Var.getAnimatedDrawable() != null) {
            x89Var.getAnimatedDrawable().I(40);
            x89Var.d();
        }
    }
}
