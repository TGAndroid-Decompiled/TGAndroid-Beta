package defpackage;

import android.view.View;
public final class qca implements View.OnClickListener {
    public final yca a;

    public qca(yca ycaVar) {
        this.a = ycaVar;
    }

    @Override
    public final void onClick(View view) {
        s59 s59Var = this.a.n1;
        if (!s59Var.b() && s59Var.getAnimatedDrawable() != null) {
            s59Var.getAnimatedDrawable().H(40);
            s59Var.d();
        }
    }
}
