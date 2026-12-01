package defpackage;

import android.view.View;
public final class vda implements View.OnClickListener {
    public final dea a;

    public vda(dea deaVar) {
        this.a = deaVar;
    }

    @Override
    public final void onClick(View view) {
        w69 w69Var = this.a.j1;
        if (!w69Var.b() && w69Var.getAnimatedDrawable() != null) {
            w69Var.getAnimatedDrawable().H(40);
            w69Var.d();
        }
    }
}
