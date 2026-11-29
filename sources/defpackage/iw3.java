package defpackage;

import android.content.DialogInterface;
public final class iw3 implements DialogInterface.OnShowListener {
    public final nw3 a;

    public iw3(nw3 nw3Var) {
        this.a = nw3Var;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        nw3 nw3Var = this.a;
        p1d p1dVar = nw3Var.m1;
        if (nw3Var.I0() && p1dVar.f()) {
            p1dVar.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 2));
        }
    }
}
