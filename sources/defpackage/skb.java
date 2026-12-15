package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
public final class skb extends yu3 {
    public final nlb c0;

    public skb(nlb nlbVar, Context context, boolean z) {
        super(context, z);
        this.c0 = nlbVar;
    }

    @Override
    public final void k0(boolean z) {
        nlb nlbVar = this.c0;
        nlbVar.p1.b(nlbVar.d1.getText());
        nlbVar.p1.a(false, z, nlbVar.l0);
    }

    @Override
    public final void receivedAmplitude(double d) {
        se9 se9Var = this.c0.P0;
        if (se9Var != null) {
            se9Var.h0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override
    public final void toggleDual() {
        int i;
        super.toggleDual();
        nlb nlbVar = this.c0;
        nlbVar.G0.setValue(isDual());
        p3c p3cVar = nlbVar.G0;
        if (isDual()) {
            i = 2131754882;
        } else {
            i = 2131754883;
        }
        p3cVar.setContentDescription(fi6.M0(i, null));
        nlbVar.e0(nlbVar.B());
    }
}
