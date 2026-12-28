package defpackage;

import android.content.DialogInterface;
public final class fe implements mn0, re {
    public final ze a;

    public fe(ze zeVar) {
        this.a = zeVar;
    }

    @Override
    public final int e(wie wieVar, boolean z) {
        float f;
        ze zeVar = this.a;
        ye yeVar = zeVar.j1;
        if (yeVar != null) {
            f = yeVar.h();
        } else {
            f = zeVar.R0;
        }
        return ro2.l(aje.q1(zeVar.E0, zeVar.V0), ro2.p(-16777216, (int) (f * 255.0f)));
    }

    @Override
    public final void u(ze zeVar, int i) {
        ze zeVar2 = this.a;
        DialogInterface.OnCancelListener onCancelListener = zeVar2.N;
        if (onCancelListener != null) {
            onCancelListener.onCancel(zeVar2);
        }
        zeVar2.dismiss();
    }
}
