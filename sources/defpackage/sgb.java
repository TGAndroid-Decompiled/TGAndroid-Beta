package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
public final class sgb extends cu3 {
    public final nhb c0;

    public sgb(nhb nhbVar, Context context, boolean z) {
        super(context, z);
        this.c0 = nhbVar;
    }

    @Override
    public final void k0(boolean z) {
        nhb nhbVar = this.c0;
        nhbVar.p1.b(nhbVar.d1.getText());
        nhbVar.p1.a(false, z, nhbVar.l0);
    }

    @Override
    public final void receivedAmplitude(double d) {
        db9 db9Var = this.c0.P0;
        if (db9Var != null) {
            db9Var.h0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override
    public final void toggleDual() {
        int i;
        super.toggleDual();
        nhb nhbVar = this.c0;
        nhbVar.G0.setValue(isDual());
        mzb mzbVar = nhbVar.G0;
        if (isDual()) {
            i = 2131754882;
        } else {
            i = 2131754883;
        }
        mzbVar.setContentDescription(of6.M0(i, null));
        nhbVar.e0(nhbVar.B());
    }
}
