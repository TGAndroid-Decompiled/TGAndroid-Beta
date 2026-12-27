package defpackage;

import android.content.DialogInterface;
public final class je implements io0, ve {
    public final df a;

    public je(df dfVar) {
        this.a = dfVar;
    }

    @Override
    public final int f(krd krdVar, boolean z) {
        float f;
        df dfVar = this.a;
        cf cfVar = dfVar.j1;
        if (cfVar != null) {
            f = cfVar.h();
        } else {
            f = dfVar.R0;
        }
        return gr2.l(ord.q1(dfVar.E0, dfVar.V0), gr2.p(-16777216, (int) (f * 255.0f)));
    }

    @Override
    public final void o(df dfVar, int i) {
        df dfVar2 = this.a;
        DialogInterface.OnCancelListener onCancelListener = dfVar2.N;
        if (onCancelListener != null) {
            onCancelListener.onCancel(dfVar2);
        }
        dfVar2.dismiss();
    }
}
