package defpackage;

import android.content.DialogInterface;
public final class h24 implements DialogInterface.OnShowListener {
    public final n24 a;

    public h24(n24 n24Var) {
        this.a = n24Var;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        n24 n24Var = this.a;
        kmd kmdVar = n24Var.l1;
        if (n24Var.D0() && kmdVar.f()) {
            kmdVar.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 2));
        }
    }
}
