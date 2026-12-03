package defpackage;

import android.view.View;
public final class jea implements View.OnClickListener {
    public final rea a;

    public jea(rea reaVar) {
        this.a = reaVar;
    }

    @Override
    public final void onClick(View view) {
        n79 n79Var = this.a.j1;
        if (!n79Var.b() && n79Var.getAnimatedDrawable() != null) {
            n79Var.getAnimatedDrawable().I(40);
            n79Var.d();
        }
    }
}
