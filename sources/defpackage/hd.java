package defpackage;

import android.content.DialogInterface;
public final class hd implements wm0, vd {
    public final de a;

    public hd(de deVar) {
        this.a = deVar;
    }

    @Override
    public final int m(cyb cybVar, boolean z) {
        float f;
        de deVar = this.a;
        ce ceVar = deVar.g1;
        if (ceVar != null) {
            f = ceVar.h();
        } else {
            f = deVar.O0;
        }
        return hp2.k(gyb.p1(deVar.B0, deVar.S0), hp2.o(-16777216, (int) (f * 255.0f)));
    }

    @Override
    public final void o(de deVar, int i) {
        de deVar2 = this.a;
        DialogInterface.OnCancelListener onCancelListener = deVar2.K;
        if (onCancelListener != null) {
            onCancelListener.onCancel(deVar2);
        }
        deVar2.dismiss();
    }
}
