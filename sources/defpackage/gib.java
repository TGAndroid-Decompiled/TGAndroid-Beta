package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
public final class gib extends eu3 {
    public final bjb c0;

    public gib(bjb bjbVar, Context context, boolean z) {
        super(context, z);
        this.c0 = bjbVar;
    }

    @Override
    public final void k0(boolean z) {
        bjb bjbVar = this.c0;
        bjbVar.p1.b(bjbVar.d1.getText());
        bjbVar.p1.a(false, z, bjbVar.l0);
    }

    @Override
    public final void receivedAmplitude(double d) {
        lc9 lc9Var = this.c0.P0;
        if (lc9Var != null) {
            lc9Var.h0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override
    public final void toggleDual() {
        int i;
        super.toggleDual();
        bjb bjbVar = this.c0;
        bjbVar.G0.setValue(isDual());
        c1c c1cVar = bjbVar.G0;
        if (isDual()) {
            i = 2131754882;
        } else {
            i = 2131754883;
        }
        c1cVar.setContentDescription(ag6.M0(i, null));
        bjbVar.e0(bjbVar.B());
    }
}
