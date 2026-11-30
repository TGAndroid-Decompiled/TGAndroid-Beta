package defpackage;

import android.content.DialogInterface;
public final class pv3 implements DialogInterface.OnShowListener {
    public final uv3 a;

    public pv3(uv3 uv3Var) {
        this.a = uv3Var;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        uv3 uv3Var = this.a;
        w2d w2dVar = uv3Var.m1;
        if (uv3Var.I0() && w2dVar.f()) {
            w2dVar.getViewTreeObserver().addOnPreDrawListener(new gb(this, (byte) 2));
        }
    }
}
