package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
public final class clb extends bv3 {
    public final xlb c0;

    public clb(xlb xlbVar, Context context, boolean z) {
        super(context, z);
        this.c0 = xlbVar;
    }

    @Override
    public final void k0(boolean z) {
        xlb xlbVar = this.c0;
        xlbVar.p1.b(xlbVar.d1.getText());
        xlbVar.p1.a(false, z, xlbVar.l0);
    }

    @Override
    public final void receivedAmplitude(double d) {
        we9 we9Var = this.c0.P0;
        if (we9Var != null) {
            we9Var.h0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override
    public final void toggleDual() {
        int i;
        super.toggleDual();
        xlb xlbVar = this.c0;
        xlbVar.G0.setValue(isDual());
        y3c y3cVar = xlbVar.G0;
        if (isDual()) {
            i = 2131754882;
        } else {
            i = 2131754883;
        }
        y3cVar.setContentDescription(ii6.M0(i, null));
        xlbVar.e0(xlbVar.B());
    }
}
