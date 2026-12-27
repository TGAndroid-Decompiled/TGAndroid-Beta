package defpackage;

import android.content.DialogInterface;
public final class c24 implements DialogInterface.OnShowListener {
    public final i24 a;

    public c24(i24 i24Var) {
        this.a = i24Var;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        i24 i24Var = this.a;
        p5f p5fVar = i24Var.l1;
        if (i24Var.D0() && p5fVar.f()) {
            p5fVar.getViewTreeObserver().addOnPreDrawListener(new jb(this, (byte) 2));
        }
    }
}
