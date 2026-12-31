package defpackage;

import android.content.DialogInterface;
public final class kx3 implements DialogInterface.OnShowListener {
    public final px3 a;

    public kx3(px3 px3Var) {
        this.a = px3Var;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        px3 px3Var = this.a;
        n7g n7gVar = px3Var.l1;
        if (px3Var.C0() && n7gVar.f()) {
            n7gVar.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 2));
        }
    }
}
