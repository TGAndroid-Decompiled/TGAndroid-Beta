package defpackage;

import android.content.DialogInterface;
public final class hx3 implements DialogInterface.OnShowListener {
    public final mx3 a;

    public hx3(mx3 mx3Var) {
        this.a = mx3Var;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        mx3 mx3Var = this.a;
        z4d z4dVar = mx3Var.i1;
        if (mx3Var.C0() && z4dVar.f()) {
            z4dVar.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 2));
        }
    }
}
