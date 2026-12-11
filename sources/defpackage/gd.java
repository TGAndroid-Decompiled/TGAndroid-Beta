package defpackage;

import android.content.DialogInterface;
public final class gd implements wm0, ud {
    public final ce a;

    public gd(ce ceVar) {
        this.a = ceVar;
    }

    @Override
    public final int m(ewb ewbVar, boolean z) {
        float f;
        ce ceVar = this.a;
        be beVar = ceVar.g1;
        if (beVar != null) {
            f = beVar.h();
        } else {
            f = ceVar.O0;
        }
        return vo2.k(jwb.r1(ceVar.B0, ceVar.S0), vo2.o(-16777216, (int) (f * 255.0f)));
    }

    @Override
    public final void p(ce ceVar, int i) {
        ce ceVar2 = this.a;
        DialogInterface.OnCancelListener onCancelListener = ceVar2.K;
        if (onCancelListener != null) {
            onCancelListener.onCancel(ceVar2);
        }
        ceVar2.dismiss();
    }
}
