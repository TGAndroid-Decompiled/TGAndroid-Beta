package defpackage;

import android.view.View;
public final class kea implements View.OnClickListener {
    public final sea a;

    public kea(sea seaVar) {
        this.a = seaVar;
    }

    @Override
    public final void onClick(View view) {
        o79 o79Var = this.a.j1;
        if (!o79Var.b() && o79Var.getAnimatedDrawable() != null) {
            o79Var.getAnimatedDrawable().I(40);
            o79Var.d();
        }
    }
}
