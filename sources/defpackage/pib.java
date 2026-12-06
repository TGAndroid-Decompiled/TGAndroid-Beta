package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
public final class pib extends iu3 {
    public final kjb c0;

    public pib(kjb kjbVar, Context context, boolean z) {
        super(context, z);
        this.c0 = kjbVar;
    }

    @Override
    public final void k0(boolean z) {
        kjb kjbVar = this.c0;
        kjbVar.p1.b(kjbVar.d1.getText());
        kjbVar.p1.a(false, z, kjbVar.l0);
    }

    @Override
    public final void receivedAmplitude(double d) {
        uc9 uc9Var = this.c0.P0;
        if (uc9Var != null) {
            uc9Var.h0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override
    public final void toggleDual() {
        int i;
        super.toggleDual();
        kjb kjbVar = this.c0;
        kjbVar.G0.setValue(isDual());
        j1c j1cVar = kjbVar.G0;
        if (isDual()) {
            i = 2131754882;
        } else {
            i = 2131754883;
        }
        j1cVar.setContentDescription(fg6.M0(i, null));
        kjbVar.e0(kjbVar.B());
    }
}
