package defpackage;

import android.content.DialogInterface;
public final class mx3 implements DialogInterface.OnShowListener {
    public final rx3 a;

    public mx3(rx3 rx3Var) {
        this.a = rx3Var;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        rx3 rx3Var = this.a;
        v6d v6dVar = rx3Var.i1;
        if (rx3Var.C0() && v6dVar.f()) {
            v6dVar.getViewTreeObserver().addOnPreDrawListener(new ib(this, (byte) 2));
        }
    }
}
