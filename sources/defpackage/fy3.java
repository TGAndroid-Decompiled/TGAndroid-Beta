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
        o9d o9dVar = ky3Var.i1;
        if (ky3Var.C0() && o9dVar.f()) {
            o9dVar.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 2));
        }
    }
}
