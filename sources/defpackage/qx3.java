package defpackage;

import android.content.DialogInterface;
public final class qx3 implements DialogInterface.OnShowListener {
    public final wx3 a;

    public qx3(wx3 wx3Var) {
        this.a = wx3Var;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        wx3 wx3Var = this.a;
        p7d p7dVar = wx3Var.i1;
        if (wx3Var.C0() && p7dVar.f()) {
            p7dVar.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 2));
        }
    }
}
