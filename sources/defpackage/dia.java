package defpackage;

import android.view.View;
public final class dia implements View.OnClickListener {
    public final lia a;

    public dia(lia liaVar) {
        this.a = liaVar;
    }

    @Override
    public final void onClick(View view) {
        hb9 hb9Var = this.a.j1;
        if (!hb9Var.b() && hb9Var.getAnimatedDrawable() != null) {
            hb9Var.getAnimatedDrawable().I(40);
            hb9Var.d();
        }
    }
}
