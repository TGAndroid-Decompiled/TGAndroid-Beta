package defpackage;

import android.content.DialogInterface;
public final class fd implements td, qm0 {
    public final wd a;

    public fd(wd wdVar) {
        this.a = wdVar;
    }

    @Override
    public final int l(nvb nvbVar, boolean z) {
        wd wdVar = this.a;
        return qo2.k(svb.r1(wdVar.C0, wdVar.S0), qo2.o(-16777216, (int) (wdVar.O0 * 255.0f)));
    }

    @Override
    public final void r(wd wdVar, int i) {
        wd wdVar2 = this.a;
        DialogInterface.OnCancelListener onCancelListener = wdVar2.K;
        if (onCancelListener != null) {
            onCancelListener.onCancel(wdVar2);
        }
        wdVar2.dismiss();
    }
}
