package defpackage;

import android.content.Context;
import org.telegram.messenger.Utilities;
public final class agb extends it3 {
    public final vgb c0;

    public agb(vgb vgbVar, Context context, boolean z) {
        super(context, z);
        this.c0 = vgbVar;
    }

    @Override
    public final void k0(boolean z) {
        vgb vgbVar = this.c0;
        vgbVar.p1.b(vgbVar.d1.getText());
        vgbVar.p1.a(false, z, vgbVar.l0);
    }

    @Override
    public final void receivedAmplitude(double d) {
        ma9 ma9Var = this.c0.P0;
        if (ma9Var != null) {
            ma9Var.h0 = Utilities.i((float) (d / 1800.0d), 1.0f, 0.0f);
        }
    }

    @Override
    public final void toggleDual() {
        int i;
        super.toggleDual();
        vgb vgbVar = this.c0;
        vgbVar.G0.setValue(isDual());
        uyb uybVar = vgbVar.G0;
        if (isDual()) {
            i = 2131754882;
        } else {
            i = 2131754883;
        }
        uybVar.setContentDescription(ue6.M0(i, null));
        vgbVar.e0(vgbVar.B());
    }
}
