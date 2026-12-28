package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
public final class cjb extends pv3 {
    public final xjb f0;

    public cjb(xjb xjbVar, Context context, boolean z) {
        super(context, z);
        this.f0 = xjbVar;
    }

    @Override
    public final void k0(boolean z) {
        xjb xjbVar = this.f0;
        xjbVar.s1.b(xjbVar.g1.getText());
        xjbVar.s1.a(false, z, xjbVar.o0);
    }

    @Override
    public final void receivedAmplitude(double d) {
        de9 de9Var = this.f0.S0;
        if (de9Var != null) {
            de9Var.k0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override
    public final void toggleDual() {
        int i;
        super.toggleDual();
        xjb xjbVar = this.f0;
        xjbVar.J0.setValue(isDual());
        soe soeVar = xjbVar.J0;
        if (isDual()) {
            i = 2131754882;
        } else {
            i = 2131754883;
        }
        soeVar.setContentDescription(ki6.M0(i, null));
        xjbVar.e0(xjbVar.B());
    }
}
