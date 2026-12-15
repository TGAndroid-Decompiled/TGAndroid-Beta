package defpackage;

import android.content.DialogInterface;
public final class fy3 implements DialogInterface.OnShowListener {
    public final ky3 a;

    public fy3(ky3 ky3Var) {
        this.a = ky3Var;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        ky3 ky3Var = this.a;
        m9d m9dVar = ky3Var.i1;
        if (ky3Var.C0() && m9dVar.f()) {
            m9dVar.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 2));
        }
    }
}
