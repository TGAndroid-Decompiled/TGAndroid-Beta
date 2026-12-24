package defpackage;

import android.content.DialogInterface;
public final class gy3 implements DialogInterface.OnShowListener {
    public final ly3 a;

    public gy3(ly3 ly3Var) {
        this.a = ly3Var;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        ly3 ly3Var = this.a;
        tcd tcdVar = ly3Var.i1;
        if (ly3Var.D0() && tcdVar.f()) {
            tcdVar.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 2));
        }
    }
}
