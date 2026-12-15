package defpackage;

import android.view.View;
public final class fia implements View.OnClickListener {
    public final nia a;

    public fia(nia niaVar) {
        this.a = niaVar;
    }

    @Override
    public final void onClick(View view) {
        jb9 jb9Var = this.a.j1;
        if (!jb9Var.b() && jb9Var.getAnimatedDrawable() != null) {
            jb9Var.getAnimatedDrawable().I(40);
            jb9Var.d();
        }
    }
}
