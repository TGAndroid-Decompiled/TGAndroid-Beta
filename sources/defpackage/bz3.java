package defpackage;

import android.content.DialogInterface;
public final class bz3 implements DialogInterface.OnShowListener {
    public final gz3 a;

    public bz3(gz3 gz3Var) {
        this.a = gz3Var;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        gz3 gz3Var = this.a;
        awf awfVar = gz3Var.l1;
        if (gz3Var.D0() && awfVar.f()) {
            awfVar.getViewTreeObserver().addOnPreDrawListener(new hb(this, (byte) 2));
        }
    }
}
