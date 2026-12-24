package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
public final class cnb extends cv3 {
    public final xnb c0;

    public cnb(xnb xnbVar, Context context, boolean z) {
        super(context, z);
        this.c0 = xnbVar;
    }

    @Override
    public final void k0(boolean z) {
        xnb xnbVar = this.c0;
        xnbVar.p1.b(xnbVar.d1.getText());
        xnbVar.p1.a(false, z, xnbVar.l0);
    }

    @Override
    public final void receivedAmplitude(double d) {
        tg9 tg9Var = this.c0.P0;
        if (tg9Var != null) {
            tg9Var.h0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override
    public final void toggleDual() {
        int i;
        super.toggleDual();
        xnb xnbVar = this.c0;
        xnbVar.G0.setValue(isDual());
        q6c q6cVar = xnbVar.G0;
        if (isDual()) {
            i = 2131754882;
        } else {
            i = 2131754883;
        }
        q6cVar.setContentDescription(wi6.M0(i, null));
        xnbVar.e0(xnbVar.B());
    }
}
