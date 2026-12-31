package defpackage;

import android.content.DialogInterface;
public final class he implements gn0, te {
    public final bf a;

    public he(bf bfVar) {
        this.a = bfVar;
    }

    @Override
    public final int e(wue wueVar, boolean z) {
        float f;
        bf bfVar = this.a;
        af afVar = bfVar.j1;
        if (afVar != null) {
            f = afVar.h();
        } else {
            f = bfVar.R0;
        }
        return en2.l(ave.q1(bfVar.E0, bfVar.V0), en2.p(-16777216, (int) (f * 255.0f)));
    }

    @Override
    public final void q(bf bfVar, int i) {
        bf bfVar2 = this.a;
        DialogInterface.OnCancelListener onCancelListener = bfVar2.N;
        if (onCancelListener != null) {
            onCancelListener.onCancel(bfVar2);
        }
        bfVar2.dismiss();
    }
}
