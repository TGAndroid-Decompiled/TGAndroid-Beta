package defpackage;

import android.content.DialogInterface;
public final class ey3 implements DialogInterface.OnShowListener {
    public final jy3 a;

    public ey3(jy3 jy3Var) {
        this.a = jy3Var;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        jy3 jy3Var = this.a;
        k9d k9dVar = jy3Var.i1;
        if (jy3Var.C0() && k9dVar.f()) {
            k9dVar.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 2));
        }
    }
}
