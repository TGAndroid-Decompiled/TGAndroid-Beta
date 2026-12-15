package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
public final class elb extends bv3 {
    public final zlb c0;

    public elb(zlb zlbVar, Context context, boolean z) {
        super(context, z);
        this.c0 = zlbVar;
    }

    @Override
    public final void k0(boolean z) {
        zlb zlbVar = this.c0;
        zlbVar.p1.b(zlbVar.d1.getText());
        zlbVar.p1.a(false, z, zlbVar.l0);
    }

    @Override
    public final void receivedAmplitude(double d) {
        ye9 ye9Var = this.c0.P0;
        if (ye9Var != null) {
            ye9Var.h0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override
    public final void toggleDual() {
        int i;
        super.toggleDual();
        zlb zlbVar = this.c0;
        zlbVar.G0.setValue(isDual());
        a4c a4cVar = zlbVar.G0;
        if (isDual()) {
            i = 2131754882;
        } else {
            i = 2131754883;
        }
        a4cVar.setContentDescription(ki6.M0(i, null));
        zlbVar.e0(zlbVar.B());
    }
}
