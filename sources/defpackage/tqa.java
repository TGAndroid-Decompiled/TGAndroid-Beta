package defpackage;

import android.view.View;
public final class tqa implements View.OnClickListener {
    public final bra a;

    public tqa(bra braVar) {
        this.a = braVar;
    }

    @Override
    public final void onClick(View view) {
        yi9 yi9Var = this.a.m1;
        if (!yi9Var.b() && yi9Var.getAnimatedDrawable() != null) {
            yi9Var.getAnimatedDrawable().I(40);
            yi9Var.d();
        }
    }
}
