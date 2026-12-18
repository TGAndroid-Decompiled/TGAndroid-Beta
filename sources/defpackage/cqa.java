package defpackage;

import android.view.View;
public final class cqa implements View.OnClickListener {
    public final kqa a;

    public cqa(kqa kqaVar) {
        this.a = kqaVar;
    }

    @Override
    public final void onClick(View view) {
        ei9 ei9Var = this.a.m1;
        if (!ei9Var.b() && ei9Var.getAnimatedDrawable() != null) {
            ei9Var.getAnimatedDrawable().I(40);
            ei9Var.d();
        }
    }
}
