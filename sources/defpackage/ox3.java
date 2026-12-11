package defpackage;

import android.content.DialogInterface;
public final class ox3 implements DialogInterface.OnShowListener {
    public final tx3 a;

    public ox3(tx3 tx3Var) {
        this.a = tx3Var;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        tx3 tx3Var = this.a;
        g7d g7dVar = tx3Var.i1;
        if (tx3Var.C0() && g7dVar.f()) {
            g7dVar.getViewTreeObserver().addOnPreDrawListener(new ib(this, (byte) 2));
        }
    }
}
