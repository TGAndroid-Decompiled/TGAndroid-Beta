package defpackage;

import android.content.DialogInterface;
public final class je implements mo0, we {
    public final ef a;

    public je(ef efVar) {
        this.a = efVar;
    }

    @Override
    public final int n(h8c h8cVar, boolean z) {
        float f;
        ef efVar = this.a;
        df dfVar = efVar.j1;
        if (dfVar != null) {
            f = dfVar.h();
        } else {
            f = efVar.R0;
        }
        return or2.l(l8c.q1(efVar.E0, efVar.V0), or2.p(-16777216, (int) (f * 255.0f)));
    }

    @Override
    public final void y(ef efVar, int i) {
        ef efVar2 = this.a;
        DialogInterface.OnCancelListener onCancelListener = efVar2.N;
        if (onCancelListener != null) {
            onCancelListener.onCancel(efVar2);
        }
        efVar2.dismiss();
    }
}
