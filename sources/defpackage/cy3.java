package defpackage;

import android.content.DialogInterface;
public final class cy3 implements DialogInterface.OnShowListener {
    public final hy3 a;

    public cy3(hy3 hy3Var) {
        this.a = hy3Var;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        hy3 hy3Var = this.a;
        b9d b9dVar = hy3Var.i1;
        if (hy3Var.C0() && b9dVar.f()) {
            b9dVar.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 2));
        }
    }
}
