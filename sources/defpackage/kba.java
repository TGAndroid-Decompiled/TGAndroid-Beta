package defpackage;

import android.view.View;
public final class kba implements View.OnClickListener {
    public final sba a;

    public kba(sba sbaVar) {
        this.a = sbaVar;
    }

    @Override
    public final void onClick(View view) {
        m49 m49Var = this.a.n1;
        if (!m49Var.b() && m49Var.getAnimatedDrawable() != null) {
            m49Var.getAnimatedDrawable().H(40);
            m49Var.d();
        }
    }
}
