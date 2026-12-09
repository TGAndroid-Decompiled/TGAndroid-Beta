package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
public final class ljb extends mu3 {
    public final gkb c0;

    public ljb(gkb gkbVar, Context context, boolean z) {
        super(context, z);
        this.c0 = gkbVar;
    }

    @Override
    public final void k0(boolean z) {
        gkb gkbVar = this.c0;
        gkbVar.p1.b(gkbVar.d1.getText());
        gkbVar.p1.a(false, z, gkbVar.l0);
    }

    @Override
    public final void receivedAmplitude(double d) {
        zd9 zd9Var = this.c0.P0;
        if (zd9Var != null) {
            zd9Var.h0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override
    public final void toggleDual() {
        int i;
        super.toggleDual();
        gkb gkbVar = this.c0;
        gkbVar.G0.setValue(isDual());
        d2c d2cVar = gkbVar.G0;
        if (isDual()) {
            i = 2131754882;
        } else {
            i = 2131754883;
        }
        d2cVar.setContentDescription(kh6.M0(i, null));
        gkbVar.e0(gkbVar.B());
    }
}
