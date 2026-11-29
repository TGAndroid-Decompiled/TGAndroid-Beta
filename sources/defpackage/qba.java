package defpackage;

import android.view.View;
public final class qba implements View.OnClickListener {
    public final yba a;

    public qba(yba ybaVar) {
        this.a = ybaVar;
    }

    @Override
    public final void onClick(View view) {
        t49 t49Var = this.a.n1;
        if (!t49Var.b() && t49Var.getAnimatedDrawable() != null) {
            t49Var.getAnimatedDrawable().H(40);
            t49Var.d();
        }
    }
}
