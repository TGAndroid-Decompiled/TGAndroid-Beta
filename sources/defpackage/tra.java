package defpackage;

import android.view.View;
public final class tra implements View.OnClickListener {
    public final bsa a;

    public tra(bsa bsaVar) {
        this.a = bsaVar;
    }

    @Override
    public final void onClick(View view) {
        yj9 yj9Var = this.a.m1;
        if (!yj9Var.b() && yj9Var.getAnimatedDrawable() != null) {
            yj9Var.getAnimatedDrawable().I(40);
            yj9Var.d();
        }
    }
}
