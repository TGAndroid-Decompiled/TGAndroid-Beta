package defpackage;

import android.content.DialogInterface;
public final class g24 implements DialogInterface.OnShowListener {
    public final l24 a;

    public g24(l24 l24Var) {
        this.a = l24Var;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        l24 l24Var = this.a;
        bld bldVar = l24Var.l1;
        if (l24Var.D0() && bldVar.f()) {
            bldVar.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 2));
        }
    }
}
