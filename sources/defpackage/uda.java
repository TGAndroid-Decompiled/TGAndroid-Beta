package defpackage;

import android.view.View;
public final class uda implements View.OnClickListener {
    public final cea a;

    public uda(cea ceaVar) {
        this.a = ceaVar;
    }

    @Override
    public final void onClick(View view) {
        u69 u69Var = this.a.j1;
        if (!u69Var.b() && u69Var.getAnimatedDrawable() != null) {
            u69Var.getAnimatedDrawable().H(40);
            u69Var.d();
        }
    }
}
