package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
public final class gjb extends ku3 {
    public final bkb c0;

    public gjb(bkb bkbVar, Context context, boolean z) {
        super(context, z);
        this.c0 = bkbVar;
    }

    @Override
    public final void k0(boolean z) {
        bkb bkbVar = this.c0;
        bkbVar.p1.b(bkbVar.d1.getText());
        bkbVar.p1.a(false, z, bkbVar.l0);
    }

    @Override
    public final void receivedAmplitude(double d) {
        qd9 qd9Var = this.c0.P0;
        if (qd9Var != null) {
            qd9Var.h0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override
    public final void toggleDual() {
        int i;
        super.toggleDual();
        bkb bkbVar = this.c0;
        bkbVar.G0.setValue(isDual());
        x1c x1cVar = bkbVar.G0;
        if (isDual()) {
            i = 2131754882;
        } else {
            i = 2131754883;
        }
        x1cVar.setContentDescription(jh6.M0(i, null));
        bkbVar.e0(bkbVar.B());
    }
}
