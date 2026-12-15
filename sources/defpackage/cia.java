package defpackage;

import android.view.View;
public final class cia implements View.OnClickListener {
    public final kia a;

    public cia(kia kiaVar) {
        this.a = kiaVar;
    }

    @Override
    public final void onClick(View view) {
        gb9 gb9Var = this.a.j1;
        if (!gb9Var.b() && gb9Var.getAnimatedDrawable() != null) {
            gb9Var.getAnimatedDrawable().I(40);
            gb9Var.d();
        }
    }
}
