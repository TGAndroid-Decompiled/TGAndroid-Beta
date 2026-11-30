package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
public final class veb extends os3 {
    public final qfb c0;

    public veb(qfb qfbVar, Context context, boolean z) {
        super(context, z);
        this.c0 = qfbVar;
    }

    @Override
    public final void k0(boolean z) {
        qfb qfbVar = this.c0;
        qfbVar.p1.b(qfbVar.d1.getText());
        qfbVar.p1.a(false, z, qfbVar.l0);
    }

    @Override
    public final void receivedAmplitude(double d) {
        i99 i99Var = this.c0.P0;
        if (i99Var != null) {
            i99Var.h0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override
    public final void toggleDual() {
        int i;
        super.toggleDual();
        qfb qfbVar = this.c0;
        qfbVar.G0.setValue(isDual());
        mxb mxbVar = qfbVar.G0;
        if (isDual()) {
            i = 2131754882;
        } else {
            i = 2131754883;
        }
        mxbVar.setContentDescription(xd6.M0(i, null));
        qfbVar.e0(qfbVar.B());
    }
}
