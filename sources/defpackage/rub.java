package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
public final class rub extends qy3 {
    public final lvb f0;

    public rub(lvb lvbVar, Context context, boolean z) {
        super(context, z);
        this.f0 = lvbVar;
    }

    @Override
    public final void k0(boolean z) {
        lvb lvbVar = this.f0;
        lvbVar.s1.b(lvbVar.g1.getText());
        lvbVar.s1.a(false, z, lvbVar.o0);
    }

    @Override
    public final void receivedAmplitude(double d) {
        hn9 hn9Var = this.f0.S0;
        if (hn9Var != null) {
            hn9Var.k0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override
    public final void toggleDual() {
        int i;
        super.toggleDual();
        lvb lvbVar = this.f0;
        lvbVar.J0.setValue(isDual());
        rxd rxdVar = lvbVar.J0;
        if (isDual()) {
            i = 2131754882;
        } else {
            i = 2131754883;
        }
        rxdVar.setContentDescription(qo6.M0(i, null));
        lvbVar.e0(lvbVar.B());
    }
}
