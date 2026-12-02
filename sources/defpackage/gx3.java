package defpackage;

import android.content.DialogInterface;
public final class gx3 implements DialogInterface.OnShowListener {
    public final lx3 a;

    public gx3(lx3 lx3Var) {
        this.a = lx3Var;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        lx3 lx3Var = this.a;
        z4d z4dVar = lx3Var.i1;
        if (lx3Var.C0() && z4dVar.f()) {
            z4dVar.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 2));
        }
    }
}
