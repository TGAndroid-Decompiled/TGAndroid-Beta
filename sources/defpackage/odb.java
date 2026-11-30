package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
public final class odb extends ks3 {
    public final jeb c0;

    public odb(jeb jebVar, Context context, boolean z) {
        super(context, z);
        this.c0 = jebVar;
    }

    @Override
    public final void k0(boolean z) {
        jeb jebVar = this.c0;
        jebVar.p1.b(jebVar.d1.getText());
        jebVar.p1.a(false, z, jebVar.l0);
    }

    @Override
    public final void receivedAmplitude(double d) {
        c89 c89Var = this.c0.P0;
        if (c89Var != null) {
            c89Var.h0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override
    public final void toggleDual() {
        int i;
        super.toggleDual();
        jeb jebVar = this.c0;
        jebVar.G0.setValue(isDual());
        fwb fwbVar = jebVar.G0;
        if (isDual()) {
            i = 2131754882;
        } else {
            i = 2131754883;
        }
        fwbVar.setContentDescription(sc6.M0(i, null));
        jebVar.e0(jebVar.B());
    }
}
