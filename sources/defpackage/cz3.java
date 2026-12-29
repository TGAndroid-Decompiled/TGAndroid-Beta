package defpackage;

import android.content.DialogInterface;
public final class cz3 implements DialogInterface.OnShowListener {
    public final hz3 a;

    public cz3(hz3 hz3Var) {
        this.a = hz3Var;
    }

    @Override
    public final void onShow(DialogInterface dialogInterface) {
        hz3 hz3Var = this.a;
        vzf vzfVar = hz3Var.l1;
        if (hz3Var.D0() && vzfVar.f()) {
            vzfVar.getViewTreeObserver().addOnPreDrawListener(new hb(this, (byte) 2));
        }
    }
}
