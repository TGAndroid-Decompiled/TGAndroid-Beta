package defpackage;

import android.content.DialogInterface;
public final class id implements mn0, wd {
    public final ee a;

    public id(ee eeVar) {
        this.a = eeVar;
    }

    @Override
    public final int o(f6c f6cVar, boolean z) {
        float f;
        ee eeVar = this.a;
        de deVar = eeVar.j1;
        if (deVar != null) {
            f = deVar.h();
        } else {
            f = eeVar.R0;
        }
        return lq2.k(j6c.p1(eeVar.E0, eeVar.V0), lq2.o(-16777216, (int) (f * 255.0f)));
    }

    @Override
    public final void p(ee eeVar, int i) {
        ee eeVar2 = this.a;
        DialogInterface.OnCancelListener onCancelListener = eeVar2.N;
        if (onCancelListener != null) {
            onCancelListener.onCancel(eeVar2);
        }
        eeVar2.dismiss();
    }
}
