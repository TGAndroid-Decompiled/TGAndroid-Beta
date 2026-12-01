package defpackage;

import android.content.DialogInterface;
public final class nw3 implements DialogInterface.OnShowListener {
    public final sw3 a;

    public nw3(sw3 sw3Var) {
        this.a = sw3Var;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        sw3 sw3Var = this.a;
        z3d z3dVar = sw3Var.i1;
        if (sw3Var.C0() && z3dVar.f()) {
            z3dVar.getViewTreeObserver().addOnPreDrawListener(new fb(this, (byte) 2));
        }
    }
}
