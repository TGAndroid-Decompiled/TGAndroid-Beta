package defpackage;

import android.content.DialogInterface;
public final class ix3 implements DialogInterface.OnShowListener {
    public final nx3 a;

    public ix3(nx3 nx3Var) {
        this.a = nx3Var;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        nx3 nx3Var = this.a;
        o6d o6dVar = nx3Var.i1;
        if (nx3Var.C0() && o6dVar.f()) {
            o6dVar.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 2));
        }
    }
}
