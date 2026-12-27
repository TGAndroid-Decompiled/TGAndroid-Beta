package defpackage;

import android.view.View;
public final class lra implements View.OnClickListener {
    public final tra a;

    public lra(tra traVar) {
        this.a = traVar;
    }

    @Override
    public final void onClick(View view) {
        tj9 tj9Var = this.a.m1;
        if (!tj9Var.b() && tj9Var.getAnimatedDrawable() != null) {
            tj9Var.getAnimatedDrawable().I(40);
            tj9Var.d();
        }
    }
}
