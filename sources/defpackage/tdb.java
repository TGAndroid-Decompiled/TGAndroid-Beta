package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
public final class tdb extends au3 {
    public final neb f0;

    public tdb(neb nebVar, Context context, boolean z) {
        super(context, z);
        this.f0 = nebVar;
    }

    @Override
    public final void k0(boolean z) {
        neb nebVar = this.f0;
        nebVar.s1.b(nebVar.g1.getText());
        nebVar.s1.a(false, z, nebVar.o0);
    }

    @Override
    public final void receivedAmplitude(double d) {
        ka9 ka9Var = this.f0.S0;
        if (ka9Var != null) {
            ka9Var.k0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override
    public final void toggleDual() {
        int i;
        super.toggleDual();
        neb nebVar = this.f0;
        nebVar.J0.setValue(isDual());
        p0f p0fVar = nebVar.J0;
        if (isDual()) {
            i = 2131754882;
        } else {
            i = 2131754883;
        }
        p0fVar.setContentDescription(rf6.M0(i, null));
        nebVar.e0(nebVar.B());
    }
}
