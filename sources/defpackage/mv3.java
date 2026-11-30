package defpackage;

import android.content.DialogInterface;
public final class mv3 implements DialogInterface.OnShowListener {
    public final rv3 a;

    public mv3(rv3 rv3Var) {
        this.a = rv3Var;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        rv3 rv3Var = this.a;
        e1d e1dVar = rv3Var.m1;
        if (rv3Var.I0() && e1dVar.f()) {
            e1dVar.getViewTreeObserver().addOnPreDrawListener(new fb(this, (byte) 2));
        }
    }
}
