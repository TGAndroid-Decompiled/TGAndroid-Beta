package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
public final class tgb extends cu3 {
    public final ohb c0;

    public tgb(ohb ohbVar, Context context, boolean z) {
        super(context, z);
        this.c0 = ohbVar;
    }

    @Override
    public final void k0(boolean z) {
        ohb ohbVar = this.c0;
        ohbVar.p1.b(ohbVar.d1.getText());
        ohbVar.p1.a(false, z, ohbVar.l0);
    }

    @Override
    public final void receivedAmplitude(double d) {
        eb9 eb9Var = this.c0.P0;
        if (eb9Var != null) {
            eb9Var.h0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override
    public final void toggleDual() {
        int i;
        super.toggleDual();
        ohb ohbVar = this.c0;
        ohbVar.G0.setValue(isDual());
        nzb nzbVar = ohbVar.G0;
        if (isDual()) {
            i = 2131754882;
        } else {
            i = 2131754883;
        }
        nzbVar.setContentDescription(pf6.M0(i, null));
        ohbVar.e0(ohbVar.B());
    }
}
