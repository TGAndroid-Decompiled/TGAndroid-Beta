package defpackage;

import android.content.DialogInterface;
public final class hd implements vm0, vd {
    public final de a;

    public hd(de deVar) {
        this.a = deVar;
    }

    @Override
    public final int l(iwb iwbVar, boolean z) {
        float f;
        de deVar = this.a;
        ce ceVar = deVar.g1;
        if (ceVar != null) {
            f = ceVar.h();
        } else {
            f = deVar.O0;
        }
        return vo2.k(nwb.r1(deVar.B0, deVar.S0), vo2.o(-16777216, (int) (f * 255.0f)));
    }

    @Override
    public final void m(de deVar, int i) {
        de deVar2 = this.a;
        DialogInterface.OnCancelListener onCancelListener = deVar2.K;
        if (onCancelListener != null) {
            onCancelListener.onCancel(deVar2);
        }
        deVar2.dismiss();
    }
}
