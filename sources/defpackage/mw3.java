package defpackage;

import android.content.DialogInterface;
public final class mw3 implements DialogInterface.OnShowListener {
    public final rw3 a;

    public mw3(rw3 rw3Var) {
        this.a = rw3Var;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        rw3 rw3Var = this.a;
        w3d w3dVar = rw3Var.i1;
        if (rw3Var.C0() && w3dVar.f()) {
            w3dVar.getViewTreeObserver().addOnPreDrawListener(new fb(this, (byte) 2));
        }
    }
}
