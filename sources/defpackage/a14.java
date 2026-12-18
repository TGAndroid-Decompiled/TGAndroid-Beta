package defpackage;

import android.content.DialogInterface;
public final class a14 implements DialogInterface.OnShowListener {
    public final f14 a;

    public a14(f14 f14Var) {
        this.a = f14Var;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        f14 f14Var = this.a;
        vjd vjdVar = f14Var.l1;
        if (f14Var.C0() && vjdVar.f()) {
            vjdVar.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 2));
        }
    }
}
